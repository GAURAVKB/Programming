package multithreading;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadMain {

    public static void main(String args[]){
        System.out.println(Runtime.getRuntime().availableProcessors());
        ExecutorService service = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
        for (int i = 0; i <5 ; i++) {
            /*Thread t = new Thread(new TestThread());
            t.start();*/
            service.execute(new TestThread());

        }
    }
}
