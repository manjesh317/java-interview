package completablefuture_vs_future;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {

    public static void main(String[] args) {

        CompletableFuture<String> future =
                CompletableFuture.supplyAsync(() -> {

                    System.out.println("Processing task...");

                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    return "Task Completed";
                });

        System.out.println("Main thread continues...");
        try {

        future.thenAccept(result ->
                System.out.println("Result : " + result)
        );
//            System.out.println("Before get()");
//
//            String result = future.get();
//
//            System.out.println(result);
//
//            System.out.println("After get()");


        System.out.println("Doing other work...");

        // Prevent main thread from exiting immediately

            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
//        catch (ExecutionException e) {
//            throw new RuntimeException(e);
//        }
    }
}