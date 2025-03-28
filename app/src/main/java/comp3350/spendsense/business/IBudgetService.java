package comp3350.spendsense.business;

import comp3350.spendsense.objects.Budget;

import java.time.LocalDateTime;
import java.util.List;

public interface IBudgetService {
    static BudgetService getInstance() { return BudgetService.getInstance();}
    boolean addBudget(Budget budget);
    double getRemainingBudget(int budgetID);
    //    double getDailyAmount(UUID budgetID);
    boolean isBudgetExceeded(int budgetID);
    List<Budget> getAccountBudgets(int currentUserID);
    boolean deleteBudget(int budgetID);
    Budget getBudget(int userID, String category, String amountStr, String startDateStr, String endDateStr);
    LocalDateTime convertDate(String deadline);
    double convertDouble(String num);
    boolean updateRemaining(List<Budget> allBudgets);
}
