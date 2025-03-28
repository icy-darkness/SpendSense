package comp3350.spendsense.business;

import java.time.LocalDateTime;
import java.util.List;

import comp3350.spendsense.objects.Goal;

public interface IGoalService {
    boolean addGoal(Goal goal);
    boolean deleteGoal(int goalID);
    List<Goal> getAccountGoals(int accountID);
    LocalDateTime convertDate (String deadline);
    double convertDouble (String num);
    Goal getGoal(int userID, String name, String targ, String curr, String deadline);
    public boolean convertAndAddGoal(int userID, String name, String targ, String curr, String deadline);
}
