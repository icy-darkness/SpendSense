package comp3350.spendsense.business;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Goal;

public interface IGoalService {
    static GoalService getInstance() { return GoalService.getInstance(); }
    boolean addGoal(Goal goal);
    boolean deleteGoal(int goalID);
    List<Goal> getAccountGoals(int accountID);
    LocalDateTime convertDate (String deadline);
    double convertDouble (String num);
    Goal getGoal(int userID, String name, String targ, String curr, String deadline);

}
