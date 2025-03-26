package comp3350.spendsense.persistence;

import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Goal;

public interface IGoalDatabase {
    List<Goal> getGoalsByAccount(int accountId);
    Goal getGoalById(int goalId);
    boolean insertGoal(Goal goal);
    boolean deleteGoal(int goalId);
}
