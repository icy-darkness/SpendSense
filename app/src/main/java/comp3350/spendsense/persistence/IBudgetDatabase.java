package comp3350.spendsense.persistence;

import java.util.List;
import comp3350.spendsense.objects.Budget;
    public interface IBudgetDatabase {
        List<Budget> getAllBudgets();
        Budget insertBudget(Budget b);
        Budget updateBudget(Budget b);
        void deleteBudget(Budget b);
}
