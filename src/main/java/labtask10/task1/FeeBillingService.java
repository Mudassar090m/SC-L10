package labtask10.task1;

/**
 * Simulated university module 2: asks the Singleton for the shared connection.
 */
public class FeeBillingService {

    private final DatabaseConnectionManager connection;

    public FeeBillingService() {
        this.connection = DatabaseConnectionManager.getInstance();
    }

    public DatabaseConnectionManager getConnection() {
        return connection;
    }

    public void showPendingFees() {
        connection.executeQuery("FeeBillingService",
                "SELECT SUM(amount_due) FROM fee_vouchers WHERE status = 'UNPAID'");
    }
}
