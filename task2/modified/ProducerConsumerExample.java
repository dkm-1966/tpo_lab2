package task2.modified;

public class ProducerConsumerExample {

    static void runTest(int size) throws InterruptedException {
        System.out.println("Test with array size: " + size);
        Buffer Buffer = new Buffer();
        Consumer consumer = new Consumer(Buffer, size);

        Thread producerThread = new Thread(new Producer(Buffer, size));
        Thread consumerThread = new Thread(consumer);

        long start = System.currentTimeMillis();
        producerThread.start();
        consumerThread.start();

        producerThread.join();
        consumerThread.join();
        long elapsed = System.currentTimeMillis() - start;

        int received = consumer.getReceivedCount();
        boolean correct = received == size;
        System.out.printf("Produced: %d, Consumed: %d, Time: %d ms, Result: %s%n%n",
                size, received, elapsed, correct ? "CORRECT" : "ERROR (mismatch!)");
    }

    public static void main(String[] args) throws InterruptedException {
        runTest(50);
        runTest(100);
        runTest(1000);
        runTest(5000);
    }
}
