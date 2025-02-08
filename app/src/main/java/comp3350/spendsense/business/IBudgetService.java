package comp3350.spendsense.business;

import comp3350.spendsense.objects.Budget;
import java.util.UUID;
public interface IBudgetService {
    void addBudget(Budget budget);
    double getRemainingBudget(UUID budgetID);
    double getDailyAmount(UUID budgetID);
    boolean isBudgetExceeded(UUID budgetID);
}