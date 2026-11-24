package labtask10.task3.naive;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Lab Task 3 demo (part 1): five threads call the naive getInstance() at the
 * same time. Expect MULTIPLE DISTINCT identity hash codes (the bug).
 */
public class NaiveAuditLoggerDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Lab Task 3 (Part 1): NAIVE Lazy Singleton - race condition ===");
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
        System.out.println(distinctHashCodes.size() > 1
                ? "RESULT: Singleton BROKEN - multiple instances were created."
                : "RESULT: only one instance this run (rare) - run the program again.");
    }
}
