package comp3350.spendsense.business;

import java.util.UUID;
import comp3350.spendsense.objects.Budget;
import  java.time.LocalDateTime;

public class BudgetService implements IBudgetService{
    public void createBudget(UUID accountID, String category, double amount, LocalDateTime startDate, LocalDateTime endDate)
    {
        //creates a budget
        Budget newBud = new Budget(accountID, category, amount, startDate, endDate);
    }

    public void addBudget(Budget budget)
    {
        //adds the budget object to the stub db
    }

    public double getRemainingBudget(UUID budgetID)
    {
        //O(n) loop to find budget with the UUID
        //gets the amount based on the user's current amount spent for the specified time period
        //returns that value
        double val = 0.0;
        return val;
    }

    public double getDailyAmount(UUID budgetID)
    {
        //same O(n) loop as above
        // gets the value of the total budget
        // divides that over the period of x days based on the duration of the budget

        double val = 0.0;
        return val;
    }

    public boolean isBudgetExceeded(UUID budgetID) {
        //if the budget has exceeded for the time period
        boolean test = false;
        return test;
    }
}
