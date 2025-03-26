package comp3350.spendsense.objects;
import org.junit.Test;

import static org.junit.Assert.*;

import java.time.LocalDateTime;
import java.util.UUID;

import comp3350.spendsense.objects.enums.TransactionType;

public class TransactionTest {
    @Test
    public void testTransaction(){
        Transaction transaction;

        System.out.println("\nStarting testTransaction");

        transaction =  new Transaction(3, "Salary", 3500.00, TransactionType.INCOME, LocalDateTime.of(2022, 2, 1, 9, 0), "Monthly salary credited");
        assertNotNull(transaction);
        assertTrue(3 == transaction.getAccountID());
        assertTrue("Salary".equals(transaction.getCategory()));
        assertTrue(3500.00 == transaction.getAmount());
        assertTrue(TransactionType.INCOME == transaction.getTransactionType());
        assertTrue(LocalDateTime.of(2022, 2, 1, 9, 0).equals(transaction.getDate()));
        assertTrue("Monthly salary credited".equals(transaction.getDescription()));

        System.out.println("Finished testTransaction");
    }

}
