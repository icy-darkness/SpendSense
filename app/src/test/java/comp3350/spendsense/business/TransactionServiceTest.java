package comp3350.spendsense.business;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.enums.TransactionType;
import comp3350.spendsense.persistence.stubs.TransactionStubDatabase;

public class TransactionServiceTest {

    private TransactionService transactionService;
    private UUID accountId;
    private Transaction testTransaction1, testTransaction2;

    @Before
    public void setUp() {
        transactionService = new TransactionService(new TransactionStubDatabase());
        accountId = UUID.randomUUID();

        testTransaction1 = new Transaction(
                accountId, "Groceries", 30.00, TransactionType.EXPENSE, LocalDateTime.now(), "Bought food"
        );
        testTransaction1.setId(UUID.randomUUID());

        testTransaction2 = new Transaction(
                accountId, "Salary", 500.00, TransactionType.INCOME, LocalDateTime.now(), "Monthly salary"
        );
        testTransaction2.setId(UUID.randomUUID());
    }

    @Test
    public void testAddTransaction() {
        boolean added = transactionService.addTransaction(testTransaction1);
        assertTrue(added);

        List<Transaction> transactions = transactionService.getAccountTrans(accountId);
        assertEquals(1, transactions.size());
        assertEquals(testTransaction1, transactions.get(0));
    }

    @Test
    public void testDeleteTransaction() {
        transactionService.addTransaction(testTransaction1);
        transactionService.addTransaction(testTransaction2);

        boolean deleted = transactionService.deleteTransaction(testTransaction1.getTransactionId());
        assertTrue(deleted);

        List<Transaction> transactions = transactionService.getAccountTrans(accountId);
        assertEquals(1, transactions.size());
        assertEquals(testTransaction2, transactions.get(0));
    }

    @Test
    public void testGetTransactionsByAccount() {
        transactionService.addTransaction(testTransaction1);
        transactionService.addTransaction(testTransaction2);

        List<Transaction> transactions = transactionService.getAccountTrans(accountId);
        assertEquals(2, transactions.size());
    }

    @Test
    public void testGetTransactionsByType() {
        transactionService.addTransaction(testTransaction1);
        transactionService.addTransaction(testTransaction2);

        List<Transaction> expenses = transactionService.getAccTransByType(accountId, "EXPENSE");
        assertEquals(1, expenses.size());
        assertEquals(testTransaction1, expenses.get(0));

        List<Transaction> incomes = transactionService.getAccTransByType(accountId, "INCOME");
        assertEquals(1, incomes.size());
        assertEquals(testTransaction2, incomes.get(0));
    }
}