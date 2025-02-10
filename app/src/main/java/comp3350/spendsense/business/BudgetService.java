package comp3350.spendsense.business;

import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.Budget;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.TransactionType;
import comp3350.spendsense.persistence.stubs.BudgetStubDatabase;
import comp3350.spendsense.persistence.stubs.TransactionStubDatabase;

import  java.time.LocalDateTime;

public class BudgetService implements IBudgetService{
    BudgetStubDatabase budgetDB;
    TransactionStubDatabase transactionDB;
    Account currentUser;
    public BudgetService(Account user, BudgetStubDatabase budgetStub, TransactionStubDatabase transactionStub)
    {
        budgetDB = budgetStub;
        transactionDB = transactionStub;
        currentUser = user;
    }

    //if we wanted to make a "verification" option to verify whether or not it's correct before it gets added
    //we just change this to return a Budget object and restate the info on the UserLogin.java class then use addBudget() method
    public void createBudget(UUID accountID, String category, double amount, LocalDateTime startDate, LocalDateTime endDate)
    {

        //creates a budget and adds it to the db
        Budget newBud = new Budget(accountID, category, amount, startDate, endDate);
        budgetDB.insertBudget(newBud);
    }

    public void addBudget(Budget budget)
    {
        //adds the budget object to the stub db
        budgetDB.insertBudget(budget);
    }

    public double getRemainingBudget(UUID budgetID)
    {
        //O(n) loop to find budget with the UUID
        //gets the amount based on the user's current amount spent for the specified time period
        //returns that value

        Budget search = budgetDB.getBudgetById(budgetID);
        double budgetAmnt;
        if(search != null) {
            budgetAmnt = search.getAmount();

            List<Transaction> userTransactions = transactionDB.getTransactionsByAccount(currentUser.getId());

            double totalSpent = 0.0;
            for(Transaction current: userTransactions)
            {
                //when separating budget by categories then just need to add category to the below if statement
                if(current.getTransactionType() == TransactionType.EXPENSE)
                {
                    //if(current.getDate().isAfter(search.getStartDate()))
                    totalSpent += current.getAmount();
                }
            }

            double remaining = budgetAmnt - totalSpent;
        }
        else {
            return -1;
        }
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
