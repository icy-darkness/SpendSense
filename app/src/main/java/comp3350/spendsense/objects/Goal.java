package comp3350.spendsense.objects;

import java.util.UUID;

public class Goal {
    private final UUID id;
    private final UUID accountID;
    private String name;
    private double targetAmount;
    private double currentAmount;
    private long deadline;

    public Goal(UUID accountID, String name, double targetAmount, double currentAmount, long deadline){
        this.id = UUID.randomUUID();
        this.accountID = accountID;
        this.name = name;
        this.targetAmount = targetAmount;
        this.currentAmount = currentAmount;
        this.deadline = deadline;
    }
}
