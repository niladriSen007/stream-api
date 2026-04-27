import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadExecutorDemo {
    static void main() {
        for (int i = 0; i <= 10; i++) {
            ExecutorService executor = Executors.newSingleThreadExecutor();
            int finalI = i;
            executor.submit(() -> {
                try {
                    System.out.println("Task " + finalI + " is running in thread " + Thread.currentThread().getName());
                    Thread.sleep(1000); // Simulate work
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            });
            executor.shutdown();
        }
    }
}
