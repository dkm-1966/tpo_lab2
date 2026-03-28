package task4;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        for (int line = 0; line < 90; line++) {

            Thread t1 = new Thread(() -> System.out.print("|"));
            Thread t2 = new Thread(() -> System.out.print("\\"));
            Thread t3 = new Thread(() -> System.out.print("/"));

            t1.start();
            t2.start();
            t3.start();

            t1.join();
            t2.join();
            t3.join();

            System.out.println();
        }
    }
}
