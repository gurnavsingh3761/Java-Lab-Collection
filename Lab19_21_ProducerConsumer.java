package labs;

import java.util.*;

public class Lab19_21_ProducerConsumer {
    static class BoundedBuffer<T> {
        private final Queue<T> queue = new LinkedList<>();
        private final int capacity;
        BoundedBuffer(int capacity) { this.capacity = capacity; }

        public synchronized void put(T item) throws InterruptedException {
            while (queue.size() == capacity) wait(); // buffer full
            queue.add(item);
            System.out.println("Produced: " + item + " | buffer=" + queue);
            notifyAll();
        }
        public synchronized T take() throws InterruptedException {
            while (queue.isEmpty()) wait(); // buffer empty
            T item = queue.remove();
            System.out.println("Consumed: " + item + " | buffer=" + queue);
            notifyAll();
            return item;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        BoundedBuffer<Integer> buffer = new BoundedBuffer<>(3);
        Thread producer = new Thread(() -> {
            try { for (int i = 1; i <= 8; i++) { buffer.put(i); Thread.sleep(100); } }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        Thread consumer = new Thread(() -> {
            try { for (int i = 1; i <= 8; i++) { buffer.take(); Thread.sleep(250); } }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        producer.start(); consumer.start();
        producer.join(); consumer.join();
    }
}
