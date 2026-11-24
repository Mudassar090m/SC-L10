# Lab Task 10 - Creational Design Patterns: The Singleton Pattern

**Course:** Software Construction & Development (SE-206)
**Institute:** University of Engineering and Technology, Abbottabad Campus
**Class:** 5th Semester Software Engineering - Fall 2026
**Instructor:** Engr. Rizwan Shah
**Student:** M. Mubashir Hassan (24ABSWE0009)

## Objective

Apply creational software construction principles by designing centralized,
memory-safe, and thread-safe Singleton components that prevent duplicate resource
allocation and maintain consistent shared state across modules.

## Task Descriptions

### Lab Task 1 - Centralized Database Connection Manager (Lazy Singleton)
`DatabaseConnectionManager` has a private constructor, a static counter of constructor
executions, a lazy `getInstance()`, and `executeQuery(String moduleName, String sql)`.
Three simulated modules (`StudentPortal`, `FeeBillingService`, `AttendanceTracker`) each
call `getInstance()`. The demo prints `System.identityHashCode()` for all three references,
runs one query per module, and proves with `==` that only one object was created.

### Lab Task 2 - Campus Print Spooler Queue (Shared State Consistency)
`PrintSpooler` is a Singleton wrapping a `Queue<String>` (`LinkedList`) with
`addPrintJob(labName, documentName)`, `processNextJob()` and `getPendingJobCount()`.
`SoftwareLab1` submits two jobs and `NetworkingLab2` submits one; all three are then
processed in FIFO order from the same shared queue.

### Lab Task 3 - Exposing & Fixing Race Conditions in Naive Singletons (Thread Safety)
* `task3/naive/AuditLogger` - lazy Singleton with no synchronization and
  `Thread.sleep(50)` before `new AuditLogger()`. Five threads produce several
  distinct hash codes (the race condition).
* `task3/fixed/AuditLogger` - fixed with `volatile` and Double-Checked Locking
  (`synchronized`). The same five threads all receive the same hash code.

## Project Structure

```
LabTask10/
├── pom.xml
└── src/main/java/labtask10/
    ├── task1/  DatabaseConnectionManager, StudentPortal, FeeBillingService,
    │           AttendanceTracker, DatabaseConnectionDemo (main)
    ├── task2/  PrintSpooler, SoftwareLab1, NetworkingLab2, PrintSpoolerDemo (main)
    └── task3/
        ├── naive/  AuditLogger, NaiveAuditLoggerDemo (main)
        └── fixed/  AuditLogger, FixedAuditLoggerDemo (main)
```

## How to Run

Requires JDK 17 or newer.

### In NetBeans
1. **File > Open Project** and select the `LabTask10` folder (it is a Maven project).
2. Expand **Source Packages**, right-click a demo class below, and choose **Run File**
   (or press **Shift+F6**).

| Task | Class to run |
|------|--------------|
| Lab Task 1 | `labtask10.task1.DatabaseConnectionDemo` |
| Lab Task 2 | `labtask10.task2.PrintSpoolerDemo` |
| Lab Task 3 (naive, shows the race condition) | `labtask10.task3.naive.NaiveAuditLoggerDemo` |
| Lab Task 3 (fixed, volatile + DCL) | `labtask10.task3.fixed.FixedAuditLoggerDemo` |

### From the command line (Maven)
```
mvn compile
mvn exec:java -Dexec.mainClass=labtask10.task1.DatabaseConnectionDemo
mvn exec:java -Dexec.mainClass=labtask10.task2.PrintSpoolerDemo
mvn exec:java -Dexec.mainClass=labtask10.task3.naive.NaiveAuditLoggerDemo
mvn exec:java -Dexec.mainClass=labtask10.task3.fixed.FixedAuditLoggerDemo
```

### Without Maven
```
javac -d out $(find src -name "*.java")
java -cp out labtask10.task1.DatabaseConnectionDemo
```

> Identity hash codes change on every run; only equality between them matters.
> If the naive demo ever shows a single hash code, run it again (the race is
> timing-dependent, but the 50 ms delay makes multiple instances very likely).
