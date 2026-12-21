package queue;

public class EmptyQueueException extends RuntimeException {

    public EmptyQueueException() {
        super("queue kosong");
    }
}