package comp3350.spendsense.persistence;

import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Goal;

public interface IGoalDatabase {
    List<Goal> getGoalsByAccount(UUID accountId);
    Goal getGoalById(UUID goalId);
    boolean insertGoal(Goal goal);
    boolean deleteGoal(UUID goalId);
}
