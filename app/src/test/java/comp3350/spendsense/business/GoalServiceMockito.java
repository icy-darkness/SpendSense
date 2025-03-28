package comp3350.spendsense.business;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import comp3350.spendsense.business.exceptions.InvalidDateException;
import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.persistence.IGoalDatabase;

public class GoalServiceMockito {
    private IGoalService goalService;
    private IGoalDatabase mockDatabase;

    private int accountId;
    private Goal testGoal1, testGoal2;

    /**************************************************
     * Sets up mock database and sample goals before each test
     **************************************************/
    @Before
    public void setUp() {
        mockDatabase = Mockito.mock(IGoalDatabase.class);
        goalService = new GoalService(mockDatabase);

        accountId = 1;

        testGoal1 = new Goal(accountId, "New Car", 5000.00, 1000.00, LocalDateTime.now());
        testGoal2 = new Goal(accountId, "Vacation", 2000.00, 500.00, LocalDateTime.now());
    }

    /**************************************************
     * Resets the mock database after each test
     **************************************************/
    @After
    public void tearDown() {
        Mockito.reset(mockDatabase);
    }

    /**************************************************
     * Verifies singleton pattern for GoalService
     **************************************************/
    @Test
    public void testGetInstance() {
        GoalService instance1 = GoalService.getInstance();
        GoalService instance2 = GoalService.getInstance();

        assertNotNull(instance1);
        assertNotNull(instance2);
        assertSame(instance1, instance2);
    }

    /**************************************************
     * Verifies that a goal can be added successfully
     **************************************************/
    @Test
    public void testAddGoal() {
        when(mockDatabase.insertGoal(testGoal1)).thenReturn(true);
        when(mockDatabase.getGoalsByAccount(accountId)).thenReturn(Arrays.asList(testGoal1));

        boolean added = goalService.addGoal(testGoal1);
        assertTrue(added);

        List<Goal> goals = goalService.getAccountGoals(accountId);
        assertEquals(1, goals.size());
        assertEquals(testGoal1, goals.get(0));
    }

    /**************************************************
     * Verifies that a goal can be deleted successfully
     **************************************************/
    @Test
    public void testDeleteGoal() {
        when(mockDatabase.insertGoal(testGoal1)).thenReturn(true);
        when(mockDatabase.insertGoal(testGoal2)).thenReturn(true);
        when(mockDatabase.deleteGoal(testGoal1.getGoalID())).thenReturn(true);
        when(mockDatabase.getGoalsByAccount(accountId)).thenReturn(Arrays.asList(testGoal2));

        goalService.addGoal(testGoal1);
        goalService.addGoal(testGoal2);

        boolean deleted = goalService.deleteGoal(testGoal1.getGoalID());
        assertTrue(deleted);

        List<Goal> goals = goalService.getAccountGoals(accountId);
        assertEquals(1, goals.size());
        assertEquals(testGoal2, goals.get(0));
    }

    /**************************************************
     * Retrieves all goals for a given account ID
     **************************************************/
    @Test
    public void testGetAccountGoals() {
        when(mockDatabase.getGoalsByAccount(accountId)).thenReturn(Arrays.asList(testGoal1, testGoal2));

        List<Goal> goals = goalService.getAccountGoals(accountId);
        assertEquals(2, goals.size());
        assertEquals(testGoal1, goals.get(0));
        assertEquals(testGoal2, goals.get(1));
    }

