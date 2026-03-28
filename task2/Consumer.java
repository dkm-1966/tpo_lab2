package task2;

import java.util.Random;

public class Consumer implements Runnable {
    private Buffer Buffer;

    public Consumer(Buffer Buffer) {
        this.Buffer = Buffer;
    }

    public void run() {
        Random random = new Random();
        for (String message = Buffer.take(); !message.equals("DONE"); message = Buffer.take()) {
            System.out.format("MESSAGE RECEIVED: %s%n", message);
            try {
                Thread.sleep(random.nextInt(5000));
            } catch (InterruptedException e) {
            }
        }
    }
}
