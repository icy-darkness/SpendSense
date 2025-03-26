package comp3350.spendsense.business;

import comp3350.spendsense.objects.Budget;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface IBudgetService {
    static BudgetService getInstance() { return BudgetService.getInstance();}
    boolean addBudget(Budget budget);
    double getRemainingBudget(UUID budgetID);
    //    double getDailyAmount(UUID budgetID);
    boolean isBudgetExceeded(UUID budgetID);
    List<Budget> getAccountBudgets(UUID currentUserID);
    boolean deleteBudget(UUID budgetID);
    Budget getBudget(UUID userID, String category, String amountStr, String startDateStr, String endDateStr);
    LocalDateTime convertDate(String deadline);
    double convertDouble(String num);

    boolean updateRemaining(List<Budget> allBudgets);
}
