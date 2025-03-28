package comp3350.spendsense.objects;

// Import Packages
import java.time.LocalDateTime;

public class Goal {
    private final int accountID;
    private int id; //GoalID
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
    public Goal(int accountID, String name, double targetAmount, double currentAmount, LocalDateTime deadline) {
        this.accountID = accountID;
        this.name = name;
        this.targetAmount = targetAmount;
        this.currentAmount = currentAmount;
        this.deadline = deadline;
    }

    /* Getter method to retrieve accountID*/
    public int getAccountID() {
        return accountID;
    }

    /* Getter method to retrieve goalID*/
    public int getGoalID() {
        return id;
    }

    /* Getter method to retrieve target for goal*/
    public double getTargetAmount() {
        return targetAmount;
    }

    /* Getter method to retrieve current amount contributed to goal*/
    public double getCurrentAmount() {
        return currentAmount;
    }

    /* Getter method to get name */
    public String getName() {
        return this.name;
    }

    /*Getter method to get deadline */
    public LocalDateTime getDeadline() {
        return this.deadline;
    }

    /*Setter method to set goal ID */
    public void setId(int id) {
        this.id = id;
    }
}

