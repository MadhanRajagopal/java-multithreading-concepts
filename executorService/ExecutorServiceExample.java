package executorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceExample {

    public static void main(String[] args) {
        final int nThreads =40;


        System.out.println("My Machine processors count ::"+Runtime.getRuntime().availableProcessors());


        ExecutorService executor = Executors.newFixedThreadPool(nThreads);

        Runnable task = () -> {
            long sum = 0;
            for (long i = 0; i < 1_000_000_000L; i++) {
                sum += i;
            }
            System.out.println("Done by " + Thread.currentThread().getName());
        };

        for (int i = 1; i <= nThreads; i++) {
            executor.execute(task);
        }
        executor.shutdown();
    }
}
