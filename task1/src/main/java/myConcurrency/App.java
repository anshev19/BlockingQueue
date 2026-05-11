package myConcurrency;

/**
 * MyBlockingQueue
 */
public class App {
    public static void main(String[] args) {
        final MyBlockingQueue<Runnable> queue = new MyBlockingQueue<>(Runnable.class, 10);

        Runnable producer = () -> {
            try {
                for (int i = 0; i < 20; i++) {
                    final int index = i;
                    queue.enqueue(() -> System.out.println("task" + index));
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Queue after putting elements: " + queue.size());
        };

        Runnable consumer = () -> {
            try {
                for (int i = 0; i < 20; i++) {
                    Runnable task = queue.dequeue();
                    Thread taskThread = new Thread(task);
                    taskThread.start();
                    taskThread.join();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Queue size after taking elements: " + queue.size());
        };

        Thread producerThread = new Thread(producer);
        Thread consumerThread = new Thread(consumer);
        System.out.println("Queue size before start: " + queue.size());
        consumerThread.start();
        producerThread.start();
    }
}
