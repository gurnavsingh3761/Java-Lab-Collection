package labs;

public class Lab10_12_ThreadLifecycle {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try {
                System.out.println("Worker running");
                Thread.sleep(1000); // TIMED_WAITING
                System.out.println("Worker resumed");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Worker");

        System.out.println("Before start: " + worker.getState()); // NEW
        worker.start();
        Thread.sleep(100);
        System.out.println("After start: " + worker.getState());  // usually TIMED_WAITING
        worker.join();
        System.out.println("After join: " + worker.getState());   // TERMINATED

        Thread daemon = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("Daemon background service");
                try { Thread.sleep(300); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        }, "Daemon");
        daemon.setDaemon(true);
        daemon.setPriority(Thread.MIN_PRIORITY);
        daemon.start();
        System.out.println("Daemon flag: " + daemon.isDaemon()
                + ", priority: " + daemon.getPriority());
        Thread.sleep(650);
    }
}
