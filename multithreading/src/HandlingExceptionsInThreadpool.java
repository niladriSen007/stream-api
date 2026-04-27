import java.util.concurrent.*;

public class HandlingExceptionsInThreadpool {
    static void main() {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 0; i < 5; i++) {
            final int taskNumber = i;
            executor.submit(() -> {
                try {
                    if (taskNumber == 2) {
                        throw new RuntimeException("Exception in task " + taskNumber);
                    }
                    System.out.println("Task " + taskNumber + " is running in thread " + Thread.currentThread().getName());
                    Thread.sleep(1000); // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } catch (RuntimeException e) {
                    System.err.println(e.getMessage());
                }
            });
        }

        executor.shutdown();
    }
}
