package labtask10.task2;

import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;

/**
 * Lab Task 2: Campus Print Spooler Queue (Singleton with shared state).
 *
 * Every computer lab gets the SAME PrintSpooler object, so every lab adds its
 * jobs to the SAME queue. The queue is a FIFO (first in, first out) list of
 * pending print jobs. The methods are synchronized so two labs submitting at
 * the same moment cannot corrupt the queue.
 */
public class PrintSpooler {

    private static PrintSpooler instance;

    private final Queue<String> pendingJobs = new LinkedList<>();

    private PrintSpooler() {
        System.out.println("[PrintSpooler] Spooler created (one shared queue for all labs)");
    }

    /** Thread-safe lazy initialization (synchronized accessor). */
    public static synchronized PrintSpooler getInstance() {
        if (instance == null) {
            instance = new PrintSpooler();
        }
        return instance;
    }

    /** Adds a job at the back of the queue. */
    public synchronized void addPrintJob(String labName, String documentName) {
        Objects.requireNonNull(labName, "labName must not be null");
        Objects.requireNonNull(documentName, "documentName must not be null");
        String job = labName + " -> " + documentName;
        pendingJobs.add(job);
        System.out.println("[PrintSpooler] Job added   : " + job
                + "   (pending = " + pendingJobs.size() + ")");
    }

    /**
     * Removes and "prints" the job at the front of the queue (FIFO).
     *
     * @return the job that was processed, or null if the queue was empty
     */
    public synchronized String processNextJob() {
        String job = pendingJobs.poll();
        if (job == null) {
            System.out.println("[PrintSpooler] No pending jobs to process.");
            return null;
        }
        System.out.println("[PrintSpooler] Job printed : " + job
                + "   (pending = " + pendingJobs.size() + ")");
        return job;
    }

    /** Number of jobs still waiting in the queue. */
    public synchronized int getPendingJobCount() {
        return pendingJobs.size();
    }
}
