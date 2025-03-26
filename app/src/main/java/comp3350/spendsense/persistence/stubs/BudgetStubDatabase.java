package comp3350.spendsense.persistence.stubs;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.Budget;
import comp3350.spendsense.persistence.IBudgetDatabase;

public class BudgetStubDatabase implements IBudgetDatabase {
    private List<Budget> budgets;

    public BudgetStubDatabase() {
        this.budgets = new ArrayList<>();

        addSampleAccount(UUID.randomUUID(), UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"), "Food", 500.00, LocalDateTime.of(2024, 1, 1, 0, 0), LocalDateTime.of(2024, 1, 31, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("9d9714bf-96b5-4371-986d-125f33769670"), "Entertainment", 200.00, LocalDateTime.of(2024, 2, 1, 0, 0), LocalDateTime.of(2023, 2, 28, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("00da8a4a-3bab-4591-a5f0-8f644a6b8f7f"), "Rent", 1200.00, LocalDateTime.of(2024, 3, 1, 0, 0), LocalDateTime.of(2022, 3, 31, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("aace1dbe-6dd1-4b6d-a7d8-28918a4006f2"), "Savings", 800.00, LocalDateTime.of(2024, 4, 1, 0, 0), LocalDateTime.of(2021, 4, 30, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("1c96a14f-3991-4a31-8717-309f888efee9"), "Transportation", 150.00, LocalDateTime.of(2024, 5, 1, 0, 0), LocalDateTime.of(2020, 5, 31, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("6d2edab4-2b46-425e-a002-7026b29ee011"), "Utilities", 300.00, LocalDateTime.of(2024, 6, 1, 0, 0), LocalDateTime.of(2022, 6, 30, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("e31b8a40-b909-4a87-9ea2-d17069046d6e"), "Healthcare", 250.00, LocalDateTime.of(2024, 7, 1, 0, 0), LocalDateTime.of(2023, 7, 31, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("37923b5a-f634-4149-887f-fc02ed7bea28"), "Clothing", 100.00, LocalDateTime.of(2024, 8, 1, 0, 0), LocalDateTime.of(2024, 8, 31, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("8e016149-39f0-43f9-a2de-4346271ad4af"), "Travel", 1200.00, LocalDateTime.of(2024, 9, 1, 0, 0), LocalDateTime.of(2023, 9, 30, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("a515d2ad-10fd-4dce-8e4f-a4444b402f04"), "Education", 500.00, LocalDateTime.of(2024, 10, 1, 0, 0), LocalDateTime.of(2021, 10, 31, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("551f59e0-bfae-450a-b8a3-998086eee033"), "Gym Membership", 50.00, LocalDateTime.of(2024, 11, 1, 0, 0), LocalDateTime.of(2023, 11, 30, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("6141d5cc-0642-4e85-b09c-ef6c3475353e"), "Gifts", 200.00, LocalDateTime.of(2024, 12, 1, 0, 0), LocalDateTime.of(2020, 12, 31, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("9cee089f-e7f2-4a46-9a1a-590510d88e94"), "Subscriptions", 30.00, LocalDateTime.of(2025, 1, 1, 0, 0), LocalDateTime.of(2025, 1, 31, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"), "Emergency Fund", 1000.00, LocalDateTime.of(2025, 2, 1, 0, 0), LocalDateTime.of(2021, 2, 28, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("9d9714bf-96b5-4371-986d-125f33769670"), "Home Maintenance", 400.00, LocalDateTime.of(2025, 3, 1, 0, 0), LocalDateTime.of(2024, 3, 31, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("00da8a4a-3bab-4591-a5f0-8f644a6b8f7f"), "Pet Care", 120.00, LocalDateTime.of(2025, 4, 1, 0, 0), LocalDateTime.of(2023, 4, 30, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("aace1dbe-6dd1-4b6d-a7d8-28918a4006f2"), "Charity", 150.00, LocalDateTime.of(2025, 5, 1, 0, 0), LocalDateTime.of(2021, 5, 31, 23, 59));
        addSampleAccount(UUID.randomUUID(), UUID.fromString("1c96a14f-3991-4a31-8717-309f888efee9"), "Entertainment", 300.00, LocalDateTime.of(2025, 6, 1, 0, 0), LocalDateTime.of(2023, 6, 30, 23, 59));
    }

    private void addSampleAccount(UUID id, UUID acc_id, String category, double amt, LocalDateTime start, LocalDateTime end) {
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
    public List<Budget> getBudgetsByAccount(UUID accountId){
        List<Budget> accBudgets = new ArrayList<>();

        // Iterate through all budgets to find ones for this account
        for (Budget budget : budgets)
            if (budget.getAccountID().equals(accountId))
                accBudgets.add(budget);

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
    public Budget getBudgetById(UUID id) {
        // Iterate through all budgets until the specified budget is found

        for (Budget budget : budgets)
            if (budget.getBudgetID().equals(id))
                return budget;

        // Return null if budget is not found
        return null;
    }
    /************************************************************
     * Get a filtered list of budgets specified by category
     *
     * @param accountID     id of the account to be found
     * @param category      the category that the user wants to filter with
     * @return              The list of budgets of a specific category
     ************************************************************/
    @Override
    public List<Budget> getBudgetsByCategory(UUID accountID, String category) {
        ArrayList<Budget> result = new ArrayList<Budget>();
        for (Budget budget : budgets)
            if (budget.getCategory().equalsIgnoreCase(category))
                result.add(budget);

        return result;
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

    /************************************************************
     * Inserts a new budget into list of budgets
     *
     * @param budget    The budget to be added
     * @return          True if the budget is successfully added, false if the budget is null or if it already exists
     ************************************************************/
    @Override
    public boolean insertBudget(Budget budget) {
        // Check if the given budget is not null and that the budget doesn't already exist.
        if (budget == null || getBudgetById(budget.getBudgetID()) != null)
            return false;

        // Add budget to list of budgets
        budgets.add(budget);
        return true;
    }

    /************************************************************
     * Find the given budget and delete it
     *
     * @param id    The budget to be deleted
     * @return      True if the budget is deleted, false if the budget does not exist
     ************************************************************/
    @Override
    public boolean deleteBudget(UUID id) {
        // Iterate through the list until the specified budget is found
        for (int i = 0; i < budgets.size(); i++)
            if (budgets.get(i).getBudgetID().equals(id)) {
                budgets.remove(i);
                return true;
            }

        // If the budget is not found
        return false;
    }
}
