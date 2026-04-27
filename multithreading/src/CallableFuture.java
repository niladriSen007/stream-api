import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableFuture {
    static void main() {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        Callable<Integer> task = (() -> {
            Thread.sleep(2000);
            if (true) { // Simulate an error condition
                throw new IllegalArgumentException("An error occurred during execution!");
            }
            return 42;
        });

        Future<Integer> res = executor.submit(task);

        try {
            Integer i = res.get();
            System.out.println("Result is: " + i);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            ex.printStackTrace();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            executor.shutdown();
        }


    }
}
