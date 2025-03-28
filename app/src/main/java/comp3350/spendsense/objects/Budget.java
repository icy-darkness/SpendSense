package comp3350.spendsense.objects;

// Import Packages
import  java.time.LocalDateTime;

public class Budget {
    private int id; //BudgetID
    private final int accountID;
    private String category;
    private double amount; //Amount allocated to budget
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private double remainingAmount;

    /************************************************************
     * Constructs a new Budget object
     *
     * @param accountID     Account the budget is associated with
     * @param category      Category of the budget
     * @param amount        Amount available for the budget
     * @param startDate     Start date of the budget
     * @param endDate       End date of the budget
     ************************************************************/
    public Budget(int accountID, String category, double amount, LocalDateTime startDate, LocalDateTime endDate){
        this.accountID = accountID;
        this.category = category;
        this.amount = amount;
        this.startDate = startDate;
        this.endDate = endDate;
        this.remainingAmount = 0.0;
    }

    /*Setter method to set budget ID */
    public void setId(int id) { this.id = id; }

    /* Getter method to retrieve budget amount*/
    public double getAmount() {return amount;}

    /* Getter method to retrieve budgetID */
    public int getBudgetID() {return id;}

    /* Getter method to retrieve accountID*/
    public int getAccountID() {return accountID;}

    /* Getter method to retrieve budget category*/
    public String getCategory() {return category;}

    /* Getter method to retrieve when the budget was created */
    public LocalDateTime getStartDate() { return startDate;}

    /* Getter method to retrieve when budget was closed */
    public LocalDateTime getEndDate(){ return endDate; }
    /* Getter method to retrieve the remaining amount*/
    public double getRemainingAmount() { return remainingAmount; }
    /*Setter method to set the specified remaining amount*/
    public void setRemainingAmount(double amount) { remainingAmount = amount; }
}
