package labtask10.task1;

/**
 * Simulated university module 1: asks the Singleton for the shared connection.
 */
public class StudentPortal {

    private final DatabaseConnectionManager connection;

    public StudentPortal() {
        this.connection = DatabaseConnectionManager.getInstance();
    }

    public DatabaseConnectionManager getConnection() {
        return connection;
    }

    public void showStudentProfile() {
        connection.executeQuery("StudentPortal",
                "SELECT * FROM students WHERE roll_no = '24ABSWE0009'");
    }
}
