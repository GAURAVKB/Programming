package multithreading.waitNotify;

public class PrintOddEven{
    static int counter = 0;

    public void printEven() throws InterruptedException {
        synchronized (this) {
            while(counter<10) {
                while (counter % 2 != 0 && counter < 10) {
                    wait();
                }
                System.out.println(counter);
                counter++;
                notify();
            }
        }
    }

    public void printOdd() throws InterruptedException {
        synchronized (this) {
            while(counter<10) {
                while (counter % 2 == 0) {
                    wait();
                }
                System.out.println(counter);
                counter++;
                notify();
            }
        }
    }
}
