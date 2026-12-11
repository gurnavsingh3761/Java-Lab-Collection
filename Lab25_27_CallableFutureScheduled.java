package labs;

import java.util.concurrent.*;

public class Lab25_27_CallableFutureScheduled {
    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(3);
        Future<Integer> factorial = pool.submit(() -> {
            int result = 1;
            for (int i = 1; i <= 5; i++) result *= i;
            return result;
        });
        Future<Integer> square = pool.submit(() -> 12 * 12);
        Future<Integer> sum = pool.submit(() -> 10 + 20 + 30);
        System.out.println("5! = " + factorial.get());
        System.out.println("12 squared = " + square.get());
        System.out.println("Sum = " + sum.get());
        pool.shutdown();

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        ScheduledFuture<?> scheduled = scheduler.schedule(
                () -> System.out.println("Scheduled task executed after 2 seconds"),
                2, TimeUnit.SECONDS);
        scheduled.get();
        scheduler.shutdown();
    }
}
