package executorService;

import java.util.concurrent.*;

public class CallableExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        Callable<String> task = () ->{
            Thread.sleep(3000);
            return String.format("%s execution completed",Thread.currentThread().getName());
        };
        Future<String> results = null;
        ExecutorService executor = Executors.newFixedThreadPool(3);
        System.out.println("executing task started");
           results = executor.submit(task);
        //System.out.println(results.get());
        System.out.println("end");


    }
}
