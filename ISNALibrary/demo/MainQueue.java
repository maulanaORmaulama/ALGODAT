package demo;

import queue.EmptyQueueException;
import queue.IsnaQueue;

public class MainQueue {

    public static void main(String[] args) {
        IsnaQueue<String> queue = new IsnaQueue<>();
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        System.out.println("Antrian    : " + queue);
        System.out.println("Peek       : " + queue.peek());
        System.out.println("Dequeue    : " + queue.dequeue());
        System.out.println("Setelahnya : " + queue + ", size=" + queue.size());

        try {
            new IsnaQueue<Integer>().dequeue();
        } catch (EmptyQueueException e) {
            System.out.println("Error (diharapkan): " + e.getMessage());
        }
    }
}