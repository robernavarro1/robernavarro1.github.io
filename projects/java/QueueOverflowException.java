/** Thrown when add() is called on a full queue. */
public class QueueOverflowException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public QueueOverflowException() {
        super("Queue is full");
    }

    public QueueOverflowException(String message) {
        super(message);
    }
}
