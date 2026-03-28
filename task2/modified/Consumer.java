package task2.modified;

public class Consumer implements Runnable {
    private final Buffer Buffer;
    private final int expectedSize;
    private volatile int receivedCount = 0;

    public Consumer(Buffer Buffer, int expectedSize) {
        this.Buffer = Buffer;
        this.expectedSize = expectedSize;
    }

    public int getReceivedCount() {
        return receivedCount;
    }

    public void run() {
        Integer value;
        while ((value = Buffer.take()) != null) {
            receivedCount++;
            if (receivedCount <= 5 || receivedCount == expectedSize) {
                System.out.printf("%d/%d received: %d%n", receivedCount, expectedSize, value);
            } else if (receivedCount == 6) {
                System.out.println("intermediate values omitted");
            }
        }
    }
}
