package comp3350.spendsense.objects;

// Import Packages
import java.util.UUID;

public class Goal {
    private final UUID id;
    private final UUID accountID;
    private String name;
    private double targetAmount;
    private double currentAmount;
    private long deadline;

    /************************************************************
     * Constructs a new Goal object
     *
     * @param accountID         Account the goal is associated with
     * @param name              Name of the goal
     * @param targetAmount      Amount wanted to be saved
     * @param currentAmount     Amount currently saved
     * @param deadline          Date to achieve goal by
     ************************************************************/
    public Goal(UUID accountID, String name, double targetAmount, double currentAmount, long deadline){
        this.id = UUID.randomUUID();
        this.accountID = accountID;
        this.name = name;
        this.targetAmount = targetAmount;
        this.currentAmount = currentAmount;
        this.deadline = deadline;
    }
}
