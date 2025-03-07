package comp3350.spendsense.business;

//import java.util.List; ???
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.application.Services;
import comp3350.spendsense.objects.Goal;
//import comp3350.spendsense.objects.TransactionType; ???
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.persistence.IGoalDatabase;
import comp3350.spendsense.persistence.stubs.GoalStubDatabase;

public class GoalService implements IGoalService{
    private final IGoalDatabase goalDB;
    private static GoalService inst = null;
    /**************************************************
     * Builds an instance of GoaLService
     **************************************************/
    private GoalService(IGoalDatabase database) {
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
    @Override
    public boolean addGoal(Goal goal) {
        return goalDB.insertGoal(goal);
    }
    @Override
    public boolean deleteGoal(UUID goalID) {
        return goalDB.deleteGoal(goalID);
    }
    @Override
    public List<Goal> getAccountGoals(UUID accountID) {
        return goalDB.getGoalsByAccount(accountID);
    }
    @Override
    public boolean updateCurrentAmount(UUID goalID, double amount)
    {
        Goal search = goalDB.getGoalById(goalID);

        boolean result = false;

        if(search != null){
            search.setCurrentAmount(amount);
            result = true;
        }
        else{
            // message about no goal???
        }

        return result;
    }
    @Override
    public boolean updateFinalGoalAmount(UUID goalID, double amount)
    {
        Goal search = goalDB.getGoalById(goalID);

        boolean result = false;

        if (amount >= 0){
            if(search != null){
                search.setTargetAmount(amount);
                result = true;
            }
            else{
                // message about no goal???
            }
        }
        else{
            // message about invalid goal???
        }

        return result;
    }
    @Override
    public boolean isGoalAchieved(UUID goalID)
    {
        //specifies if the goal is active or not
        Goal search = goalDB.getGoalById( goalID );

        boolean result = false;

        if(search != null) {
            result = search.getCurrentAmount() >= search.getTargetAmount();
        } else {
            // message about no goal???
        }

        return result;
    }

}
