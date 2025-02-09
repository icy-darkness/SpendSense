package comp3350.spendsense.objects;

// Import Packages
import java.util.UUID;
import  java.time.LocalDateTime;

public class Goal {
    private final UUID id;
    private final UUID accountID;
    private String name;
    private double targetAmount;
    private double currentAmount;
    private LocalDateTime deadline;

    /************************************************************
     * Constructs a new Goal object
     *
     * @param accountID         Account the goal is associated with
     * @param name              Name of the goal
     * @param targetAmount      Amount wanted to be saved
     * @param currentAmount     Amount currently saved
     * @param deadline          Date to achieve goal by
     ************************************************************/
    public Goal(UUID accountID, String name, double targetAmount, double currentAmount, LocalDateTime deadline){
        this.id = UUID.randomUUID();
        this.accountID = accountID;
        this.name = name;
        this.targetAmount = targetAmount;
        this.currentAmount = currentAmount;
        this.deadline = deadline;
    }
    //Constructor: To create fixed UUID for stub Database
    public Goal(UUID id,UUID accountID, String name, double targetAmount, double currentAmount, LocalDateTime deadline){
        this.id = id;
        this.accountID = accountID;
        this.name = name;
        this.targetAmount = targetAmount;
        this.currentAmount = currentAmount;
        this.deadline = deadline;
    }
    public UUID getAccountID() { return accountID; }
    public UUID getGoalID() { return id;}
    public double getTargetAmount() { return targetAmount; }
    public double getCurrentAmount() { return currentAmount; }
    //we don't need to access deadline for the time being


    //setter for the goal services
    public void setTargetAmount(double newTargetAmount)
    {
        targetAmount = newTargetAmount;
    }
    public void setCurrentAmount(double newCurrentAmount)
    {
        currentAmount = newCurrentAmount;
    }

}
