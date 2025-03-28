package comp3350.spendsense.persistence.stubs;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.persistence.IGoalDatabase;

public class GoalStubDatabase implements IGoalDatabase {
    private static GoalStubDatabase instance;
    private List<Goal> goals;

    private int counter = 18; //Initially 0 users

    public GoalStubDatabase() {
        this.goals = new ArrayList<>();

        addSampleGoal(1,1, "Trip to Japan", 5000.00, 1500.00, LocalDateTime.of(2021, 12, 31, 23, 59));
        addSampleGoal(2,2, "New Gaming PC", 2500.00, 300.00, LocalDateTime.of(2024, 11, 15, 23, 59));
        addSampleGoal(3,3, "Emergency Fund", 10000.00, 2500.00, LocalDateTime.of(2022, 6, 1, 0, 0));
        addSampleGoal(4,4, "Buy a Motorcycle", 8000.00, 500.00, LocalDateTime.of(2020, 9, 30, 23, 59));
        addSampleGoal(5,5, "Home Renovation", 20000.00, 7000.00, LocalDateTime.of(2023, 4, 1, 0, 0));
        addSampleGoal(6,6, "Wedding Fund", 15000.00, 6000.00, LocalDateTime.of(2024, 2, 14, 0, 0));
        addSampleGoal(7,7, "New Car", 25000.00, 4000.00, LocalDateTime.of(2022, 10, 1, 0, 0));
        addSampleGoal(8,8, "Start a Business", 30000.00, 10000.00, LocalDateTime.of(2021, 1, 1, 0, 0));
        addSampleGoal(9,9, "Education Fund", 5000.00, 2000.00, LocalDateTime.of(2020, 8, 30, 23, 59));
        addSampleGoal(10,10, "Family Vacation", 7000.00, 2500.00, LocalDateTime.of(2022, 7, 15, 0, 0));
        addSampleGoal(11,11,"Tech Start-Up", 50000.00, 12000.00, LocalDateTime.of(2021, 1, 1, 0, 0));
        addSampleGoal(12,12,"Buy a House", 100000.00, 20000.00, LocalDateTime.of(2021, 12, 31, 23, 59));
        addSampleGoal(13,1,"Charity Fund", 3000.00, 500.00, LocalDateTime.of(2023, 12, 25, 0, 0));
        addSampleGoal(14,2,"Retirement Savings", 200000.00, 35000.00, LocalDateTime.of(2025, 1, 1, 0, 0));
        addSampleGoal(15,3,"Buy a Drone", 1500.00, 200.00, LocalDateTime.of(2020, 10, 1, 0, 0));
        addSampleGoal(16,4,"Luxury Watch", 8000.00, 1200.00, LocalDateTime.of(2022, 5, 15, 0, 0));
        addSampleGoal(17,5,"Music Studio Setup", 12000.00, 3000.00, LocalDateTime.of(2022, 9, 1, 0, 0));
        addSampleGoal(18,6,"Concert Tickets", 500.00, 100.00, LocalDateTime.of(2020, 9, 10, 0, 0));
    }

    public static GoalStubDatabase getInstance() {
        if (instance == null)
            instance = new GoalStubDatabase();

        return instance;
    }

    private void addSampleGoal(int id, int accountID, String name, double targetAmount, double currentAmount, LocalDateTime deadline) {
        Goal goal = new Goal(accountID, name, targetAmount, currentAmount, deadline);
        goal.setId(id);
        goals.add(goal);
    }

    /************************************************************
     * Get a list of goals associated with the given account
     *
     * @param accountId The account to find associated goals
     * @return          A list of the goals for the account
     ************************************************************/
    @Override
    public List<Goal> getGoalsByAccount(int accountId) {
        List<Goal> accGoals = new ArrayList<>();

        // Iterate through all goals to find ones for this account
        for (Goal goal : goals) {
            if (goal.getAccountID() == accountId) {
                accGoals.add(goal);
            }
        }
        // Return the list of goals
        return accGoals;
    }

    /************************************************************
     * Get the goal specified by its id
     *
     * @param id    The id of the goal to be found.
     * @return      The goal if found, null otherwise
     ************************************************************/
    @Override
    public Goal getGoalById(int id) {
        Goal g = null;
        // Iterate through all goals until the specified goal is found
        for (Goal goal : goals)
            if (goal.getGoalID() == id)
                g = goal;

        return g;
    }

    /************************************************************
     * Inserts a new goal into list of goals
     *
     * @param goal  The goal to be added
     * @return      True if the goal is successfully added, false if the goal is null or if it already exists
     ************************************************************/
    @Override
    public boolean insertGoal(Goal goal) {
        boolean inserted = true;

        // Check if the given goal is not null and that the goal doesn't already exist.
        if (goal == null || getGoalById(goal.getGoalID()) != null) {
            inserted = false;
        }

        // Add goal to list of goals
        counter++;
        goal.setId(counter);
        goals.add(goal);
        return inserted;
    }

    /************************************************************
     * Find the given goal and delete it
     *
     * @param id    The goal to be deleted
     * @return      True if the goal is deleted, false if the goal does not exist
     ************************************************************/
    @Override
    public boolean deleteGoal(int id) {
        boolean deleted = false;
        // Iterate through all goals until the specified goal if found
        for (int i = 0; i < goals.size(); i++)
            if (goals.get(i).getGoalID() == id) {
                goals.remove(i);
                deleted = true;
            }

        return deleted;
    }
}

