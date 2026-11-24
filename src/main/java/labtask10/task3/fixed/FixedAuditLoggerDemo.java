package labtask10.task3.fixed;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Lab Task 3 demo (part 2): the same five-thread test against the fixed
 * Singleton. Expect ONE identity hash code shared by all threads.
 */
public class FixedAuditLoggerDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Lab Task 3 (Part 2): FIXED Singleton - volatile + Double-Checked Locking ===");
        System.out.println();

        final int threadCount = 5;
        final Set<Integer> distinctHashCodes = ConcurrentHashMap.newKeySet();
        Thread[] threads = new Thread[threadCount];

        for (int i = 0; i < threadCount; i++) {
            threads[i] = new Thread(() -> {
                AuditLogger logger = AuditLogger.getInstance();
                int hash = System.identityHashCode(logger);
                distinctHashCodes.add(hash);
                System.out.println(Thread.currentThread().getName()
                        + " received AuditLogger with identityHashCode = " + hash);
            }, "Thread-" + (i + 1));
        }

        for (Thread t : threads) {
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }

        System.out.println();
        System.out.println("Constructor executed          : " + AuditLogger.getCreatedCount() + " time(s)");
        System.out.println("Distinct identity hash codes  : " + distinctHashCodes.size());
        System.out.println(distinctHashCodes.size() == 1
                ? "RESULT: Singleton FIXED - all 5 threads share the exact same instance."
                : "RESULT: unexpected - more than one instance was created.");

        AuditLogger.getInstance().log("Shared AuditLogger is working.");
    }
}
