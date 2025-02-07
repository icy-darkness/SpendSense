package comp3350.spendsense.objects;

// Import Packages
import java.util.UUID;

public class Transaction {
    private final UUID id;
    private final UUID accountID;
    private String category;
    private double amount;
    private TransactionType transactionType;
    private long date;
    private String description;

    /************************************************************
     * Constructs a new Transaction object
     *
     * @param accountID         Account the transaction is associated with
     * @param category          Category of the transaction
     * @param amount            Amount of the transaction
     * @param transactionType   The type of transaction (Income or Expense)
     * @param date              The timestamp of the transaction
     * @param description       Description or note for the transaction
     ************************************************************/
    public Transaction(UUID accountID, String category, double amount, TransactionType transactionType, long date, String description){
        this.id = UUID.randomUUID();
        this.accountID = accountID;
        this.category = category;
        this.amount = amount;
        this.transactionType = transactionType;
        this.date = date;
        this.description = description;
    }
}
