package task2;

import java.util.Random;

public class Producer implements Runnable {
    private Buffer Buffer;

    public Producer(Buffer Buffer) {
        this.Buffer = Buffer;
    }

    public void run() {
        String importantInfo[] = {
                "BLA",
                "BLE",
                "BLU",
                "BLI"
        };
        Random random = new Random();

        for (int i = 0; i < importantInfo.length; i++) {
            Buffer.put(importantInfo[i]);
            try {
                Thread.sleep(random.nextInt(5000));
            } catch (InterruptedException e) {
            }
        }
        Buffer.put("DONE");
    }
}
