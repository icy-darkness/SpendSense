package comp3350.spendsense.persistence.stubs;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import comp3350.spendsense.objects.Budget;
import comp3350.spendsense.persistence.IBudgetDatabase;

public class BudgetStubDatabase implements IBudgetDatabase {
    private List<Budget> budgets;
    private int counter = 18;

    public BudgetStubDatabase() {
        this.budgets = new ArrayList<>();

        addSampleAccount(1, 1, "Food", 500.00, LocalDateTime.of(2024, 1, 1, 0, 0), LocalDateTime.of(2024, 1, 31, 23, 59));
        addSampleAccount(2, 2, "Entertainment", 200.00, LocalDateTime.of(2024, 2, 1, 0, 0), LocalDateTime.of(2023, 2, 28, 23, 59));
        addSampleAccount(3, 3, "Rent", 1200.00, LocalDateTime.of(2024, 3, 1, 0, 0), LocalDateTime.of(2022, 3, 31, 23, 59));
        addSampleAccount(4, 4, "Savings", 800.00, LocalDateTime.of(2024, 4, 1, 0, 0), LocalDateTime.of(2021, 4, 30, 23, 59));
        addSampleAccount(5, 5, "Transportation", 150.00, LocalDateTime.of(2024, 5, 1, 0, 0), LocalDateTime.of(2020, 5, 31, 23, 59));
        addSampleAccount(6, 6, "Utilities", 300.00, LocalDateTime.of(2024, 6, 1, 0, 0), LocalDateTime.of(2022, 6, 30, 23, 59));
        addSampleAccount(7, 7, "Healthcare", 250.00, LocalDateTime.of(2024, 7, 1, 0, 0), LocalDateTime.of(2023, 7, 31, 23, 59));
        addSampleAccount(8, 8, "Clothing", 100.00, LocalDateTime.of(2024, 8, 1, 0, 0), LocalDateTime.of(2024, 8, 31, 23, 59));
        addSampleAccount(9, 9, "Travel", 1200.00, LocalDateTime.of(2024, 9, 1, 0, 0), LocalDateTime.of(2023, 9, 30, 23, 59));
        addSampleAccount(10, 10, "Education", 500.00, LocalDateTime.of(2024, 10, 1, 0, 0), LocalDateTime.of(2021, 10, 31, 23, 59));
        addSampleAccount(11, 11, "Gym Membership", 50.00, LocalDateTime.of(2024, 11, 1, 0, 0), LocalDateTime.of(2023, 11, 30, 23, 59));
        addSampleAccount(12, 12, "Gifts", 200.00, LocalDateTime.of(2024, 12, 1, 0, 0), LocalDateTime.of(2020, 12, 31, 23, 59));
        addSampleAccount(13, 1, "Subscriptions", 30.00, LocalDateTime.of(2025, 1, 1, 0, 0), LocalDateTime.of(2025, 1, 31, 23, 59));
        addSampleAccount(14, 1, "Emergency Fund", 1000.00, LocalDateTime.of(2025, 2, 1, 0, 0), LocalDateTime.of(2021, 2, 28, 23, 59));
        addSampleAccount(15, 2, "Home Maintenance", 400.00, LocalDateTime.of(2025, 3, 1, 0, 0), LocalDateTime.of(2024, 3, 31, 23, 59));
        addSampleAccount(16, 3, "Pet Care", 120.00, LocalDateTime.of(2025, 4, 1, 0, 0), LocalDateTime.of(2023, 4, 30, 23, 59));
        addSampleAccount(17, 4, "Charity", 150.00, LocalDateTime.of(2025, 5, 1, 0, 0), LocalDateTime.of(2021, 5, 31, 23, 59));
        addSampleAccount(18, 5, "Entertainment", 300.00, LocalDateTime.of(2025, 6, 1, 0, 0), LocalDateTime.of(2023, 6, 30, 23, 59));
    }

    private void addSampleAccount(int id, int acc_id, String category, double amt, LocalDateTime start, LocalDateTime end) {
        Budget bud = new Budget(acc_id, category, amt, start, end);
        bud.setId(id);
        budgets.add(bud);
    }

    /************************************************************
     * Get a list of budgets associated with the given account
     *
     * @param accountId The account to find associated budgets
     * @return          A list of the budgets for the account
     ************************************************************/
    @Override
    public List<Budget> getBudgetsByAccount(int accountId) {
        List<Budget> accBudgets = new ArrayList<>();

        // Iterate through all budgets to find ones for this account
        for (Budget budget : budgets){
            if (budget.getAccountID() == accountId) {
                accBudgets.add(budget);
            }
        }
        // Return the list of budgets
        return accBudgets;
    }

    /************************************************************
     * Get the budget specified by its id
     *
     * @param id    The id of the budget to be found.
     * @return      The budget if found, null otherwise
     ************************************************************/
    @Override
    public Budget getBudgetById(int id) {
        Budget budg = null;

        // Iterate through all budgets until the specified budget is found
        for (Budget budget : budgets) {
            if (budget.getBudgetID() == id) {
                budg = budget;
            }
        }

        // Return null if budget is not found
        return budg;
    }

    /************************************************************
     * Get a filtered list of budgets specified by category
     *
     * @param accountID     id of the account to be found
     * @param category      the category that the user wants to filter with
     * @return              The list of budgets of a specific category
     ************************************************************/
    @Override
    public List<Budget> getBudgetsByCategory(int accountID, String category) {
        ArrayList<Budget> result = new ArrayList<>();
        for (Budget budget : budgets) {
            if (budget.getCategory().equalsIgnoreCase(category)) {
                result.add(budget);
            }
        }

        return result;
    }

    /************************************************************
     * Inserts a new budget into list of budgets
     *
     * @param budget    The budget to be added
     * @return          True if the budget is successfully added, false if the budget is null or if it already exists
     ************************************************************/
    @Override
    public boolean insertBudget(Budget budget) {
        boolean inserted = true;

        // Check if the given budget is not null and that the budget doesn't already exist.
        if (budget == null || getBudgetById(budget.getBudgetID()) != null) {
            inserted = false;
        }

        // Add budget to list of budgets
        counter++;
        budget.setId(counter);
        budgets.add(budget);
        return inserted;
    }

    /************************************************************
     * Find the given budget and delete it
     *
     * @param id    The budget to be deleted
     * @return      True if the budget is deleted, false if the budget does not exist
     ************************************************************/
    @Override
    public boolean deleteBudget(int id) {
        boolean deleted = false;
        // Iterate through the list until the specified budget is found
        for (int i = 0; i < budgets.size(); i++)
            if (budgets.get(i).getBudgetID() == id) {
                budgets.remove(i);
                deleted = true;
            }

        return deleted;
    }

    /************************************************************
     * Inserts a new budget into list of budgets
     *
     * @param allBudgets    The budget list that has all the updated remaining amount
     * @return              True if all the list get updated
     ************************************************************/
    @Override
    public boolean setRemainingBudgetVar(List<Budget> allBudgets) {
        for(Budget allCurr: allBudgets)
        {
            for (Budget listCurr: budgets)
            {
                if(listCurr.getBudgetID() == allCurr.getBudgetID())
                {
                    listCurr.setRemainingAmount(allCurr.getRemainingAmount());
                }
            }
        }
        return true;
    }

    @Override
    public int getNewId() {
        return 0;
    }
}
