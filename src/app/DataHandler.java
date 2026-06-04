package app;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DataHandler {

    private final Lock lock = new ReentrantLock();

    public void modify(int[] numbers) {
        lock.lock();
        try {
            for (int i = 0; i < numbers.length; i++) {
                numbers[i] = numbers[i] * 3;
            }
        } finally {
            lock.unlock();
        }
    }
}
