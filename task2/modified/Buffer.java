package task2.modified;

public class Buffer {
    private Integer value;
    private boolean empty = true;

    // Returns null as the "DONE" sentinel
    public synchronized Integer take() {
        while (empty) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        empty = true;
        notifyAll();
        return value;
    }

    // Pass null to signal "DONE"
    public synchronized void put(Integer value) {
        while (!empty) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        empty = false;
        this.value = value;
        notifyAll();
    }
}
