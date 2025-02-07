package comp3350.spendsense.objects;

import java.util.UUID;

public class Transaction {
    private final UUID id;
    private final UUID accountID;
    private String category;
    private double amount;
    private TransactionType transactionType;
    private long date;
    private String description;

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
