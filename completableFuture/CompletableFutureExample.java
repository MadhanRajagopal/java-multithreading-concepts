package completableFuture;

import java.util.concurrent.CompletableFuture;

import static java.lang.Thread.sleep;

public class CompletableFutureExample {
    public static void main(String[] args) {
        CompletableFuture<Integer> future1 =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    return 10;
                });

//        Integer output =  future1.join();
//        System.out.println("Future 1 Result ::"+output);

        CompletableFuture<Void> future2 =
                CompletableFuture.runAsync(() -> {
                    System.out.println("Running...");
                });


        //Transforming Result

       /* thenApply ->   will reture CompletableFuture
        thenAccept -> will return void    */
        future1.thenApply(result -> result * 10).thenAccept(result -> System.out.println("Result : " + result));  // consumes no return


//  Combining Multiple Async Tasks

        CompletableFuture<Integer> f1 =
                CompletableFuture.supplyAsync(() -> 10);

        CompletableFuture<Integer> f2 =
                CompletableFuture.supplyAsync(() -> 20);

        CompletableFuture<Integer> combined = f1.thenCombine(f2,
                (result1, result2) -> result1 + result2);

        System.out.println("Combined multiple async tasks result ::" + combined.join());
        //To make sure all futures to complete and execute further steps

        CompletableFuture<Void> all =
                CompletableFuture.allOf(future1, future2);

        all.join();


        // Exception handling

        CompletableFuture.supplyAsync(() -> {
                    throw new RuntimeException("Error");
                })
                .exceptionally(ex -> {
                    System.out.println("Handled: " + ex.getMessage());
                    return 0;
                });


        CompletableFuture.supplyAsync(() -> 10)
                .handle((result, ex) -> {  //handles success + failure
                    if (ex != null) return 0;
                    return result * 2;
                });
    }
}
