package comp3350.spendsense.persistence.hsqldb.exceptions;

/************************************************************
 * Custom exception class for handling persistence errors.
 *
 * This exception is thrown when an operation encounters an
 * invalid date format or an invalid date value. It extends
 * RuntimeException, allowing it to be thrown without
 * explicit handling.
 *************************************************************/

public class PersistenceException extends RuntimeException {
    public PersistenceException(final Exception cause) {
        super(cause);
    }
}
