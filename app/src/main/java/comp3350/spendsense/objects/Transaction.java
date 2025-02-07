package comp3350.spendsense.objects;

import java.util.UUID;

public class Transaction {
    private UUID id;
    private UUID accountID;
    private String category;
    private double amount;
    private String transactionType;
    private long date;
    private String description;

    public Transaction(UUID accountID, String category, double amount, String transactionType, long date, String description){
        this.id = UUID.randomUUID();
        this.accountID = accountID;
        this.category = category;
        this.amount = amount;
        this.transactionType = transactionType;
        this.date = date;
        this.description = description;
    }
}
