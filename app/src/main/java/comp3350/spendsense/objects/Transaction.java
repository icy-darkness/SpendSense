package comp3350.spendsense.objects;

// Import Packages
import java.util.UUID;
import  java.time.LocalDateTime;
import comp3350.spendsense.objects.TransactionType;
public class Transaction {
    private final UUID id;
    private final UUID accountID;
    private String category;
    private double amount;
    private TransactionType transactionType;
    private LocalDateTime date;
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
    public Transaction(UUID accountID, String category, double amount, TransactionType transactionType, LocalDateTime date, String description){
        this.id = UUID.randomUUID();
        this.accountID = accountID;
        this.category = category;
        this.amount = amount;
        this.transactionType = transactionType;
        this.date = date;
        this.description = description;
    }
    //Constructor: To create fixed UUID for stub Database
    public Transaction(UUID id, UUID accountID, String category, double amount, TransactionType transactionType, LocalDateTime date, String description){
        this.id = id;
        this.accountID = accountID;
        this.category = category;
        this.amount = amount;
        this.transactionType = transactionType;
        this.date = date;
        this.description = description;
    }

    public UUID getTransactionId() { return id; }
    public UUID getAccountID() { return accountID; }
    public double getAmount() { return amount; }
    public TransactionType getTransactionType() { return transactionType; }
    public String getCategory() { return this.category; }
    public LocalDateTime getDate() { return this.date; }

    public String getDescription() { return this.description; }
}
