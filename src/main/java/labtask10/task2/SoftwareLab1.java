package labtask10.task2;

/**
 * Simulated client 1: the Software Engineering lab.
 */
public class SoftwareLab1 {

    private static final String LAB_NAME = "SoftwareLab1";

    private final PrintSpooler spooler;

    public SoftwareLab1() {
        this.spooler = PrintSpooler.getInstance();
    }

    public PrintSpooler getSpooler() {
        return spooler;
    }

    public void submit(String documentName) {
        spooler.addPrintJob(LAB_NAME, documentName);
    }
}
