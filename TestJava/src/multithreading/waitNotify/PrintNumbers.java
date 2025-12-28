package multithreading.waitNotify;

public class PrintNumbers{
    public static void main(String args[]){
        PrintOddEven printOdd = new PrintOddEven();
        PrintOddEven printEven = new PrintOddEven();
        Thread t1 = new Thread(new Runnable (){
            @Override
            public void run() {
                try {
                    printEven.printEven();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread t2 = new Thread(new Runnable (){
            @Override
            public void run() {
                try {
                    printEven.printOdd();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        t1.start();
        t2.start();
    }
}
