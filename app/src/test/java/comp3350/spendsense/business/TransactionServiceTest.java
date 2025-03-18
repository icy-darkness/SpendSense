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
import comp3350.spendsense.presentation.StringLiteralsPresentation;

public class TransactionServiceTest {

    private ITransactionService transactionService;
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
    public void testGetInstance() {
        TransactionService instance1 = TransactionService.getInstance();
        TransactionService instance2 = TransactionService.getInstance();
        assertNotNull(instance1);
        assertNotNull(instance2);
        assertSame("getInstance() should return the same instance each time", instance1, instance2);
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

    @Test
    public void testGetTransaction_ValidIncomeTransaction() {
        UUID userID = UUID.randomUUID();
        String category = "Salary";
        String amount = "1000";
        String type = "Income";
        String description = "Monthly salary";

        Transaction transaction = transactionService.getTransaction(userID, category, amount, type, description);
        assertNotNull(transaction);
        assertEquals(category, transaction.getCategory());
        assertEquals(1000.0, transaction.getAmount(), 0.0001);
        assertEquals(TransactionType.INCOME, transaction.getTransactionType());
        assertEquals(description, transaction.getDescription());
    }

    @Test
    public void testGetTransaction_ValidExpenseTransaction() {
        UUID userID = UUID.randomUUID();
        String category = "Groceries";
        String amount = "200.50";
        String type = "Expense";
        String description = "Weekly grocery shopping";

        Transaction transaction = transactionService.getTransaction(userID, category, amount, type, description);
        assertNotNull(transaction);
        assertEquals(category, transaction.getCategory());
        assertEquals(200.50, transaction.getAmount(), 0.0001);
        assertEquals(TransactionType.EXPENSE, transaction.getTransactionType());
        assertEquals(description, transaction.getDescription());
    }

    @Test
    public void testGetTransaction_EmptyAmount() {
        Transaction transaction = transactionService.getTransaction(accountId, "Groceries", "", StringLiteralsPresentation.EXPENSE, "Shopping");
        assertNull(transaction);
    }

    @Test
    public void testGetTransaction_EmptyCategory() {
        Transaction transaction = transactionService.getTransaction(accountId, "", "100", StringLiteralsPresentation.EXPENSE, "Test");
        assertNull(transaction);
    }
}