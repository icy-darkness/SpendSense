package comp3350.spendsense.business;

import java.util.UUID;

import comp3350.spendsense.objects.Goal;
public interface IGoalService {
    void addGoal(Goal goal);
    void updateCurrentAmount(UUID goalID, double amount);
    void updateFinalGoalAmount(UUID goalID, double amount);
    boolean isGoalAchieved(UUID goalID);
}
