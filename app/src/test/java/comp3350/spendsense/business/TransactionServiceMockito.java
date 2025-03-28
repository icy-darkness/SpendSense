package comp3350.spendsense.business;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.enums.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;
import comp3350.spendsense.presentation.configs.StringLiteralsPresentation;

public class TransactionServiceMockito {
    private ITransactionService transactionService;
    private ITransactionDatabase mockDatabase;

    private int accountId;
    private Transaction testTransaction1, testTransaction2;

    /**************************************************
     * Sets up the mock database and sample transactions
     **************************************************/
    @Before
    public void setUp() {
        mockDatabase = mock(ITransactionDatabase.class);
        transactionService = new TransactionService(mockDatabase);
        accountId = 12;

        testTransaction1 = new Transaction(
                accountId, "Groceries", 30.00, TransactionType.EXPENSE, LocalDateTime.now(), "Bought food"
        );

        testTransaction2 = new Transaction(
                accountId, "Salary", 500.00, TransactionType.INCOME, LocalDateTime.now(), "Monthly salary"
        );
    }

    /**************************************************
     * Resets mock database after each test
     **************************************************/
    @After
    public void tearDown() {
        Mockito.reset(mockDatabase);
    }

    /**************************************************
     * Verifies singleton behavior of TransactionService
     **************************************************/
    @Test
    public void testGetInstance() {
        TransactionService instance1 = TransactionService.getInstance();
        TransactionService instance2 = TransactionService.getInstance();

        assertNotNull(instance1);
        assertNotNull(instance2);
        assertSame(instance1, instance2);
    }

    /**************************************************
     * Verifies a transaction can be added successfully
     **************************************************/
    @Test
    public void testAddTransaction() {
        when(mockDatabase.insertTransaction(testTransaction1)).thenReturn(true);
        when(mockDatabase.getTransactionsByAccount(accountId)).thenReturn(Arrays.asList(testTransaction1));

        boolean added = transactionService.addTransaction(testTransaction1);
        assertTrue(added);

        List<Transaction> transactions = transactionService.getAccountTrans(accountId);
        assertEquals(1, transactions.size());
        assertEquals(testTransaction1, transactions.get(0));
    }

    /**************************************************
     * Verifies a transaction can be deleted successfully
     **************************************************/
    @Test
    public void testDeleteTransaction() {
        when(mockDatabase.insertTransaction(testTransaction1)).thenReturn(true);
        when(mockDatabase.insertTransaction(testTransaction2)).thenReturn(true);
        when(mockDatabase.deleteTransaction(testTransaction1.getTransactionId())).thenReturn(true);
        when(mockDatabase.getTransactionsByAccount(accountId)).thenReturn(Arrays.asList(testTransaction2));

        transactionService.addTransaction(testTransaction1);
        transactionService.addTransaction(testTransaction2);

        boolean deleted = transactionService.deleteTransaction(testTransaction1.getTransactionId());
        assertTrue(deleted);

        List<Transaction> transactions = transactionService.getAccountTrans(accountId);
        assertEquals(1, transactions.size());
        assertEquals(testTransaction2, transactions.get(0));
    }

    /**************************************************
     * Verifies all transactions for an account can be retrieved
     **************************************************/
    @Test
    public void testGetTransactionsByAccount() {
        when(mockDatabase.getTransactionsByAccount(accountId)).thenReturn(Arrays.asList(testTransaction1, testTransaction2));

        List<Transaction> transactions = transactionService.getAccountTrans(accountId);
        assertEquals(2, transactions.size());
    }

    /**************************************************
     * Verifies transactions can be filtered by type
     **************************************************/
    @Test
    public void testGetTransactionsByType() {
        when(mockDatabase.getTransactionsByAccount(accountId)).thenReturn(Arrays.asList(testTransaction1, testTransaction2));

        when(mockDatabase.getTransactionsByType(accountId, "EXPENSE")).thenReturn(List.of(testTransaction1));
        when(mockDatabase.getTransactionsByType(accountId, "INCOME")).thenReturn(List.of(testTransaction2));

        List<Transaction> expenses = transactionService.getAccTransByType(accountId, "EXPENSE");
        assertEquals(1, expenses.size());
        assertEquals(testTransaction1, expenses.get(0));

        List<Transaction> incomes = transactionService.getAccTransByType(accountId, "INCOME");
        assertEquals(1, incomes.size());
        assertEquals(testTransaction2, incomes.get(0));
    }

    /**************************************************
     * Verifies a valid income transaction is created
     **************************************************/
    @Test
    public void testGetTransaction_ValidIncomeTransaction() {
        Transaction transaction = transactionService.getTransaction(2, "Salary", "1000", "Income", "Monthly salary");

        assertNotNull(transaction);
        assertEquals("Salary", transaction.getCategory());
        assertEquals(1000.0, transaction.getAmount(), 0.0001);
        assertEquals(TransactionType.INCOME, transaction.getTransactionType());
        assertEquals("Monthly salary", transaction.getDescription());
    }

    /**************************************************
     * Verifies a valid expense transaction is created
     **************************************************/
    @Test
    public void testGetTransaction_ValidExpenseTransaction() {
        Transaction transaction = transactionService.getTransaction(2, "Groceries", "200.50", "Expense", "Weekly grocery shopping");

        assertNotNull(transaction);
        assertEquals("Groceries", transaction.getCategory());
        assertEquals(200.50, transaction.getAmount(), 0.0001);
        assertEquals(TransactionType.EXPENSE, transaction.getTransactionType());
        assertEquals("Weekly grocery shopping", transaction.getDescription());
    }

    /**************************************************
     * Returns null if amount field is empty
     **************************************************/
    @Test
    public void testGetTransaction_EmptyAmount() {
        Transaction transaction = transactionService.getTransaction(accountId, "Groceries", "", StringLiteralsPresentation.EXPENSE, "Shopping");
        assertNull(transaction);
    }

    /**************************************************
     * Returns null if category field is empty
     **************************************************/
    @Test
    public void testGetTransaction_EmptyCategory() {
        Transaction transaction = transactionService.getTransaction(accountId, "", "100", StringLiteralsPresentation.EXPENSE, "Test");
        assertNull(transaction);
    }

    /**************************************************
     * Verifies createAndAddTransaction returns true for valid input
     **************************************************/
    @Test
    public void testCreateAndAddTransaction_Success() {
        when(mockDatabase.insertTransaction(any(Transaction.class))).thenReturn(true);

        boolean result = transactionService.createAndAddTransaction(
                accountId, "Dining", "75.50", "Expense", "Dinner at restaurant"
        );

        assertTrue(result);
        verify(mockDatabase).insertTransaction(any(Transaction.class));
    }

    /**************************************************
     * Verifies createAndAddTransaction returns false on invalid input
     **************************************************/
    @Test
    public void testCreateAndAddTransaction_InvalidAmount() {
        boolean result = transactionService.createAndAddTransaction(
                accountId, "Snacks", "", "Income", "Missing amount"
        );
        assertFalse(result);
        verify(mockDatabase, never()).insertTransaction(any());
    }
}
