package comp3350.spendsense.objects;

import java.util.UUID;

public class Budget {
    private final UUID id;
    private final UUID accountID;
    private String category;
    private double amount;
    private long startDate;
    private long endDate;

    public Budget(UUID accountID, String category, double amount, long startDate, long endDate){
        this.id = UUID.randomUUID();
        this.accountID = accountID;
        this.category = category;
        this.amount = amount;
        this.startDate = startDate;
        this.endDate = endDate;
    }
}
