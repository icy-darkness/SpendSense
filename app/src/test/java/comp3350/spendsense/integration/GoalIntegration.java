package comp3350.spendsense.integration;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;
import java.util.List;

import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.persistence.IGoalDatabase;
import comp3350.spendsense.business.IGoalService;
import comp3350.spendsense.business.GoalService;
import comp3350.spendsense.persistence.hsqldb.GoalHSQLDB;

public class GoalIntegration {
    private IGoalService goalService;
    private Goal testGoal1, testGoal2;
    private int accountID;

    @Before
    public void setUp() {
        IGoalDatabase goalDatabase = new GoalHSQLDB("SpendSense");
        goalService = new GoalService(goalDatabase);

        LocalDateTime date = LocalDateTime.parse("2025-04-02T00:00:00");
        accountID = 2;

        testGoal1 = new Goal(accountID, "Vacation", 5000.0, 1000.0, date.plusMonths(6));

        testGoal2 = new Goal(accountID, "New Laptop", 2000.0, 500.0, date.plusMonths(3));
    }

    @After
    public void tearDown() {
        List<Goal> goals = goalService.getAccountGoals(accountID);
        for (Goal g : goals)
            if (g.getName().equals("Vacation") || g.getName().equals("New Laptop"))
                goalService.deleteGoal(g.getGoalID());
    }

    @Test
    public void testAddGoal() {
        List<Goal> list = goalService.getAccountGoals(accountID);
        int initialSize = list.size();

        goalService.addGoal(testGoal1);

        list = goalService.getAccountGoals(accountID);
        assertEquals(initialSize + 1, list.size());
    }

    @Test
    public void testDeleteGoal() {
        goalService.addGoal(testGoal1);

        List<Goal> list = goalService.getAccountGoals(accountID);
        int initialSize = list.size();

        Goal addedGoal = null;
        for (Goal g : list) {
            if (g.getName().equals("Vacation")) {
                addedGoal = g;
                break;
            }
        }

        assertNotNull(addedGoal);

        boolean deleted = goalService.deleteGoal(addedGoal.getGoalID());
        assertTrue(deleted);

        List<Goal> updatedGoals = goalService.getAccountGoals(accountID);
        assertEquals(initialSize - 1, updatedGoals.size());
    }

    @Test
    public void testGetGoalsByAccount() {
        int initialSize = goalService.getAccountGoals(accountID).size();

        goalService.addGoal(testGoal1);
        goalService.addGoal(testGoal2);

        List<Goal> goals = goalService.getAccountGoals(accountID);
        assertEquals(initialSize + 2, goals.size());
    }

    @Test
    public void testGetGoalValid() {
        goalService.addGoal(testGoal1);
        Goal goal = goalService.getGoal(accountID, "Vacation", "5000.0", "1000.0", "2025-10-04");
        assertNotNull(goal);
    }
}