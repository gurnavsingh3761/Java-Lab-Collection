package labs;

public class Lab04_06_ThreadCreation {
    static class ExtendedTask extends Thread {
        public void run() {
            for (int i = 1; i <= 5; i++)
                System.out.println(getName() + " (extends Thread): " + i);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new ExtendedTask();
        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 5; i++)
                System.out.println(Thread.currentThread().getName() + " (Runnable): " + i);
        }, "Runnable-Task");

        t1.setName("Extended-Task");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Both threads completed.");
    }
}
