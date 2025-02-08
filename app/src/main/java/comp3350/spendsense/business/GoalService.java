package comp3350.spendsense.business;

import java.util.UUID;

import comp3350.spendsense.objects.Goal;

public class GoalService implements IGoalService{
    public void addGoal(Goal goal)
    {
        // add the goal to the DB
    }
    public void updateCurrentAmount(UUID goalID, double amount)
    {
        //updates the current progress of the goal
    }

    public void updateFinalGoalAmount(UUID goalID, double amount)
    {
        //updates the end goal amount
    }

    public boolean isGoalAchieved(UUID goalID)
    {
        //specifies if the goal is active or not
        return false;
    }

}
