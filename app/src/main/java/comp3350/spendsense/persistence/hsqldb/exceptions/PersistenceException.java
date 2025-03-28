package comp3350.spendsense.persistence.hsqldb.exceptions;

public class PersistenceException extends RuntimeException {
    public PersistenceException(final Exception cause) {
        super(cause);
    }
}
