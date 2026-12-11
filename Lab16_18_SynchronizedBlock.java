package labs;

public class Lab16_18_SynchronizedBlock {
    static class SharedReport {
        private int criticalTotal = 0;
        private int independentTotal = 0;
        private final Object lock = new Object();

        void addCritical(int value) {
            // Only the critical section is synchronized, not the whole method.
            synchronized (lock) { criticalTotal += value; }
        }
        void addIndependent(int value) {
            independentTotal += value; // independent operation
        }
        synchronized int getCriticalTotal() { return criticalTotal; }
        int getIndependentTotal() { return independentTotal; }
    }

    public static void main(String[] args) throws InterruptedException {
        SharedReport report = new SharedReport();
        Runnable work = () -> {
            for (int i = 0; i < 10000; i++) {
                report.addCritical(1);
                report.addIndependent(1);
            }
        };
        Thread t1 = new Thread(work), t2 = new Thread(work);
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println("Synchronized-block total: " + report.getCriticalTotal());
        System.out.println("Independent total (race possible): " + report.getIndependentTotal());
    }
}
