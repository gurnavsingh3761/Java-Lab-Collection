package labs;

public class Lab13_15_RaceCondition {
    static class BankAccount {
        private int balance = 1000;
        // Deliberately unsafe method to demonstrate a race condition.
        void withdrawUnsafe(int amount) {
            if (balance >= amount) {
                try { Thread.sleep(20); } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                balance -= amount;
            }
        }
        synchronized void withdrawSafe(int amount) {
            if (balance >= amount) balance -= amount;
        }
        int getBalance() { return balance; }
    }

    public static void main(String[] args) throws InterruptedException {
        BankAccount unsafe = new BankAccount();
        Thread a = new Thread(() -> unsafe.withdrawUnsafe(700));
        Thread b = new Thread(() -> unsafe.withdrawUnsafe(700));
        a.start(); b.start(); a.join(); b.join();
        System.out.println("Balance without synchronization (may be invalid): "
                + unsafe.getBalance());

        BankAccount safe = new BankAccount();
        Thread c = new Thread(() -> safe.withdrawSafe(700));
        Thread d = new Thread(() -> safe.withdrawSafe(700));
        c.start(); d.start(); c.join(); d.join();
        System.out.println("Balance with synchronized withdrawal: " + safe.getBalance());
    }
}
