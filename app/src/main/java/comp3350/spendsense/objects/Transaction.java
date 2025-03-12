package comp3350.spendsense.objects;

// Import Packages

import java.util.UUID;
import java.time.LocalDateTime;

import comp3350.spendsense.objects.enums.TransactionType;

public class Transaction {
    private UUID id;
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
    public Transaction(UUID accountID, String category, double amount, TransactionType transactionType, LocalDateTime date, String description) {
        this.accountID = accountID;
        this.category = category;
        this.amount = amount;
        this.transactionType = transactionType;
        this.date = date;
        this.description = description;
    }

    /*Setter method to set transaction ID */
    public void setId(UUID id) {
        if (this.id == null)
            this.id = id;
        else
            throw new IllegalStateException("ID has already been set.");
    }

    /* Getter method to retrieve transactionID*/
    public UUID getTransactionId() {
        return id;
    }

    /* Getter method to retrieve accountID*/
    public UUID getAccountID() {
        return accountID;
    }

    /* Getter method to retrieve amount for transaction */
    public double getAmount() {
        return amount;
    }

    /* Getter method to retrieve type of transaction i.e INCOME or EXPENSE*/
    public TransactionType getTransactionType() {
        return transactionType;
    }

    /* Getter method to retrieve category of transaction*/
    public String getCategory() {
        return this.category;
    }

    /* Getter method to retrieve date when transaction was added*/
    public LocalDateTime getDate() {
        return this.date;
    }

    /* Getter method to retrieve description for transaction*/
    public String getDescription() {
        return this.description;
    }
}
