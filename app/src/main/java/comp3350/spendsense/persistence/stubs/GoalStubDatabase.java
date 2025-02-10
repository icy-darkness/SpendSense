package comp3350.spendsense.persistence.stubs;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.persistence.IGoalDatabase;

public class GoalStubDatabase implements IGoalDatabase {
    private List<Goal> goals;

    public GoalStubDatabase() {
        this.goals = new ArrayList<>();

        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"), "Trip to Japan", 5000.00, 1500.00, LocalDateTime.of(2021, 12, 31, 23, 59)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("9d9714bf-96b5-4371-986d-125f33769670"), "New Gaming PC", 2500.00, 300.00, LocalDateTime.of(2024, 11, 15, 23, 59)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("00da8a4a-3bab-4591-a5f0-8f644a6b8f7f"), "Emergency Fund", 10000.00, 2500.00, LocalDateTime.of(2022, 6, 1, 0, 0)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("aace1dbe-6dd1-4b6d-a7d8-28918a4006f2"), "Buy a Motorcycle", 8000.00, 500.00, LocalDateTime.of(2020, 9, 30, 23, 59)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("1c96a14f-3991-4a31-8717-309f888efee9"), "Home Renovation", 20000.00, 7000.00, LocalDateTime.of(2023, 4, 1, 0, 0)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("6d2edab4-2b46-425e-a002-7026b29ee011"), "Wedding Fund", 15000.00, 6000.00, LocalDateTime.of(2024, 2, 14, 0, 0)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("e31b8a40-b909-4a87-9ea2-d17069046d6e"), "New Car", 25000.00, 4000.00, LocalDateTime.of(2022, 10, 1, 0, 0)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("37923b5a-f634-4149-887f-fc02ed7bea28"), "Start a Business", 30000.00, 10000.00, LocalDateTime.of(2021, 1, 1, 0, 0)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("8e016149-39f0-43f9-a2de-4346271ad4af"), "Education Fund", 5000.00, 2000.00, LocalDateTime.of(2020, 8, 30, 23, 59)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("a515d2ad-10fd-4dce-8e4f-a4444b402f04"), "Family Vacation", 7000.00, 2500.00, LocalDateTime.of(2022, 7, 15, 0, 0)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("551f59e0-bfae-450a-b8a3-998086eee033"), "Tech Start-Up", 50000.00, 12000.00, LocalDateTime.of(2021, 1, 1, 0, 0)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("6141d5cc-0642-4e85-b09c-ef6c3475353e"), "Buy a House", 100000.00, 20000.00, LocalDateTime.of(2021, 12, 31, 23, 59)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("9cee089f-e7f2-4a46-9a1a-590510d88e94"), "Charity Fund", 3000.00, 500.00, LocalDateTime.of(2023, 12, 25, 0, 0)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"), "Retirement Savings", 200000.00, 35000.00, LocalDateTime.of(2025, 1, 1, 0, 0)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("9d9714bf-96b5-4371-986d-125f33769670"), "Buy a Drone", 1500.00, 200.00, LocalDateTime.of(2020, 10, 1, 0, 0)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("00da8a4a-3bab-4591-a5f0-8f644a6b8f7f"), "Luxury Watch", 8000.00, 1200.00, LocalDateTime.of(2022, 5, 15, 0, 0)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("aace1dbe-6dd1-4b6d-a7d8-28918a4006f2"), "Music Studio Setup", 12000.00, 3000.00, LocalDateTime.of(2022, 9, 1, 0, 0)));
        goals.add(new Goal(UUID.randomUUID(), UUID.fromString("1c96a14f-3991-4a31-8717-309f888efee9"), "Concert Tickets", 500.00, 100.00, LocalDateTime.of(2020, 9, 10, 0, 0)));
    }

    /************************************************************
     * Get a list of goals associated with the given account
     *
     * @param accountId The account to find associated goals
     * @return          A list of the goals for the account
     ************************************************************/
    @Override
    public List<Goal> getGoalsByAccount(UUID accountId) {
        List<Goal> accGoals = new ArrayList<>();

        // Iterate through all goals to find ones for this account
        for (Goal goal : goals)
            if (goal.getAccountID().equals(accountId))
                accGoals.add(goal);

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
    public Goal getGoalById(UUID id) {
        // Iterate through all goals until the specified goal is found
        for (Goal goal : goals)
            if (goal.getGoalID().equals(id))
                return goal;

        // Return null if goal is not found
        return null;
    }

    /************************************************************
     * Inserts a new goal into list of goals
     *
     * @param goal  The goal to be added
     * @return      True if the goal is successfully added, false if the goal is null or if it already exists
     ************************************************************/
    @Override
    public boolean insertGoal(Goal goal) {
        // Check if the given goal is not null and that the goal doesn't already exist.
        if (goal == null || getGoalById(goal.getGoalID()) != null)
            return false;

        // Add goal to list of goals
        goals.add(goal);
        return true;
    }

    /************************************************************
     * Find the given goal and delete it
     *
     * @param id    The goal to be deleted
     * @return      True if the goal is deleted, false if the goal does not exist
     ************************************************************/
    @Override
    public boolean deleteGoal(UUID id) {
        // Iterate through all goals until the specified goal if found
        for (int i = 0; i < goals.size(); i++)
            if (goals.get(i).getGoalID().equals(id)) {
                goals.remove(i);
                return true;
            }

        // If the goal is not found
        return false;
    }
}
