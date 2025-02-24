package comp3350.spendsense.business;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.List;

import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.TransactionType;
import comp3350.spendsense.persistence.stubs.TransactionStubDatabase;

public class TransactionServiceTest {
    private TransactionService transactionService;
    private UUID testAccount;

    @Before
    public void setUp(){
        transactionService = new TransactionService(TransactionStubDatabase.getInstance());
        testAccount = (UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"));
    }

    @Test
    public void testGetAllTransactions() {
        List<Transaction> allTransactions = transactionService.getAccountTrans(testAccount);

        // Checks that the list is valid and has been loaded
        assertNotNull("Transaction list should not be null.", allTransactions);
        assertFalse("Transaction list should not be empty.", allTransactions.isEmpty());

        // Ensure each transaction in the list belongs to the correct account
        for (Transaction transaction : allTransactions) {
            assertEquals("All transactions should belong to the correct account.", testAccount, transaction.getAccountID());
        }
    }

    @Test
    public void testAddTransaction() {
        // Create a test transaction to be added
        Transaction newTransaction = new Transaction(
                UUID.randomUUID(),
                testAccount,
                "Test Transaction",
                500,
                TransactionType.EXPENSE,
                LocalDateTime.now(),
                "Testing transaction"
        );

        // Test adding the transaction
        int numTransactions = transactionService.getAccountTrans(testAccount).size();
        assertTrue("Transaction should be added successfully.", transactionService.addTransaction(newTransaction));
        assertEquals("Transaction list should be 1 transaction longer.", numTransactions + 1, transactionService.getAccountTrans(testAccount).size());
    }

    @Test
    public void testDeleteTransaction() {
        List<Transaction> transactionList = transactionService.getAccountTrans(testAccount);
        assertFalse("Transaction list should not be empty.", transactionList.isEmpty());

        // Starting size
        int numTransactions = transactionList.size();

        // Test deleting the transaction
        Transaction toDelete = transactionList.get(0);
        assertTrue("Transaction should be deleted.", transactionService.deleteTransaction(toDelete.getTransactionId()));

        // Update transactionList
        transactionList = transactionService.getAccountTrans(testAccount);
        assertEquals("Transaction list should be 1 transaction shorter.", numTransactions - 1, transactionList.size());
    }
}
