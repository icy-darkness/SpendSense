package comp3350.spendsense.persistence;

import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Budget;

public interface IBudgetDatabase {
    boolean insertBudget(Budget budget);
    boolean deleteBudget(UUID budgetID);
    List<Budget> getBudgetsByAccount(UUID accountID);
    Budget getBudgetById(UUID budgetID);
    List<Budget> getBudgetsByCategory(UUID accountID, String category);

    boolean setRemainingBudgetVar(List<Budget> allBudgets);
}
