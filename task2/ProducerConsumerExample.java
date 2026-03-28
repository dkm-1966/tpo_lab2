package task2;

public class ProducerConsumerExample {
    public static void main(String[] args) {
        Buffer Buffer = new Buffer();
        (new Thread(new Producer(Buffer))).start();
        (new Thread(new Consumer(Buffer))).start();
    }
}
