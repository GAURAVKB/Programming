package multithreading;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingDeque;

public class ProdConsBlockingQue {
    static ArrayBlockingQueue<Item> que = new ArrayBlockingQueue<Item>(10);
    public static void main(String [] args) throws InterruptedException {
        final Runnable producer = () ->{
            while(true){
                try {
                    que.put(new Item());
                    System.out.println("p"+que.size());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        final Runnable consumer = ()->{
            while(true){
                try {
                    que.take();
                    System.out.println("c"+que.size());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        new Thread(producer).start();
        new Thread(producer).start();
        new Thread(consumer).start();
        new Thread(consumer).start();

        Thread.sleep(1000);
    }
}
