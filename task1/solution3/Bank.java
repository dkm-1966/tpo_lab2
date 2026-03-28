package task1.solution3;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Bank {
    public static final int NTEST = 10000;
    private final int[] accounts;
    private long ntransacts = 0;
    private final ReadWriteLock rwLock = new ReentrantReadWriteLock();

    public Bank(int n, int initialBalance) {
        accounts = new int[n];
        for (int i = 0; i < accounts.length; i++) {
            accounts[i] = initialBalance;
        }
        ntransacts = 0;
    }

    public void transfer(int from, int to, int amount) {
        rwLock.writeLock().lock();
        try {
            accounts[from] -= amount;
            accounts[to] += amount;
            ntransacts++;
            if (ntransacts % NTEST == 0)
                printSum();
        } finally {
            rwLock.writeLock().unlock();
        }
    }

    public void test() {
        rwLock.readLock().lock();
        try {
            printSum();
        } finally {
            rwLock.readLock().unlock();
        }
    }

    private void printSum() {
        int sum = 0;
        for (int i = 0; i < accounts.length; i++)
            sum += accounts[i];
        System.out.println("Transactions: " + ntransacts + " Sum: " + sum);
    }

    public int size() {
        return accounts.length;
    }
}