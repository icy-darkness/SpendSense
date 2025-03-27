package comp3350.spendsense.business;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.application.Services;
import comp3350.spendsense.objects.Budget;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.enums.TransactionType;
import comp3350.spendsense.persistence.IBudgetDatabase;

public class BudgetService implements IBudgetService {
    private final IBudgetDatabase budgetDB;
    private static BudgetService instBD = null;
    private static TransactionService instTD = null;

    /**************************************************
     * Builds an instance of BudgetService
     *
     * @param database The database of the budgets
     **************************************************/
    private BudgetService(IBudgetDatabase database) {
        this.budgetDB = database;
    }

    /**************************************************
     * Returns the singleton instance of BudgetService and TransactionService.
     **************************************************/
    public static BudgetService getInstance() {
        if (instBD == null) {
            instBD = new BudgetService(Services.getBudgetDatabase());
        }
        else if(instTD == null)
        {
            instTD = new TransactionService(Services.getTransactionDatabase());
        }
        return instBD;
    }
    /**************************************************
     * Returns the underlying database instance
     **************************************************/

    public IBudgetDatabase getDB() {
        return budgetDB;
    }

    /**************************************************
     * Adds a budget to the database
     *
     * @param budget Budget to be added to the database
     **************************************************/
    @Override
    public boolean addBudget(Budget budget) {
        return budgetDB.insertBudget(budget);
    }
    /**************************************************
     * Deletes a budget from the database
     *
     * @param budgetID Budget to be deleted in the database
     **************************************************/
    @Override
    public boolean deleteBudget(UUID budgetID) { return budgetDB.deleteBudget(budgetID); }

    /**************************************************
     * Calculates remaining budget amount
     *
     * @param budgetID The ID of the budget to check
     * @return Remaining amount as double
     **************************************************/
    @Override
    public double getRemainingBudget(UUID budgetID) {
        Budget budget = budgetDB.getBudgetById(budgetID);
        double totalSpent = 0.0;
        if (budget == null) return totalSpent;

        // Get related transactions from TransactionService
        List<Transaction> transactions = instTD.getAccTransByType(budget.getAccountID(), TransactionType.EXPENSE.toString());


        for (Transaction transaction : transactions) {
            // Check if the transaction is within the budget's date range
            if (isWithinDateRange(transaction.getDate(), budget.getStartDate(), budget.getEndDate())) {
                // Add the transaction's amount to the total spent
                if(transaction.getCategory().equalsIgnoreCase(budget.getCategory())){
                    totalSpent += transaction.getAmount();
                }

            }
        }

        return budget.getAmount() - totalSpent;
    }

//    /**************************************************
//     * Calculates daily spending allowance
//     *
//     * @param budgetID The ID of the budget to check
//     * @return Daily amount as double
//     **************************************************/
//    @Override
//    public double getDailyAmount(UUID budgetID) {
//        Budget budget = budgetDB.getBudgetById(budgetID);
//        if (budget == null) return 0.0;
//
//        long days = ChronoUnit.DAYS.between(
//                budget.getStartDate().toLocalDate(),
//                budget.getEndDate().toLocalDate()
//        ) + 1; // Inclusive
//
//        return days > 0 ? budget.getAmount() / days : 0.0;
//    }

    /**************************************************
     * Checks if budget has been exceeded
     *
     * @param budgetID The ID of the budget to check
     * @return True if budget is exceeded, false otherwise
     **************************************************/
    @Override
    public boolean isBudgetExceeded(UUID budgetID) {
        return getRemainingBudget(budgetID) < 0;
    }

    /**************************************************
     * Retrieves all budgets of a specific account.
     *
     * @param userId UUID of the account
     * @return A list of Budget objects belonging to the specified account
     **************************************************/
    @Override
    public List<Budget> getAccountBudgets(UUID userId)
    {
        List<Budget> userBudget = budgetDB.getBudgetsByAccount(userId);
        return userBudget;
    }
    /**************************************************
     * Returns a budget object if all input passed in is valid
     *
     * @param userID        userID of current logged in account
     * @param category      category of the budget
     * @param amountStr     total amount for the budget
     * @param startDateStr  start date of budget
     * @param endDateStr    deadline of the budget
     * @return              Budget object if all inputs are valid, else null
     **************************************************/
    @Override
    public Budget getBudget(UUID userID, String category, String amountStr, String startDateStr, String endDateStr) {
        Budget budget = null;
        boolean isValid = true;

        // Convert date strings to LocalDateTime
        LocalDateTime startDate = convertDate(startDateStr);
        LocalDateTime endDate = convertDate(endDateStr);

        // Validate required fields
        if (startDate == null || endDate == null || category.isEmpty()) {
            isValid = false;
        }

        // Convert and validate amount
        double amount = convertDouble(amountStr);
        if (amount <= 0) {
            isValid = false;
        }

        // Validate date range
        if (startDate != null && endDate != null && startDate.isAfter(endDate)) {
            isValid = false;
        }

        if (isValid) {
            budget = new Budget(userID,category,amount, startDate, endDate);
            budget.setId(UUID.randomUUID());
            // Set remaining amount equal to initial amount
            budget.setRemainingAmount(amount);
        }
        return budget;
    }

    /**************************************************
     * Converts passed in string to LocalDateTime
     *
     * @param deadline  string we want to convert, this will be in LocalDate format
     * @return          LocalDateTime object if string is valid, else null
     **************************************************/
    @Override
    public LocalDateTime convertDate(String deadline) {
        LocalDateTime date = null;

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            date = LocalDateTime.parse(deadline + " 00:00:00", formatter);
        } catch (DateTimeParseException e) {
            //then this happens
        }

        //Ensure deadline is a future date
        if(date != null && date.isBefore(LocalDateTime.now())){
            date = null;
        }

        return date;
    }

    /**************************************************
     * Converts the given string into a double
     *
     * @param num      string to convert
     * @return         positive double if valid, else -1
     **************************************************/
    @Override
    public double convertDouble(String num) {
        double converted = -1;
        if(!num.isEmpty()){
            converted = Double.parseDouble(num);
        }
        return converted;
    }
    /**************************************************
     * Checks if the date given is within the given range
     *
     * @param date      the given date
     * @param start     the start date of the budget given
     * @param end       the end date of the budget given
     * @return          true if so, false if not
     **************************************************/
    private boolean isWithinDateRange(LocalDateTime date, LocalDateTime start, LocalDateTime end) {
        return !date.isBefore(start) && !date.isAfter(end);
    }
    /**************************************************
     * Updates all the remaining amount values
     *
     * @param allBudgets     list of all the budgets of a certain user that has a newly updated remainder amount
     * @return              true if so, false if not
     **************************************************/
    @Override
    public boolean updateRemaining(List<Budget> allBudgets)
    {
        for(Budget curr: allBudgets)
        {
            UUID budgetID  = curr.getBudgetID();
            curr.setRemainingAmount(this.getRemainingBudget(budgetID));
        }
        return budgetDB.setRemainingBudgetVar(allBudgets);
    }

}
