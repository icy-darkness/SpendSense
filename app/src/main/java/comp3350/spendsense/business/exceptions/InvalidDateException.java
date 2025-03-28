package comp3350.spendsense.business.exceptions;

public class InvalidDateException extends RuntimeException {
    public InvalidDateException(final Exception cause) {
        super(cause);
    }
}