    /**************************************************
     * Tests conversion of a valid future date string
     **************************************************/
    @Test
    public void testConvertDate_ValidFutureDate() {
        String futureDate = LocalDateTime.now().plusDays(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDateTime result = goalService.convertDate(futureDate);
        assertNotNull(result);
    }

    /**************************************************
     * Tests that a past date string returns null
     **************************************************/
    @Test
    public void testConvertDate_PastDate() {
        String pastDate = "2000-01-01";
        LocalDateTime result = goalService.convertDate(pastDate);
        assertNull(result);
    }

    /**************************************************
     * Tests conversion of a valid number string to double
     **************************************************/
    @Test
    public void testConvertDouble_ValidNumber() {
        assertEquals(100.5, goalService.convertDouble("100.5"), 0.1);
    }

    /**************************************************
     * Tests conversion of an invalid string to double
     **************************************************/
    @Test
    public void testConvertDouble_InvalidString() {
        assertEquals(-1, goalService.convertDouble("abc"), 0.001);
    }

    /**************************************************
     * Tests conversion of an empty string to double
     **************************************************/
    @Test
    public void testConvertDouble_EmptyString() {
        assertEquals(-1, goalService.convertDouble(""), 0.01);
    }

    /**************************************************
     * Tests creation of a goal with valid input strings
     **************************************************/
    @Test
    public void testGetGoal_ValidInputs() {
        int userID = 20;
        String name = "New Car";
        String target = "5000";
        String current = "1000";
        String deadline = LocalDateTime.now().plusDays(10).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        Goal goal = goalService.getGoal(userID, name, target, current, deadline);
        assertNotNull(goal);
        assertEquals(name, goal.getName());
        assertEquals(5000, goal.getTargetAmount(), 0.1);
        assertEquals(1000, goal.getCurrentAmount(), 0.1);
    }

    /**************************************************
     * Tests rejection of a goal with past deadline
     **************************************************/
    @Test
    public void testGetGoal_InvalidDate() {
        Goal goal = goalService.getGoal(accountId, "Car", "5000", "1000", "2000-01-01");
        assertNull(goal);
    }

    /**************************************************
     * Tests rejection of a goal with invalid or empty target
     **************************************************/
    @Test
    public void testGetGoal_InvalidTargetAmount() {
        Goal goal = goalService.getGoal(accountId, "Car", "-1000", "1000", "2025-01-01");
        assertNull(goal);

        goal = goalService.getGoal(accountId, "Car", "", "1000", "2025-01-01");
        assertNull(goal);
    }

    /**************************************************
     * Tests rejection of a goal with invalid or empty current amount
     **************************************************/
    @Test
    public void testGetGoal_InvalidCurrentAmount() {
        Goal goal = goalService.getGoal(accountId, "Car", "5000", "-500", "2025-01-01");
        assertNull(goal);

        goal = goalService.getGoal(accountId, "Car", "100", "", "2025-01-01");
        assertNull(goal);
    }

    /**************************************************
     * Tests rejection when current savings exceed the target
     **************************************************/
    @Test
    public void testGetGoal_CurrentGreaterThanTarget() {
        Goal goal = goalService.getGoal(accountId, "Car", "5000", "6000", "2025-01-01");
        assertNull(goal);
    }

    /**************************************************
     * Tests successful conversion and addition of a valid goal
     **************************************************/
    @Test
    public void testConvertAndAddGoal_Success() {
        String name = "New Bike";
        String target = "1000";
        String current = "500";
        String deadline = LocalDateTime.now().plusDays(5).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        goalService.getGoal(accountId, name, target, current, deadline);
        when(mockDatabase.insertGoal(Mockito.any(Goal.class))).thenReturn(true);

        boolean result = goalService.convertAndAddGoal(accountId, name, target, current, deadline);
        assertTrue(result);
    }

    /**************************************************
     * Tests that invalid input does not add a goal
     **************************************************/
    @Test
    public void testConvertAndAddGoal_InvalidInput() {
        String name = "";
        String target = "abc";
        String current = "-50";
        String deadline = "2000-01-01"; // in the past

        boolean result = goalService.convertAndAddGoal(accountId, name, target, current, deadline);
        assertFalse(result);
    }

    /**************************************************
     * Verifies that convertDate throws exception on invalid format
     **************************************************/
    @Test
    public void testConvertDate_InvalidFormatThrowsException() {
        assertThrows(InvalidDateException.class, () -> {
            goalService.convertDate("not-a-date");
        });
    }
}
