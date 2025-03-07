package comp3350.spendsense.integration;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.persistence.IGoalDatabase;
import comp3350.spendsense.business.IGoalService;
import comp3350.spendsense.business.GoalService;
import comp3350.spendsense.persistence.hsqldb.GoalHSQLDB;

public class GoalIntegration {
    private IGoalService goalService;
    private IGoalDatabase goalDatabase;
    private Goal testGoal1, testGoal2;
    private UUID accountID;

    @Before
    public void setUp() {
        goalDatabase = new GoalHSQLDB("SpendSense");
        goalService = new GoalService(goalDatabase);

        accountID = UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454");

        testGoal1 = new Goal(accountID, "Vacation", 5000.0, 1000.0, LocalDateTime.now().plusMonths(6));
        testGoal1.setId(UUID.randomUUID());

        testGoal2 = new Goal(accountID, "New Laptop", 2000.0, 500.0, LocalDateTime.now().plusMonths(3));
        testGoal2.setId(UUID.randomUUID());

        // Clean up any previous test data
        goalDatabase.deleteGoal(testGoal1.getGoalID());
        goalDatabase.deleteGoal(testGoal2.getGoalID());
    }

    @After
    public void tearDown() {
        // Clean up test data after each test
        goalDatabase.deleteGoal(testGoal1.getGoalID());
        goalDatabase.deleteGoal(testGoal2.getGoalID());
    }

    @Test
    public void testAddGoal() {
        List<Goal> list = goalService.getAccountGoals(UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"));
        assertNotNull(list);
        assertEquals(2, list.size());

        goalService.addGoal(testGoal1);
        list = goalService.getAccountGoals(UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"));
        assertEquals(3, list.size());
    }

    @Test
    public void testDeleteGoal() {
        goalService.addGoal(testGoal1);
        List<Goal> list = goalService.getAccountGoals(UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"));
        assertNotNull(list);
        assertEquals(3, list.size());

        boolean deleted = goalService.deleteGoal(testGoal1.getGoalID());
        assertTrue(deleted);

        List<Goal> goals = goalService.getAccountGoals(accountID);
        assertEquals(2, goals.size());
    }

    @Test
    public void testGetGoalsByAccount() {
        goalService.addGoal(testGoal1);
        goalService.addGoal(testGoal2);

        List<Goal> goals = goalService.getAccountGoals(accountID);
        assertEquals(4, goals.size());
    }
}