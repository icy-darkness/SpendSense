package comp3350.spendsense.integration;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.sql.Connection;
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

    /**************************************************
     * Sets up a real GoalService and two test goal objects
     * before each test run.
     **************************************************/
    @Before
    public void setUp() {
        IGoalDatabase goalDatabase = new GoalHSQLDB("SpendSense");
        goalService = new GoalService(goalDatabase);

        LocalDateTime date = LocalDateTime.parse("2025-04-02T00:00:00");
        accountID = 2;

        testGoal1 = new Goal(accountID, "Vacation", 5000.0, 1000.0, date.plusMonths(6));
        testGoal2 = new Goal(accountID, "New Laptop", 2000.0, 500.0, date.plusMonths(3));
    }

    /**************************************************
     * Removes test goals from the DB to maintain a clean state
     * after each test.
     **************************************************/
    @After
    public void tearDown() {
        List<Goal> goals = goalService.getAccountGoals(accountID);
        for (Goal g : goals)
            if (g.getName().equals("Vacation") || g.getName().equals("New Laptop"))
                goalService.deleteGoal(g.getGoalID());
    }

    /**************************************************
     * Tests that a goal is successfully added to the database.
     **************************************************/
    @Test
    public void testAddGoal() {
        List<Goal> list = goalService.getAccountGoals(accountID);
        int initialSize = list.size();

        goalService.addGoal(testGoal1);

        list = goalService.getAccountGoals(accountID);
        assertEquals(initialSize + 1, list.size());
    }

    /**************************************************
     * Tests that a goal can be deleted successfully
     * from the database.
     **************************************************/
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

    /**************************************************
     * Tests retrieving all goals associated with a
     * specific account.
     **************************************************/
    @Test
    public void testGetGoalsByAccount() {
        int initialSize = goalService.getAccountGoals(accountID).size();

        goalService.addGoal(testGoal1);
        goalService.addGoal(testGoal2);

        List<Goal> goals = goalService.getAccountGoals(accountID);
        assertEquals(initialSize + 2, goals.size());
    }

    /**************************************************
     * Tests that getGoal returns a valid Goal object
     * when given correct input strings.
     **************************************************/
    @Test
    public void testGetGoalValid() {
        goalService.addGoal(testGoal1);
        Goal goal = goalService.getGoal(accountID, "Vacation", "5000.0", "1000.0", "2025-10-04");
        assertNotNull(goal);
    }

    /**************************************************
     * Tests that a PersistenceException is thrown
     * when the DB connection is closed.
     **************************************************/
    @Test
    public void testGetGoalsByAccount_ThrowsPersistenceException() throws Exception {
        GoalHSQLDB goalDB = new GoalHSQLDB("SpendSense");

        // Forcefully close connection using reflection
        java.lang.reflect.Field connectionField = GoalHSQLDB.class.getDeclaredField("persistentConnection");
        connectionField.setAccessible(true);
        Connection conn = (Connection) connectionField.get(goalDB);
        conn.close();

        // Should now throw PersistenceException when accessed
        assertThrows(
                comp3350.spendsense.persistence.hsqldb.exceptions.PersistenceException.class,
                () -> goalDB.getGoalsByAccount(1)
        );
    }
}
