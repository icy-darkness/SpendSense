package comp3350.spendsense.business;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.persistence.stubs.GoalStubDatabase;

public class GoalServiceTest {

    private GoalService goalService;
    private UUID accountId;
    private Goal testGoal1, testGoal2;

    @Before
    public void setUp() {
        goalService = new GoalService(new GoalStubDatabase());
        accountId = UUID.randomUUID();

        testGoal1 = new Goal(
                accountId, "New Car", 5000.00, 1000.00, LocalDateTime.now()
        );
        testGoal1.setId(UUID.randomUUID());

        testGoal2 = new Goal(
                accountId, "Vacation", 2000.00, 500.00, LocalDateTime.now()
        );
        testGoal2.setId(UUID.randomUUID());
    }

    @Test
    public void testAddGoal() {
        boolean added = goalService.addGoal(testGoal1);
        assertTrue(added);

        List<Goal> goals = goalService.getAccountGoals(accountId);
        assertEquals(1, goals.size());
        assertEquals(testGoal1, goals.get(0));
    }

    @Test
    public void testDeleteGoal() {
        goalService.addGoal(testGoal1);
        goalService.addGoal(testGoal2);

        boolean deleted = goalService.deleteGoal(testGoal1.getGoalID());
        assertTrue(deleted);

        List<Goal> goals = goalService.getAccountGoals(accountId);
        assertEquals(1, goals.size());
        assertEquals(testGoal2, goals.get(0));
    }

    @Test
    public void testGetAccountGoals() {
        goalService.addGoal(testGoal1);
        goalService.addGoal(testGoal2);

        List<Goal> goals = goalService.getAccountGoals(accountId);
        assertEquals(2, goals.size());
    }

    @Test
    public void testUpdateCurrentAmount() {
        goalService.addGoal(testGoal1);

        boolean updated = goalService.updateCurrentAmount(testGoal1.getGoalID(), 1200.00);
        assertTrue(updated);

        List<Goal> goals = goalService.getAccountGoals(accountId);
        assertEquals(1200.00, goals.get(0).getCurrentAmount(), 0.01);
    }

    @Test
    public void testUpdateFinalGoalAmount() {
        goalService.addGoal(testGoal1);

        boolean updated = goalService.updateFinalGoalAmount(testGoal1.getGoalID(), 6000.00);
        assertTrue(updated);

        List<Goal> goals = goalService.getAccountGoals(accountId);
        assertEquals(6000.00, goals.get(0).getTargetAmount(), 0.01);
    }

    @Test
    public void testIsGoalAchieved_False() {
        goalService.addGoal(testGoal1);
        boolean achieved = goalService.isGoalAchieved(testGoal1.getGoalID());
        assertFalse(achieved);
    }

    @Test
    public void testIsGoalAchieved_True() {
        goalService.addGoal(testGoal1);
        goalService.updateCurrentAmount(testGoal1.getGoalID(), 5000.00);

        boolean achieved = goalService.isGoalAchieved(testGoal1.getGoalID());
        assertTrue(achieved);
    }
}
