package ch.admin.bit.jeap.processcontext.adapter.kafka.message.consumer;

import ch.admin.bit.jeap.messaging.avro.AvroMessage;
import ch.admin.bit.jeap.messaging.avro.AvroMessageKey;
import ch.admin.bit.jeap.messaging.kafka.properties.KafkaProperties;
import ch.admin.bit.jeap.messaging.kafka.spring.JeapKafkaBeanNames;
import ch.admin.bit.jeap.processcontext.adapter.kafka.message.ProcessContextKafkaConfiguration;
import ch.admin.bit.jeap.processcontext.adapter.kafka.message.filter.MessageFilterConfigurationException;
import ch.admin.bit.jeap.processcontext.domain.message.MessageReceiver;
import ch.admin.bit.jeap.processcontext.domain.port.MessageConsumerFactory;
import ch.admin.bit.jeap.processcontext.plugin.api.message.MessageFilter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.SmartLifecycle;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.listener.AbstractMessageListenerContainer;
import org.springframework.kafka.listener.AcknowledgingMessageListener;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Creates the listener containers for the domain messages referenced by the process templates. The containers are
 * not Spring beans, so this factory takes part in the Spring lifecycle on their behalf: they stop in the same phase
 * as the {@code @KafkaListener} containers, i.e. before the producer factories close their producers. A message that
 * is being processed during shutdown can therefore still publish its events.
 */
@Component
@Slf4j
public class KafkaMessageConsumerFactory implements MessageConsumerFactory, SmartLifecycle {

    private final String appName;

    private final KafkaProperties kafkaProperties;

    private final BeanFactory beanFactory;

    private final JeapKafkaBeanNames jeapKafkaBeanNames;

    private final List<ConcurrentMessageListenerContainer<AvroMessageKey, AvroMessage>> containers = new CopyOnWriteArrayList<>();

    private final ProcessContextKafkaConfiguration processContextKafkaConfiguration;

    private volatile boolean running;

    public KafkaMessageConsumerFactory(@Value("${spring.application.name}") String appName, KafkaProperties kafkaProperties, BeanFactory beanFactory, ProcessContextKafkaConfiguration processContextKafkaConfiguration) {
        this.appName = appName;
        this.kafkaProperties = kafkaProperties;
        this.beanFactory = beanFactory;
        this.jeapKafkaBeanNames = new JeapKafkaBeanNames(kafkaProperties.getDefaultClusterName());
        this.processContextKafkaConfiguration = processContextKafkaConfiguration;
    }

    @Override
    public void startConsumer(String topicName, String messageName, String clusterName, MessageReceiver messageReceiver) {
        if (processContextKafkaConfiguration.isMessageConsumerPaused()) {
            log.info("Message consumer is paused via configuration, skipping consumer start for message '{}' on topic '{}'", messageName, topicName);
            return;
        }

        if (!StringUtils.hasText(clusterName)) {
            clusterName = kafkaProperties.getDefaultClusterName();
        }

        log.info("Starting message consumer for message '{}' on topic '{}' on cluster '{}'", messageName, topicName, clusterName);

        KafkaMessageListener listener = new KafkaMessageListener(messageName, messageReceiver, getMessageFilterInstanceForMessageName(messageName, processContextKafkaConfiguration));
        startConsumer(topicName, messageName, clusterName, listener);
    }

    private MessageFilter<AvroMessage> getMessageFilterInstanceForMessageName(String messageName, ProcessContextKafkaConfiguration processContextKafkaConfiguration) {
        String className = processContextKafkaConfiguration.getFilters().get(messageName);
        if (StringUtils.hasText(className)) {
            log.info("Found message filter for message type '{}': {}", messageName, className);
            return newMessageFilterInstance(className);
        }
        return null;
    }

    private <T extends MessageFilter<?>> T newMessageFilterInstance(String className) {
        try {
            @SuppressWarnings("unchecked")
            Class<T> messageFilterClass = (Class<T>) Class.forName(className);
            return messageFilterClass.getDeclaredConstructor().newInstance();
        } catch (ClassCastException | ReflectiveOperationException e) {
            throw new MessageFilterConfigurationException(className, e);
        }
    }

    private ConcurrentMessageListenerContainer<AvroMessageKey, AvroMessage> startConsumer(
            String topicName,
            String eventName,
            String clusterName,
            AcknowledgingMessageListener<AvroMessageKey, AvroMessage> messageListener) {

        ConcurrentMessageListenerContainer<AvroMessageKey, AvroMessage> container = getKafkaListenerContainerFactory(clusterName).createContainer(topicName);
        // Set a unique group ID per topic/event pair, in case the same topic is consumed by multiple listeners with
        // different events. Otherwise, they would share the topic offset and records would be distributed among listeners.
        container.getContainerProperties().setGroupId(appName + "_" + topicName + "_" + eventName);
        // On shutdown, stop after the record being processed instead of processing the rest of the poll first, which
        // could take longer than the shutdown phase timeout. The unprocessed records are not acknowledged and will be
        // delivered again.
        container.getContainerProperties().setStopImmediate(true);
        container.setupMessageListener(messageListener);
        container.start();

        containers.add(container);

        return container;
    }

    @SuppressWarnings("unchecked")
    private ConcurrentKafkaListenerContainerFactory<AvroMessageKey, AvroMessage> getKafkaListenerContainerFactory(String clusterName) {
        try {
            return (ConcurrentKafkaListenerContainerFactory<AvroMessageKey, AvroMessage>) beanFactory.getBean(jeapKafkaBeanNames.getListenerContainerFactoryBeanName(clusterName));
        } catch (NoSuchBeanDefinitionException exception) {
            log.error("No kafkaListenerContainerFactory found for cluster with name '{}'", clusterName);
            throw new IllegalStateException("No kafkaListenerContainerFactory found for cluster with name " + clusterName);
        }
    }

    /**
     * The containers are started on demand by {@link #startConsumer(String, String, String, MessageReceiver)} once the
     * application has started. This only restarts containers that were stopped by a previous {@link #stop()}.
     */
    @Override
    public void start() {
        containers.stream()
                .filter(container -> !container.isRunning())
                .forEach(ConcurrentMessageListenerContainer::start);
        running = true;
    }

    @Override
    public void stop() {
        log.info("Stopping all domain event listener containers...");
        containers.forEach(container -> container.stop(true));
        running = false;
    }

    @Override
    public void stop(Runnable callback) {
        log.info("Stopping all domain event listener containers...");
        running = false;
        if (containers.isEmpty()) {
            callback.run();
            return;
        }
        AtomicInteger remaining = new AtomicInteger(containers.size());
        containers.forEach(container -> container.stop(() -> {
            if (remaining.decrementAndGet() == 0) {
                log.info("All domain event listener containers stopped");
                callback.run();
            }
        }));
    }

    @Override
    public boolean isRunning() {
        return running;
    }

    /**
     * Same phase as the {@code @KafkaListener} containers, which stop before the producer factories (phase
     * {@link Integer#MIN_VALUE}).
     */
    @Override
    public int getPhase() {
        return AbstractMessageListenerContainer.DEFAULT_PHASE;
    }

    public List<ConcurrentMessageListenerContainer<AvroMessageKey, AvroMessage>> getContainers() {
        return List.copyOf(containers);
    }
}
