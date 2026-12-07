import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.LocalDateTime;

/** Appends program errors and stack traces to error.log in the run directory. */
public final class ErrorLogger {
    private static final String LOG_FILE = "error.log";

    private ErrorLogger() {
    }

    /** Creates the log file if needed. Safe to call more than once. */
    public static synchronized void initialize() {
        File file = new File(LOG_FILE);
        if (!file.exists()) {
            try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
                writer.println("College Placement Eligibility Tracker - error log");
                writer.println("Errors are appended below.");
            } catch (IOException exception) {
                System.err.println("Could not create error.log: " + exception.getMessage());
            }
        }
    }

    public static synchronized void logError(String context, Throwable error) {
        initialize();
        try (PrintWriter writer = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            writer.println();
            writer.println("[" + LocalDateTime.now() + "] " + context);
            if (error != null) {
                StringWriter stackTrace = new StringWriter();
                error.printStackTrace(new PrintWriter(stackTrace));
                writer.print(stackTrace.toString());
            }
        } catch (IOException exception) {
            System.err.println("Could not write to error.log: " + exception.getMessage());
        }
    }
}
