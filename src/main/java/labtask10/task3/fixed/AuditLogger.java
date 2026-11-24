package labtask10.task3.fixed;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Lab Task 3 (part 2): the FIXED Singleton using volatile + Double-Checked Locking.
 *
 * - volatile: makes sure a thread can never see a half-constructed object
 *   through the shared "instance" field.
 * - First check (no lock): fast path once the instance exists.
 * - synchronized block + second check: only one thread at a time can create the
 *   object, and threads that waited see the instance and do not create another.
 *
 * The same Thread.sleep(50) latency is kept so the re-run is a fair test.
 */
public class AuditLogger {

    private static volatile AuditLogger instance;
    private static final AtomicInteger createdCount = new AtomicInteger(0);

    private AuditLogger() {
        int number = createdCount.incrementAndGet();
        System.out.println("[AuditLogger-FIXED] Constructor executed by "
                + Thread.currentThread().getName() + " (instance #" + number + ")");
    }

    public static AuditLogger getInstance() {
        if (instance == null) {                           // 1st check (no lock)
            synchronized (AuditLogger.class) {
                if (instance == null) {                   // 2nd check (inside the lock)
                    try {
                        Thread.sleep(50);                 // same simulated latency
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    instance = new AuditLogger();
                }
            }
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
