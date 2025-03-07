package comp3350.spendsense.business;

import java.util.List;
import java.util.UUID;

import comp3350.spendsense.application.Services;
import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.persistence.IGoalDatabase;

public class GoalService implements IGoalService{
    private final IGoalDatabase goalDB;
    private static GoalService inst = null;
    /**************************************************
     * Builds an instance of GoaLService
     **************************************************/
    public GoalService(IGoalDatabase database) {
        this.goalDB = database;
    }

    /**************************************************
     * Get the static instance of GoalService
     *
     * @return          The static instance of GoalService
     **************************************************/
    public static GoalService getInstance(){
        if(inst == null){
            inst = new GoalService(Services.getGoalDatabase());
        }
        return inst;
    }

    /**************************************************
     * This method is used to add a goal
     *
     * @param goal  The goal to insert into the database
     * @return          True if the goal inserted already exists, false otherwise
     **************************************************/
    @Override
    public boolean addGoal(Goal goal) {
        return goalDB.insertGoal(goal);
    }

    /**************************************************
     * This method is used to delete a goal
     *
     * @param goalID  The goalID to delete into the database
     * @return          True if the goal deleted already exists, false otherwise
     **************************************************/
    @Override
    public boolean deleteGoal(UUID goalID) {
        return goalDB.deleteGoal(goalID);
    }

    /**************************************************
     * Gets all the goals for a specific user
     *
     * @param accountID The user for which we need the goals
     * @return          List of goals if successful, null otherwise
     **************************************************/
    @Override
    public List<Goal> getAccountGoals(UUID accountID) {
        return goalDB.getGoalsByAccount(accountID);
    }
}
