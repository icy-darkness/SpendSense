package comp3350.spendsense.persistence;

import java.util.List;

import comp3350.spendsense.objects.Budget;

public interface IBudgetDatabase {
    boolean insertBudget(Budget budget);
    boolean deleteBudget(int budgetID);
    List<Budget> getBudgetsByAccount(int accountID);
    Budget getBudgetById(int budgetID);
    List<Budget> getBudgetsByCategory(int accountID, String category);
    boolean setRemainingBudgetVar(List<Budget> allBudgets);

    int getNewId();

}
