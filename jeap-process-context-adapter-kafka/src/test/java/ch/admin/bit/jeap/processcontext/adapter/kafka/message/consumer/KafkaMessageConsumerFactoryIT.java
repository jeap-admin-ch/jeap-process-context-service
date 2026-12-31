package ch.admin.bit.jeap.processcontext.adapter.kafka.message.consumer;

import ch.admin.bit.jeap.messaging.annotations.JeapMessageConsumerContract;
import ch.admin.bit.jeap.messaging.avro.AvroMessage;
import ch.admin.bit.jeap.messaging.avro.AvroMessageKey;
import ch.admin.bit.jeap.processcontext.adapter.kafka.KafkaAdapterIntegrationTestBase;
import ch.admin.bit.jme.test.JmeSimpleTestEvent;
import org.awaitility.Awaitility;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.kafka.listener.AcknowledgingMessageListener;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.test.utils.ContainerTestUtils;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@JeapMessageConsumerContract(value = JmeSimpleTestEvent.TypeRef.class, topic = "my-custom-topic")
class KafkaMessageConsumerFactoryIT extends KafkaAdapterIntegrationTestBase {

    private static final String TOPIC_NAME = "my-custom-topic";

    @Autowired
    private KafkaMessageConsumerFactory kafkaMessageConsumerFactory;

    @Autowired
    private ConfigurableApplicationContext applicationContext;

    @Test
    void startConsumer() {
        AtomicReference<AvroMessage> receivedEvent = new AtomicReference<>();
        AcknowledgingMessageListener<AvroMessageKey, AvroMessage> listener = (data, ack) -> {
            assertNull(receivedEvent.get());
            assertNotNull(ack);
            receivedEvent.set(data.value());
            ack.acknowledge();
        };
        AvroMessage event = createDomainEvent();

        // Start consumer
        ConcurrentMessageListenerContainer<AvroMessageKey, AvroMessage> container =
                ReflectionTestUtils.invokeMethod(kafkaMessageConsumerFactory, "startConsumer", TOPIC_NAME, event.getType().getName(), null, listener);

        // wait for listener to be active
        assertThat(container).isNotNull();
        ContainerTestUtils.waitForAssignment(container, 1);
        assertEquals("jeap-process-context-scs_my-custom-topic_JmeSimpleTestEvent", container.getGroupId());

        // publish event
        sendSync(TOPIC_NAME, event);

        // expect consumer to receive event
        Awaitility.await()
                .atMost(Duration.ofSeconds(30))
                .until(() -> receivedEvent.get() != null);
        assertEquals(event.getIdentity().getId(), receivedEvent.get().getIdentity().getId());
    }

    @Test
    void contextStop_stopsConsumersAndContextStart_restartsThem() {
        AcknowledgingMessageListener<AvroMessageKey, AvroMessage> listener = (data, ack) -> ack.acknowledge();
        // Own event name, hence own consumer group: this consumer does not take records from the one in startConsumer()
        ConcurrentMessageListenerContainer<AvroMessageKey, AvroMessage> container =
                ReflectionTestUtils.invokeMethod(kafkaMessageConsumerFactory, "startConsumer", TOPIC_NAME, "LifecycleTestEvent", null, listener);
        assertThat(container).isNotNull();
        assertThat(container.getContainerProperties().isStopImmediate()).isTrue();

        applicationContext.stop();

        assertThat(container.isRunning()).isFalse();
        assertThat(kafkaMessageConsumerFactory.isRunning()).isFalse();

        applicationContext.start();

        assertThat(container.isRunning()).isTrue();
        assertThat(kafkaMessageConsumerFactory.isRunning()).isTrue();
    }

    private static JmeSimpleTestEvent createDomainEvent() {
        return JmeSimpleTestEventBuilder.create()
                .idempotenceId("idempotence-id")
                .message("test")
                .serviceName("service-name")
                .build();
    }
}
