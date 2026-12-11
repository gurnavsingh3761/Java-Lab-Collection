package labs;

import java.util.concurrent.*;

public class Lab22_24_ExecutorService {
    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(3);
        for (int i = 1; i <= 5; i++) {
            final int task = i;
            pool.submit(() -> System.out.println("Task " + task + " executed by "
                    + Thread.currentThread().getName()));
        }
        pool.shutdown();
        try {
            if (!pool.awaitTermination(10, TimeUnit.SECONDS)) pool.shutdownNow();
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }
        System.out.println("Executor terminated: " + pool.isTerminated());
    }
}
