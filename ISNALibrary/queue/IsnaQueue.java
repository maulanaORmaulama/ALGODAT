package queue;

public class IsnaQueue<T> {

    private static final int DEFAULT_CAPACITY = 8;

    private Object[] data;
    private int head;
    private int size;

    public IsnaQueue() {
        this(DEFAULT_CAPACITY);
    }

    public IsnaQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Kapasitas harus lebih dari 0");
        }
        data = new Object[capacity];
    }

    public void enqueue(T item) {
        if (size == data.length) {
            resize(data.length * 2);
        }
        data[(head + size) % data.length] = item;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        T item = (T) data[head];
        data[head] = null;
        head = (head + 1) % data.length;
        size--;
        return item;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        return (T) data[head];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void resize(int newCapacity) {
        Object[] newData = new Object[newCapacity];
        for (int i = 0; i < size; i++) {
            newData[i] = data[(head + i) % data.length];
        }
        data = newData;
        head = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) sb.append(", ");
            sb.append(data[(head + i) % data.length]);
        }
        return sb.append("]").toString();
    }
}