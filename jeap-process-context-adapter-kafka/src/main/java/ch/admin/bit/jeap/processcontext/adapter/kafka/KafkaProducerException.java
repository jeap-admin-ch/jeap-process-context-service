package ch.admin.bit.jeap.processcontext.adapter.kafka;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/**
 * An event published by the PCS (an internal event or a process event) could not be sent, e.g. because the producer
 * was closed during a shutdown or the broker was not available. The Kafka consumers report a message that failed with
 * this exception as a temporary error.
 */
public class KafkaProducerException extends RuntimeException {
    public KafkaProducerException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * @return true if the throwable is a {@link KafkaProducerException} or is caused by one
     */
    public static boolean isCauseOf(Throwable throwable) {
        Set<Throwable> visited = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Throwable current = throwable; current != null && visited.add(current); current = current.getCause()) {
            if (current instanceof KafkaProducerException) {
                return true;
            }
        }
        return false;
    }
}
