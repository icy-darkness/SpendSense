package comp3350.spendsense.business;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

import comp3350.spendsense.business.configs.TimeConfig;
import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.persistence.IGoalDatabase;
import comp3350.spendsense.persistence.PersistenceManager;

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
            // Set to true use HSQLDB, false to use Stub
            inst = new GoalService(PersistenceManager.getGoalDB(true));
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
    public boolean deleteGoal(int goalID) {
        return goalDB.deleteGoal(goalID);
    }

    /**************************************************
     * Gets all the goals for a specific user
     *
     * @param accountID The user for which we need the goals
     * @return          List of goals if successful, null otherwise
     **************************************************/
    @Override
    public List<Goal> getAccountGoals(int accountID) {
        return goalDB.getGoalsByAccount(accountID);
    }

    /**************************************************
     * Converts passed in string to LocalDateTime
     *
     * @param deadline  string we want to convert
     * @return          LocalDateTime object if string is valid, else null
     **************************************************/
    @Override
    public LocalDateTime convertDate(String deadline) {
        LocalDateTime date = null;

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(TimeConfig.DATE_FORMAT);
            date = LocalDateTime.parse(deadline + TimeConfig.TIME_PARSE, formatter);
        } catch (DateTimeParseException e) {
            //throw new InvalidDateException(e);
        }

        //Ensure deadline is a future date
        if(date != null && date.isBefore(LocalDateTime.now())){
            date = null;
        }

        return date;
    }

    /**************************************************
     * Converts the given string into a double
     *
     * @param num      string to convert
     * @return         positive double if valid, else -1
     **************************************************/
    @Override
    public double convertDouble(String num) {
        double converted = -1;
        if(!num.isEmpty()){
            try {
                converted = Double.parseDouble(num);
            } catch (NumberFormatException e) {
                converted = -1;
            }
        }
        return converted;
    }

    /**************************************************
     * Returns a goal object if all input passed in is valid
     *
     * @param userID        userID of current logged in account
     * @param name          name of savings goal
     * @param targ          target amount of savings
     * @param curr          current amount of savings
     * @param deadline      deadline of goal
     * @return              Goal object if all inputs are valid, else null
     **************************************************/
    @Override
    public Goal getGoal(int userID, String name, String targ, String curr, String deadline) {
        Goal goal = null;
        boolean added = true;

        LocalDateTime date = convertDate(deadline);
        if(date == null || name.isEmpty()){
            added = false;
        }

        if(name.isEmpty()){
            added = false;
        }

        double target = 0.00;
        double current = 0.00;
        if(added && !targ.isEmpty() && !curr.isEmpty()) {
            target = convertDouble(targ);
            current = convertDouble(curr);
        }else{
            added = false;
        }

        if(target <= 0 || current <= 0){
            added = false;
        }

        if(current > target){
            added = false;
        }

        if (added) {
            goal = new Goal(userID, name, target, current, date);
        }
        return goal;
    }

    /**************************************************
     * Converts the parameters passed in to a Goal object and adds it to the database
     *
     * @param userID        userID of current logged in account
     * @param name          name of savings goal
     * @param targ          target amount of savings
     * @param curr          current amount of savings
     * @param deadline      deadline of goal
     * @return              true if added to database, false otherwise
     **************************************************/
    @Override
    public boolean convertAndAddGoal(int userID, String name, String targ, String curr, String deadline){
        boolean converted = false;
        Goal goal = getGoal(userID, name, targ, curr, deadline);
        if(goal != null){
            converted = addGoal(goal);

        }
        return converted;
    }

}
