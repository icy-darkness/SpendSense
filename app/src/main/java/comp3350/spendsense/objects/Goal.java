package comp3350.spendsense.objects;

// Import Packages
import java.util.UUID;
import java.time.LocalDateTime;

public class Goal {
    private final UUID accountID;
    private UUID id; //GoalID
    private String name;
    private double targetAmount;
    private double currentAmount;
    private LocalDateTime deadline; //When goal is set to be achieved by

    /************************************************************
     * Constructs a new Goal object
     *
     * @param accountID         Account the goal is associated with
     * @param name              Name of the goal
     * @param targetAmount      Amount wanted to be saved
     * @param currentAmount     Amount currently saved
     * @param deadline          Date to achieve goal by
     ************************************************************/
    public Goal(UUID accountID, String name, double targetAmount, double currentAmount, LocalDateTime deadline) {
        this.accountID = accountID;
        this.name = name;
        this.targetAmount = targetAmount;
        this.currentAmount = currentAmount;
        this.deadline = deadline;
    }

    /*Setter method to set goal ID */
    public void setId(UUID id) {
        if (this.id == null)
            this.id = id;
        else
            throw new IllegalStateException("ID has already been set.");
    }

    /* Getter method to retrieve accountID*/
    public UUID getAccountID() {
        return accountID;
    }

    /* Getter method to retrieve goalID*/
    public UUID getGoalID() {
        return id;
    }

    /* Getter method to retrieve target for goal*/
    public double getTargetAmount() {
        return targetAmount;
    }

    /* Setter method to change target amount of goal*/
    public void setTargetAmount(double amount) {
        this.targetAmount = amount;
    }

    /* Getter method to retrieve current amount contributed to goal*/
    public double getCurrentAmount() {
        return currentAmount;
    }

    /* Setter method to change current amount contributed to goal*/
    public void setCurrentAmount(double amount) {
        this.currentAmount = amount;
    }

    /* Getter method to get name */
    public String getName() {
        return this.name;
    }

    /*Getter method to get deadline */
    public LocalDateTime getDeadline() {
        return this.deadline;
    }
}

