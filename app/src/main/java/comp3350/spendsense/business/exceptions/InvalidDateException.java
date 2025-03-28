package comp3350.spendsense.business.exceptions;


/************************************************************
 * Custom exception class for handling invalid date errors.
 *
 * This exception is thrown when an operation encounters an
 * invalid date format or an invalid date value. It extends
 * RuntimeException, allowing it to be thrown without
 * explicit handling.
 *************************************************************/
 public class InvalidDateException extends RuntimeException {
    public InvalidDateException(final Exception cause) {
        super(cause);
    }
}
