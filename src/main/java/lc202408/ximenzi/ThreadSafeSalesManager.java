package lc202408.ximenzi;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.StampedLock;

public class ThreadSafeSalesManager {
    StampedLock lock = new StampedLock();
    Map<String, AtomicInteger> map = new HashMap<>();

    public void addProduct(String productId, int amount) throws InvalidStockException {
        long stamp = lock.writeLock();
        try {
            map.computeIfAbsent(productId, (key -> new AtomicInteger(0)));
            AtomicInteger stock = map.get(productId);
            stock.addAndGet(amount);
            if (stock.get() < 0) {
                throw new InvalidStockException();
            }
        } finally {
            lock.unlockWrite(stamp);
        }
    }

    public void sellProduct(String productId, int amount) throws InvalidStockException, InsufficientStockException {
        long stamp = lock.writeLock();
        try {
            AtomicInteger stock = map.computeIfAbsent(productId, (key -> new AtomicInteger(0)));
            if (stock.get() < 0)
                throw new InvalidStockException();
            if (stock.get() < amount)
                throw new InsufficientStockException();
            stock.getAndSet(stock.get() - amount);
        } finally {
            lock.unlockWrite(stamp);
        }
    }

    public int getAmount(String productId) {
        long stamp = lock.readLock();
        try {
            return map.computeIfAbsent(productId, (key -> new AtomicInteger(0))).get();
        } finally {
            lock.unlockRead(stamp);
        }
    }
}

class InsufficientStockException extends Exception{}

class InvalidStockException extends Exception{}


