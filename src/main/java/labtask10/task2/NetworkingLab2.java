package labtask10.task2;

/**
 * Simulated client 2: the Computer Networking lab.
 */
public class NetworkingLab2 {

    private static final String LAB_NAME = "NetworkingLab2";

    private final PrintSpooler spooler;

    public NetworkingLab2() {
        this.spooler = PrintSpooler.getInstance();
    }

    public PrintSpooler getSpooler() {
        return spooler;
    }

    public void submit(String documentName) {
        spooler.addPrintJob(LAB_NAME, documentName);
    }
}
