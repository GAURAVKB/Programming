package multithreading;

import java.util.concurrent.CompletableFuture;

public class ProdConsWaitNotify {
    public static void main(String args []){
        final Runnable producer = () ->{
            synchronized (ProdConsWaitNotify.class){

            }
        };
//        final synchronized Runnable consumer = ()->{
//            synchronized (ProdConsWaitNotify.class){
//
//            }
//        };
        }
}
