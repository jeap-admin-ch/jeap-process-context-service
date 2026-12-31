package ch.admin.bit.jeap.processcontext.adapter.kafka.message.consumer;

import ch.admin.bit.jeap.messaging.kafka.properties.KafkaProperties;
import ch.admin.bit.jeap.processcontext.adapter.kafka.message.ProcessContextKafkaConfiguration;
import ch.admin.bit.jeap.processcontext.adapter.kafka.message.filter.MessageFilterConfigurationException;
import ch.admin.bit.jeap.processcontext.domain.message.MessageReceiver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.listener.AbstractMessageListenerContainer;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.listener.ContainerProperties;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KafkaMessageConsumerFactoryTest {

    @Mock
    private BeanFactory beanFactory;

    @Mock
    private KafkaProperties kafkaProperties;

    @Mock
    private ProcessContextKafkaConfiguration processContextKafkaConfiguration;

    @BeforeEach
    void setup(){
        when(kafkaProperties.getDefaultClusterName()).thenReturn(KafkaProperties.DEFAULT_CLUSTER);
    }

    @Test
    void startConsumer_withDefaultCluster() {
        var mockedContainerFactory = mock(ConcurrentKafkaListenerContainerFactory.class);
        var mockedContainer = mock(ConcurrentMessageListenerContainer.class);
        when(mockedContainerFactory.createContainer(anyString())).thenReturn(mockedContainer);
        when(mockedContainer.getContainerProperties()).thenReturn(mock(ContainerProperties.class));
        when(beanFactory.getBean("kafkaListenerContainerFactory")).thenReturn(mockedContainerFactory);

        KafkaMessageConsumerFactory factory = new KafkaMessageConsumerFactory("appName", kafkaProperties, beanFactory, processContextKafkaConfiguration);

        assertDoesNotThrow(() -> factory.startConsumer("topicName", "messageName", null, mock(MessageReceiver.class)));
    }

    @Test
    void startConsumer_withDefinedCluster() {
        var mockedContainerFactory = mock(ConcurrentKafkaListenerContainerFactory.class);
        var mockedContainer = mock(ConcurrentMessageListenerContainer.class);
        when(mockedContainerFactory.createContainer(anyString())).thenReturn(mockedContainer);
        when(mockedContainer.getContainerProperties()).thenReturn(mock(ContainerProperties.class));
        when(beanFactory.getBean("clusterAKafkaListenerContainerFactory")).thenReturn(mockedContainerFactory);

        KafkaMessageConsumerFactory factory = new KafkaMessageConsumerFactory("appName", kafkaProperties, beanFactory, processContextKafkaConfiguration);

        assertDoesNotThrow(() -> factory.startConsumer("topicName", "messageName", "clusterA", mock(MessageReceiver.class)));
    }

    @Test
    void startConsumer_withUndefinedCluster_throwsException() {
        KafkaMessageConsumerFactory factory = new KafkaMessageConsumerFactory("appName", kafkaProperties, beanFactory, processContextKafkaConfiguration);
        when(beanFactory.getBean(anyString())).thenThrow(new NoSuchBeanDefinitionException("name"));

        assertThrows(IllegalStateException.class, () -> factory.startConsumer("topicName", "messageName", "clusterNotDefined", mock(MessageReceiver.class)));
    }

    @Test
    void startConsumer_withMessageFilterClassNotFound_throwsException() {
        Map<String, String> messageFilters = Map.of("messageName", "foo.bar");
        when(processContextKafkaConfiguration.getFilters()).thenReturn(messageFilters);

        KafkaMessageConsumerFactory factory = new KafkaMessageConsumerFactory("appName", kafkaProperties, beanFactory, processContextKafkaConfiguration);

        MessageFilterConfigurationException exception = assertThrows(MessageFilterConfigurationException.class, () -> factory.startConsumer("topicName", "messageName", null, mock(MessageReceiver.class)));
        assertThat(exception.getMessage()).isEqualTo("Error while creating MessageFilter instance of foo.bar");
        assertThat(exception.getCause()).isInstanceOf(ClassNotFoundException.class);
    }

    @Test
    void startConsumer_withDefaultClusterAndMessageFilter() {
        var mockedContainerFactory = mock(ConcurrentKafkaListenerContainerFactory.class);
        var mockedContainer = mock(ConcurrentMessageListenerContainer.class);
        when(mockedContainerFactory.createContainer(anyString())).thenReturn(mockedContainer);
        when(mockedContainer.getContainerProperties()).thenReturn(mock(ContainerProperties.class));
        when(beanFactory.getBean("kafkaListenerContainerFactory")).thenReturn(mockedContainerFactory);
        Map<String, String> messageFilters = Map.of("messageName", "ch.admin.bit.jeap.processcontext.adapter.kafka.message.filter.TestMessageFilter");
        when(processContextKafkaConfiguration.getFilters()).thenReturn(messageFilters);

        KafkaMessageConsumerFactory factory = new KafkaMessageConsumerFactory("appName", kafkaProperties, beanFactory, processContextKafkaConfiguration);

        assertDoesNotThrow(() -> factory.startConsumer("topicName", "messageName", null, mock(MessageReceiver.class)));
    }

    @Test
    void startConsumer_withMessageFilterDoesntImplementInterface_throwsException() {
        Map<String, String> messageFilters = Map.of("messageName", "ch.admin.bit.jeap.processcontext.adapter.kafka.message.filter.TestMessageFilterWithoutImplements");
        when(processContextKafkaConfiguration.getFilters()).thenReturn(messageFilters);

        KafkaMessageConsumerFactory factory = new KafkaMessageConsumerFactory("appName", kafkaProperties, beanFactory, processContextKafkaConfiguration);

        MessageFilterConfigurationException exception = assertThrows(MessageFilterConfigurationException.class, () -> factory.startConsumer("topicName", "messageName", null, mock(MessageReceiver.class)));
        assertThat(exception.getMessage()).isEqualTo("Error while creating MessageFilter instance of ch.admin.bit.jeap.processcontext.adapter.kafka.message.filter.TestMessageFilterWithoutImplements");

        assertThat(exception.getCause()).isInstanceOf(ClassCastException.class);
    }

    @Test
    void stop_withCallback_runsCallbackOnlyAfterAllContainersStopped() {
        KafkaMessageConsumerFactory factory = new KafkaMessageConsumerFactory("appName", kafkaProperties, beanFactory, processContextKafkaConfiguration);
        factory.start();
        ConcurrentMessageListenerContainer<?, ?> first = startConsumerWithMockedContainer(factory, "topicA");
        ConcurrentMessageListenerContainer<?, ?> second = startConsumerWithMockedContainer(factory, "topicB");
        AtomicBoolean callbackRun = new AtomicBoolean();

        factory.stop(() -> callbackRun.set(true));

        Runnable firstStopped = captureStopCallback(first);
        Runnable secondStopped = captureStopCallback(second);
        assertThat(factory.isRunning()).isFalse();
        firstStopped.run();
        assertThat(callbackRun).isFalse();
        secondStopped.run();
        assertThat(callbackRun).isTrue();
    }

    @Test
    void stop_withCallbackAndNoContainers_runsCallback() {
        KafkaMessageConsumerFactory factory = new KafkaMessageConsumerFactory("appName", kafkaProperties, beanFactory, processContextKafkaConfiguration);
        factory.start();
        AtomicBoolean callbackRun = new AtomicBoolean();

        factory.stop(() -> callbackRun.set(true));

        assertThat(callbackRun).isTrue();
    }

    @Test
    void start_afterStop_restartsStoppedContainers() {
        KafkaMessageConsumerFactory factory = new KafkaMessageConsumerFactory("appName", kafkaProperties, beanFactory, processContextKafkaConfiguration);
        // Spring starts the lifecycle beans before the consumers are started on ApplicationStartedEvent
        factory.start();
        ConcurrentMessageListenerContainer<?, ?> container = startConsumerWithMockedContainer(factory, "topicA");
        factory.stop();

        factory.start();

        verify(container, times(2)).start();
        assertThat(factory.isRunning()).isTrue();
    }

    @Test
    void start_doesNotRestartRunningContainers() {
        KafkaMessageConsumerFactory factory = new KafkaMessageConsumerFactory("appName", kafkaProperties, beanFactory, processContextKafkaConfiguration);
        factory.start();
        ConcurrentMessageListenerContainer<?, ?> container = startConsumerWithMockedContainer(factory, "topicA");
        when(container.isRunning()).thenReturn(true);

        factory.start();

        verify(container, times(1)).start();
    }

    @Test
    void getPhase_stopsWithListenerContainersBeforeProducerFactories() {
        KafkaMessageConsumerFactory factory = new KafkaMessageConsumerFactory("appName", kafkaProperties, beanFactory, processContextKafkaConfiguration);

        assertThat(factory.getPhase()).isEqualTo(AbstractMessageListenerContainer.DEFAULT_PHASE);
        // Spring stops lifecycle beans with a higher phase first
        assertThat(factory.getPhase()).isGreaterThan(new DefaultKafkaProducerFactory<>(Map.of()).getPhase());
    }

    @SuppressWarnings("unchecked")
    private ConcurrentMessageListenerContainer<?, ?> startConsumerWithMockedContainer(KafkaMessageConsumerFactory factory, String topicName) {
        var mockedContainerFactory = mock(ConcurrentKafkaListenerContainerFactory.class);
        var mockedContainer = mock(ConcurrentMessageListenerContainer.class);
        when(mockedContainerFactory.createContainer(topicName)).thenReturn(mockedContainer);
        when(mockedContainer.getContainerProperties()).thenReturn(mock(ContainerProperties.class));
        when(beanFactory.getBean("kafkaListenerContainerFactory")).thenReturn(mockedContainerFactory);
        factory.startConsumer(topicName, "messageName", null, mock(MessageReceiver.class));
        return mockedContainer;
    }

    private static Runnable captureStopCallback(ConcurrentMessageListenerContainer<?, ?> container) {
        ArgumentCaptor<Runnable> callback = ArgumentCaptor.forClass(Runnable.class);
        verify(container).stop(callback.capture());
        return callback.getValue();
    }
}
