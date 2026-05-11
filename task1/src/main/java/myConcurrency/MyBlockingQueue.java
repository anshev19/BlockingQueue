package myConcurrency;

import java.lang.reflect.Array;

public class MyBlockingQueue<T> {
    private final T[] array;
    private int takeIndex = 0;
    private int putIndex = 0;
    private int count = 0;

    @SuppressWarnings("unchecked")
    public MyBlockingQueue(Class<T> type, int size) {
        array = (T[]) Array.newInstance(type, size);
    }

    public synchronized void enqueue(T obj) throws InterruptedException {
        if (count == array.length) {
            System.out.println("Waiting for a free cell for putting an element...");
            wait();
        }
        array[putIndex] = obj;
        if (++putIndex == array.length) {
            putIndex = 0;
        }
        count++;
        notify();
    }

    public synchronized T dequeue() throws InterruptedException {
        if (count == 0) {
            System.out.println("Waiting for a new element to be taken...");
            wait();
        }
        T t = array[takeIndex];
        if (++takeIndex == array.length) {
            takeIndex = 0;
        }
        count--;
        notify();
        return t;
    }

    public int size() {
        return count;
    }
}
