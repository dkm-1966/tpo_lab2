package task2.modified;

import java.util.Random;

public class Producer implements Runnable {
    private final Buffer Buffer;
    private final int size;

    public Producer(Buffer Buffer, int size) {
        this.Buffer = Buffer;
        this.size = size;
    }

    public void run() {
        Random random = new Random();
        int[] data = new int[size];
        for (int i = 0; i < size; i++) {
            data[i] = random.nextInt(10_000);
        }

        for (int i = 0; i < size; i++) {
            Buffer.put(data[i]);
        }
        Buffer.put(null);
    }
}
