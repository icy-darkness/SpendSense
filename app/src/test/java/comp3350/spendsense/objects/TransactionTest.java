package comp3350.spendsense.objects;
import org.junit.Test;

import static org.junit.Assert.*;

import java.time.LocalDateTime;
import java.util.UUID;

public class TransactionTest {
    @Test
    public void testTransaction(){
        Transaction transaction;

        System.out.println("\nStarting testTransaction");

        transaction =  new Transaction(UUID.fromString("e1127c8a-7f96-4006-8090-9bbe8847de8c"), UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"), "Salary", 3500.00, TransactionType.INCOME, LocalDateTime.of(2022, 2, 1, 9, 0), "Monthly salary credited");
        assertNotNull(transaction);
        assertTrue("e1127c8a-7f96-4006-8090-9bbe8847de8c".equals((transaction.getTransactionId()).toString()));
        assertTrue("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454".equals((transaction.getAccountID()).toString()));
        assertTrue("Salary".equals(transaction.getCategory()));
        assertTrue(3500.00 == transaction.getAmount());
        assertTrue(TransactionType.INCOME == transaction.getTransactionType());
        assertTrue(LocalDateTime.of(2022, 2, 1, 9, 0).equals(transaction.getDate()));
        assertTrue("Monthly salary credited".equals(transaction.getDescription()));

        System.out.println("Finished testTransaction");
    }

}
