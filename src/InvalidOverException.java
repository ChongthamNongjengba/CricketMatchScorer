public class InvalidOverException extends Exception {
    public InvalidOverException() {
        super("Invalid over count or over state.");
    }

    public InvalidOverException(String message) {
        super(message);
    }

    public InvalidOverException(int overs) {
        super("Invalid number of overs: " + overs + ". Overs must be greater than zero.");
    }
}