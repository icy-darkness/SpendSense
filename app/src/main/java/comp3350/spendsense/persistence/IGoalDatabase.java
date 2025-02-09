package comp3350.spendsense.persistence;

import java.util.List;

import comp3350.spendsense.objects.Goal;
public interface IGoalDatabase {
    List<Goal> getAllGoals();
    Goal insertGoal(Goal g);
    Goal updateGoal(Goal g);
    void deleteGoal(Goal g);
}
