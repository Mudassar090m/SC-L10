package labtask10.task1;

/**
 * Simulated university module 3: asks the Singleton for the shared connection.
 */
public class AttendanceTracker {

    private final DatabaseConnectionManager connection;

    public AttendanceTracker() {
        this.connection = DatabaseConnectionManager.getInstance();
    }

    public DatabaseConnectionManager getConnection() {
        return connection;
    }

    public void showAttendance() {
        connection.executeQuery("AttendanceTracker",
                "SELECT COUNT(*) FROM attendance WHERE course = 'SE-206' AND present = 1");
    }
}
