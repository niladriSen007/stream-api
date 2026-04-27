import java.util.concurrent.CompletableFuture;

public class CompletableFutureDemo {
    static void main() {
        CompletableFuture<String> task = CompletableFuture.supplyAsync(() -> {
//            try {
//                Thread.sleep(2000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
            return "Hello World!";
        });

        task.thenApply(String::toUpperCase)
                .thenAccept(result -> System.out.println("Final Result: " + result));
    }
}
