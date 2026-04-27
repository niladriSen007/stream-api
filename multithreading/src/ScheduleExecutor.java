import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduleExecutor {
    static void main() {
        ScheduledExecutorService schedulerExecutor = Executors.newScheduledThreadPool(2);

        // Scheduling a Task
//        schedulerExecutor.schedule(() -> {
//            for (int i = 0; i < 5; i++) {
//                System.out.println("Hii");
//            }
//        }, 2, TimeUnit.SECONDS);

        // Periodic Task Execution
        schedulerExecutor.scheduleAtFixedRate(() -> {
            System.out.println("Hello ");
        }, 0, 2, TimeUnit.SECONDS);


//        schedulerExecutor.shutdown();

        try {
            if (!schedulerExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                schedulerExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            schedulerExecutor.shutdown();
        }

    }
}
