import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class CustomThreadpoolExecutor {
    public static void main(String[] args) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(
                2, // core pool size
                4, // maximum pool size
                60, // keep-alive time
                TimeUnit.SECONDS, // time unit for keep-alive
                new LinkedBlockingQueue<>(10) // work queue
        );

        for (int i = 0; i < 10; i++) {
            final int taskNumber = i;
            threadPoolExecutor.submit(() -> {
                System.out.println("Task " + taskNumber + " is running in thread " + Thread.currentThread().getName());
                try {
                    Thread.sleep(2000); // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
    }
}
