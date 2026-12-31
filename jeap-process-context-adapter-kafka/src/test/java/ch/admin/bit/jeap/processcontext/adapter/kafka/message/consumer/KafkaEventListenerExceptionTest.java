package ch.admin.bit.jeap.processcontext.adapter.kafka.message.consumer;

import ch.admin.bit.jeap.messaging.avro.errorevent.MessageHandlerExceptionInformation.Temporality;
import ch.admin.bit.jeap.messaging.kafka.errorhandling.DefaultExceptionTemporalityResolver;
import ch.admin.bit.jeap.processcontext.adapter.kafka.KafkaProducerException;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessResourceFailureException;

import java.sql.SQLException;

import static org.assertj.core.api.Assertions.assertThat;

class KafkaEventListenerExceptionTest {

    @Test
    void from_leavesTemporalityToMessagingResolver() {
        SQLException failover = new SQLException("The active SQL connection has changed", "08S02");
        DataAccessResourceFailureException exception =
                new DataAccessResourceFailureException("could not execute statement", failover);

        KafkaEventListenerException result = KafkaEventListenerException.from(exception);

        assertThat(result.getTemporality()).isEqualTo(Temporality.UNKNOWN);
        assertThat(result.getErrorCode()).isEqualTo("ERROR_CONSUMING_EVENT");
        assertThat(result.getCause()).isSameAs(exception);
    }

    @Test
    void from_databaseFailover_isResolvedAsTemporaryByMessagingResolver() {
        SQLException failover = new SQLException("The active SQL connection has changed", "08S02");

        KafkaEventListenerException result = KafkaEventListenerException.from(
                new DataAccessResourceFailureException("could not execute statement", failover));

        assertThat(new DefaultExceptionTemporalityResolver().resolve(result)).contains(Temporality.TEMPORARY);
    }

    @Test
    void from_internalEventNotSent_isTemporary() {
        KafkaProducerException producerException = new KafkaProducerException("Cannot send event",
                new IllegalStateException("Cannot perform operation after producer has been closed"));

        KafkaEventListenerException result = KafkaEventListenerException.from(
                new RuntimeException("Failed processing message", producerException));

        assertThat(result.getTemporality()).isEqualTo(Temporality.TEMPORARY);
        assertThat(result.getErrorCode()).isEqualTo("INTERNAL_EVENT_NOT_SENT");
    }
}
