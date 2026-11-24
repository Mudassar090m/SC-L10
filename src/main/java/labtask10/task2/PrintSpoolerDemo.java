package labtask10.task2;

/**
 * Lab Task 2 demo: two labs share one spooler. Two jobs come from SoftwareLab1,
 * one from NetworkingLab2, and all three are processed in FIFO order.
 */
public class PrintSpoolerDemo {

    public static void main(String[] args) {
        System.out.println("=== Lab Task 2: Campus Print Spooler (Shared Queue) ===");
        System.out.println();

        SoftwareLab1 softwareLab1 = new SoftwareLab1();
        NetworkingLab2 networkingLab2 = new NetworkingLab2();

        PrintSpooler spooler1 = softwareLab1.getSpooler();
        PrintSpooler spooler2 = networkingLab2.getSpooler();

        System.out.println();
        System.out.println("--- Do both labs hold the same spooler? ---");
        System.out.println("SoftwareLab1   spooler hash code -> " + System.identityHashCode(spooler1));
        System.out.println("NetworkingLab2 spooler hash code -> " + System.identityHashCode(spooler2));
        System.out.println("spooler1 == spooler2 : " + (spooler1 == spooler2));

        System.out.println();
        System.out.println("--- Submitting print jobs ---");
        softwareLab1.submit("SE206_Lab10_Report.pdf");
        softwareLab1.submit("Singleton_Notes.pdf");
        networkingLab2.submit("Subnetting_Worksheet.pdf");

        System.out.println();
        System.out.println("--- Pending jobs seen from each lab ---");
        System.out.println("Pending (via SoftwareLab1)   : " + spooler1.getPendingJobCount());
        System.out.println("Pending (via NetworkingLab2) : " + spooler2.getPendingJobCount());

        System.out.println();
        System.out.println("--- Processing all jobs in FIFO order ---");
        while (spooler1.getPendingJobCount() > 0) {
            spooler1.processNextJob();
        }

        System.out.println();
        System.out.println("Pending jobs after processing: " + spooler2.getPendingJobCount());
    }
}
