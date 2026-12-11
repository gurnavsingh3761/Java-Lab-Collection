package labs;

public class Lab07_09_ThreadControl {
    public static void main(String[] args) throws InterruptedException {
        Thread slow = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Slow task step " + i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.out.println("Slow task was interrupted.");
                Thread.currentThread().interrupt();
            }
        }, "Slow-Thread");

        Thread first = new Thread(() -> System.out.println("First independent task"), "First");
        Thread second = new Thread(() -> System.out.println("Second task runs after First"), "Second");

        slow.start();
        first.start();
        first.join();                 // Wait for first to finish
        second.start();
        Thread.sleep(700);
        slow.interrupt();             // Interrupt the sleeping thread
        slow.join();
        second.join();
        System.out.println("Main thread finished.");
    }
}
