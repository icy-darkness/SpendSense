package comp3350.spendsense.business;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.application.Services;
import comp3350.spendsense.objects.Budget;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.persistence.IBudgetDatabase;

public class BudgetService implements IBudgetService {
    private final IBudgetDatabase budgetDB;
    private static BudgetService inst = null;

    /**************************************************
     * Builds an instance of BudgetService
     *
     * @param database The database of the budgets
     **************************************************/
    private BudgetService(IBudgetDatabase database) {
        this.budgetDB = database;
    }

    /**************************************************
     * Returns the singleton instance of BudgetService
     **************************************************/
    public static BudgetService getInstance() {
        if (inst == null) {
            inst = new BudgetService(Services.getBudgetDatabase());
        }
        return inst;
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
        if (budget == null) return 0.0;

        // Get related transactions from TransactionService
        List<Transaction> transactions = TransactionService.getInstance()
                .getAccTransByType(budget.getAccountID(), budget.getCategory());

        // Calculate total spent in budget period
        double totalSpent = transactions.stream()
                .filter(t -> isWithinDateRange(t.getDate(), budget.getStartDate(), budget.getEndDate()))
                .mapToDouble(Transaction::getAmount)
                .sum();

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
            budget = new Budget(
                    UUID.randomUUID(),
                    userID,
                    category,
                    amount,
                    startDate,
                    endDate
            );

            // Set remaining amount equal to initial amount
            budget.setRemainingAmount(amount);
        }

        return budget;
    }

    /**************************************************
     * Converts passed in string to LocalDateTime
     *
     * @param deadline  string we want to convert
     * @return          LocalDateTime object if string is valid, else null
     **************************************************/
    @Override
    public LocalDateTime convertDate(String deadline) {
        LocalDateTime date = null;

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            date = LocalDateTime.parse(deadline + " 00:00:00", formatter);
        } catch (DateTimeParseException e) {
            e.printStackTrace();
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
}