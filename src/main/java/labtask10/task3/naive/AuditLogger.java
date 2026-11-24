package labtask10.task3.naive;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Lab Task 3 (part 1): a NAIVE lazy Singleton with NO synchronization.
 *
 * Thread.sleep(50) just before "new AuditLogger()" simulates a slow
 * initialization. While one thread is sleeping, other threads also see
 * instance == null, so each of them creates its own AuditLogger. That is the
 * race condition: the "Singleton" is broken.
 */
public class AuditLogger {

    private static AuditLogger instance;
    private static final AtomicInteger createdCount = new AtomicInteger(0);

    private AuditLogger() {
        int number = createdCount.incrementAndGet();
        System.out.println("[AuditLogger-NAIVE] Constructor executed by "
                + Thread.currentThread().getName() + " (instance #" + number + ")");
    }

    public static AuditLogger getInstance() {
        if (instance == null) {                       // check without any lock
            try {
                Thread.sleep(50);                     // simulated initialization latency
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            instance = new AuditLogger();             // several threads can reach this line
        }
        return instance;
    }

    public static int getCreatedCount() {
        return createdCount.get();
    }

    public void log(String message) {
        System.out.println("[AUDIT] " + message);
    }
}
