package comp3350.spendsense.objects;

// Import Packages
import java.util.UUID;
import  java.time.LocalDateTime;

public class Budget {
    private final UUID id;
    private final UUID accountID;
    private String category;
    private double amount;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    /************************************************************
     * Constructs a new Budget object
     *
     * @param accountID     Account the budget is associated with
     * @param category      Category of the budget
     * @param amount        Amount available for the budget
     * @param startDate     Start date of the budget
     * @param endDate       End date of the budget
     ************************************************************/
    public Budget(UUID accountID, String category, double amount, LocalDateTime startDate, LocalDateTime endDate){
        this.id = UUID.randomUUID();
        this.accountID = accountID;
        this.category = category;
        this.amount = amount;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    //Constructor: To create fixed UUID for stub Database
    public Budget(UUID id,UUID accountID, String category, double amount, LocalDateTime startDate, LocalDateTime endDate){
        this.id = id;
        this.accountID = accountID;
        this.category = category;
        this.amount = amount;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public double getAmount() {return amount;}
    public UUID getBudgetID() {return id;}
    public UUID getAccountID() {return accountID;}
    //this will be used for associating each budget with into different categories like food or etc
    public String getCategory() {return category;}
    public LocalDateTime getStartDate() { return startDate;}
    public LocalDateTime getEndDate(){ return endDate; }

}
