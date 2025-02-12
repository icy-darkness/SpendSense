package comp3350.spendsense.objects;
import org.junit.Test;

import static org.junit.Assert.*;

import java.time.LocalDateTime;
import java.util.UUID;

public class BudgetTest {
    @Test
    public void testBudgets(){
        Budget budget;

        System.out.println("\nStarting testBudget");

        budget = new Budget(UUID.fromString("c02b7dee-b33f-4815-8c1e-9b3aacec4b7d"), UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"), "Food", 500.00, LocalDateTime.of(2024, 1, 1, 0, 0), LocalDateTime.of(2024, 1, 31, 23, 59));
        assertNotNull(budget);
        assertTrue("c02b7dee-b33f-4815-8c1e-9b3aacec4b7d".equals((budget.getBudgetID()).toString()));
        assertTrue("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454".equals((budget.getAccountID()).toString()));
        assertTrue("Food".equals(budget.getCategory()));
        assertTrue(500.00 == budget.getAmount());
        assertTrue(LocalDateTime.of(2024, 1, 1, 0, 0).equals(budget.getStartDate()));
        assertTrue(LocalDateTime.of(2024, 1, 31, 23, 59).equals(budget.getEndDate()));

        System.out.println("Finished testBudget");
    }

}
