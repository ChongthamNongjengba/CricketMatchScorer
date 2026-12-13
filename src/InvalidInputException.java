public class InvalidInputException extends Exception {
    public InvalidInputException() {
        super("Invalid input provided.");
    }

    public InvalidInputException(String message) {
        super(message);
    }

    public InvalidInputException(String fieldName, String value) {
        super("Invalid value for " + fieldName + ": " + value);
    }
}