package comp3350.spendsense.objects;

import org.junit.Test;
import comp3350.spendsense.objects.Goal;
import static org.junit.Assert.*;

import java.time.LocalDateTime;
import java.util.UUID;
public class GoalTest {
    @Test
    public void testGoal(){
        Goal goal;
        System.out.println("\nStarting testGoal");

        goal = new Goal(2, "Spending on a fragrance", 500.00, 250.00, LocalDateTime.of(2021, 12, 31, 23, 59));
        assertNotNull(goal);
        assertTrue(2 == goal.getAccountID());
        assertTrue(500 == goal.getTargetAmount());
        assertTrue(250 == goal.getCurrentAmount());

        System.out.println("Finished testGoal");
    }
}
