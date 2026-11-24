package labtask10.task1;

/**
 * Lab Task 1 demo: three independent modules request the connection manager.
 * The output shows identical identity hash codes, one query per module, and a
 * == comparison proving that only one connection object was ever created.
 */
public class DatabaseConnectionDemo {

    public static void main(String[] args) {
        System.out.println("=== Lab Task 1: Database Connection Manager (Lazy Singleton) ===");
        System.out.println();

        // Each module calls DatabaseConnectionManager.getInstance() in its constructor.
        StudentPortal studentPortal = new StudentPortal();
        FeeBillingService feeBillingService = new FeeBillingService();
        AttendanceTracker attendanceTracker = new AttendanceTracker();

        DatabaseConnectionManager conn1 = studentPortal.getConnection();
        DatabaseConnectionManager conn2 = feeBillingService.getConnection();
        DatabaseConnectionManager conn3 = attendanceTracker.getConnection();

        System.out.println();
        System.out.println("--- Identity hash codes of the three references ---");
        System.out.println("StudentPortal      -> " + System.identityHashCode(conn1));
        System.out.println("FeeBillingService  -> " + System.identityHashCode(conn2));
        System.out.println("AttendanceTracker  -> " + System.identityHashCode(conn3));

        System.out.println();
        System.out.println("--- Sample query from each module ---");
        studentPortal.showStudentProfile();
        feeBillingService.showPendingFees();
        attendanceTracker.showAttendance();

        System.out.println();
        System.out.println("--- Proof that only ONE connection object exists ---");
        System.out.println("conn1 == conn2 : " + (conn1 == conn2));
        System.out.println("conn2 == conn3 : " + (conn2 == conn3));
        System.out.println("conn1 == conn3 : " + (conn1 == conn3));
        System.out.println("Constructor executed " + DatabaseConnectionManager.getConstructorCalls()
                + " time(s)");

        boolean singleInstance = (conn1 == conn2) && (conn2 == conn3)
                && DatabaseConnectionManager.getConstructorCalls() == 1;
        System.out.println("Singleton verified: " + singleInstance);
    }
}
