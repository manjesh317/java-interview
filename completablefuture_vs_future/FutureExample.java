package completablefuture_vs_future;

import java.util.concurrent.*;

public class FutureExample {

    public static void main(String[] args) {

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Future<String> future = executorService.submit(() -> {

            System.out.println("Processing task...");
            Thread.sleep(3000);

            return "Task Completed";
        });

        System.out.println("Main thread continues...");

        try {
            // Blocking call
            String result = future.get();

            System.out.println("Result : " + result);

        } catch (Exception e) {
            e.printStackTrace();
        }

        executorService.shutdown();
    }
}
