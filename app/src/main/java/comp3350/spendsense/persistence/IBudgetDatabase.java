package comp3350.spendsense.persistence;

import java.util.List;
import java.util.UUID;
import comp3350.spendsense.objects.Budget;

public interface IBudgetDatabase {
    List<Budget> getBudgetsByAccount(UUID accountId);
    Budget getBudgetById(UUID budgetId);
    boolean insertBudget(Budget budget);
    boolean deleteBudget(UUID budgetId);
}
