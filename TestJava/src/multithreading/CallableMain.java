package multithreading;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class CallableMain {
    public static void main(String args[]){
        ExecutorService service = Executors.newFixedThreadPool(2);
        List<Future> futures = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            Future<Integer> future = service.submit(new TestCallable());
            futures.add(future);
        }
        for (int i = 0; i < 5; i++) {
            Future<Integer> future = futures.get(i);
            /*try {
                future.get(1, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            } catch (TimeoutException e) {
                throw new RuntimeException(e);
            }
            future.cancel(false);//cancel the task
            future.isCancelled();//return true if task was cancelled
            future.isDone();*///return true is task is completed
            try {
                Integer res = future.get();
                System.out.println(res);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
