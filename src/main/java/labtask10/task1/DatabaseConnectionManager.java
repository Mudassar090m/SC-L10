package labtask10.task1;

/**
 * Lab Task 1: Centralized Database Connection Manager (Lazy Singleton).
 *
 * The private constructor stops other classes from calling "new", and the
 * static getInstance() method creates the one and only object the first time
 * it is requested (lazy initialization). A static counter records how many
 * times the constructor has executed, so the demo can prove the answer is 1.
 *
 * Note: this basic lazy version is NOT thread-safe. Lab Task 3 shows why and
 * how to fix it.
 */
public class DatabaseConnectionManager {

    private static DatabaseConnectionManager instance;   // the single shared object
    private static int constructorCalls = 0;             // how many times the constructor ran

    private final String connectionId;

    /** Private constructor: nobody outside this class can create a connection. */
    private DatabaseConnectionManager() {
        constructorCalls++;
        this.connectionId = "DB-CONN-" + constructorCalls;
        System.out.println("[DatabaseConnectionManager] Opening a NEW database connection ("
                + connectionId + ") - constructor call #" + constructorCalls);
    }

    /** Lazy initialization: create the connection only on the first request. */
    public static DatabaseConnectionManager getInstance() {
        if (instance == null) {
            instance = new DatabaseConnectionManager();
        }
        return instance;
    }

    /** How many times the constructor has executed so far. */
    public static int getConstructorCalls() {
        return constructorCalls;
    }

    /** Simulates running an SQL statement on behalf of a university module. */
    public void executeQuery(String moduleName, String sql) {
        System.out.println("[" + connectionId + "] " + moduleName + " executed: " + sql);
    }
}
