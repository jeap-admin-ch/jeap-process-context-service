package ch.admin.bit.jeap.processcontext.adapter.kafka.message.consumer;

import ch.admin.bit.jeap.messaging.avro.errorevent.MessageHandlerException;
import ch.admin.bit.jeap.processcontext.adapter.kafka.KafkaProducerException;
import lombok.Getter;

@Getter
public class KafkaEventListenerException extends MessageHandlerException {

    private KafkaEventListenerException(String errorCode, String description, Temporality temporality, Throwable cause) {
        super(temporality, cause, null, errorCode, description);
    }

    // Otherwise, the temporality is resolved by jEAP messaging; unresolved failures are handled as permanent
    public static KafkaEventListenerException from(Exception e) {
        if (KafkaProducerException.isCauseOf(e)) {
            return new KafkaEventListenerException("INTERNAL_EVENT_NOT_SENT",
                    "An internal event could not be sent",
                    Temporality.TEMPORARY, e
            );
        }
        return new KafkaEventListenerException("ERROR_CONSUMING_EVENT",
                "Error while consuming event",
                Temporality.UNKNOWN, e
        );
    }
}
