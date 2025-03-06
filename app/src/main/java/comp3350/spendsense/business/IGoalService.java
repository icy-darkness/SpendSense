package comp3350.spendsense.business;

import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.objects.Transaction;

public interface IGoalService {
    static GoalService getInstance() { return GoalService.getInstance(); }
    boolean addGoal(Goal goal);
    boolean deleteGoal(UUID goalID);
    List<Goal> getAccountGoals(UUID accountID);
    boolean updateCurrentAmount(UUID goalID, double amount);
    boolean updateFinalGoalAmount(UUID goalID, double amount);
    boolean isGoalAchieved(UUID goalID);

}
