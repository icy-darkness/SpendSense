package comp3350.spendsense.integration;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;
import java.util.List;

import comp3350.spendsense.business.TransactionService;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.enums.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;
import comp3350.spendsense.persistence.hsqldb.TransactionHSQLDB;

public class TransactionIntegration {

    private TransactionService transactionService;
    private ITransactionDatabase transactionDatabase;
    private int accountId;
    private Transaction testTransaction1, testTransaction2;

    @Before
    public void setUp() {
        transactionDatabase = new TransactionHSQLDB("SpendSense");
        transactionService = new TransactionService(transactionDatabase);
        accountId = 3;

        // Ensure we start fresh
        List<Transaction> existingTransactions = transactionService.getAccountTrans(accountId);
        for (Transaction t : existingTransactions) {
            transactionService.deleteTransaction(t.getTransactionId());
        }

        testTransaction1 = new Transaction(
                accountId, "Groceries", 30.00, TransactionType.EXPENSE, LocalDateTime.now(), "Bought food"
        );

        testTransaction2 = new Transaction(
                accountId, "Salary", 500.00, TransactionType.INCOME, LocalDateTime.now(), "Monthly salary"
        );
    }


    @After
    public void tearDown() {
        List<Transaction> transactions = transactionService.getAccountTrans(accountId);
        for (Transaction t : transactions) {
            transactionService.deleteTransaction(t.getTransactionId());
        }
    }

    @Test
    public void testAddTransaction() {
        boolean added = transactionService.addTransaction(testTransaction1);
        assertTrue(added);

        List<Transaction> transactions = transactionService.getAccountTrans(accountId);
        assertEquals(1, transactions.size());

        Transaction t = transactions.get(0);
        assertEquals("Groceries", t.getCategory());
        assertEquals(30.00, t.getAmount(), 0.001);
        assertEquals(TransactionType.EXPENSE, t.getTransactionType());
    }

    @Test
    public void testDeleteTransaction() {
        transactionService.addTransaction(testTransaction1);
        transactionService.addTransaction(testTransaction2);

        List<Transaction> transactions = transactionService.getAccountTrans(accountId);
        assertEquals(2, transactions.size());

        int groceriesId = -1;
        for (Transaction t : transactions) {
            if (t.getCategory().equals("Groceries")) {
                groceriesId = t.getTransactionId();
                break;
            }
        }

        assertTrue(groceriesId != -1);
        boolean deleted = transactionService.deleteTransaction(groceriesId);
        assertTrue(deleted);

        List<Transaction> remaining = transactionService.getAccountTrans(accountId);
        assertEquals(1, remaining.size());
        assertEquals("Salary", remaining.get(0).getCategory());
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
        assertEquals("Groceries", expenses.get(0).getCategory());

        List<Transaction> incomes = transactionService.getAccTransByType(accountId, "INCOME");
        assertEquals(1, incomes.size());
        assertEquals("Salary", incomes.get(0).getCategory());
    }

    @Test
    public void testGetTransaction() {
        transactionService.addTransaction(testTransaction1);
        Transaction transaction = transactionService.getTransaction(accountId, "Groceries", "30.00", "StringsLiteralsPresentation.INCOME", "Bought food");
        assertNotNull(transaction);
    }
}