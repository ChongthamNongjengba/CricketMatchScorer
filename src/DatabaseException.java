public class DatabaseException extends Exception {
    public DatabaseException() {
        super("A database error occurred.");
    }

    public DatabaseException(String message) {
        super(message);
    }

    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
    }
}