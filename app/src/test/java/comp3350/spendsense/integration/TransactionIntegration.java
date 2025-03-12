package comp3350.spendsense.integration;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.business.TransactionService;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.enums.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;
import comp3350.spendsense.persistence.hsqldb.TransactionHSQLDB;

public class TransactionIntegration {

    private TransactionService transactionService;
    private ITransactionDatabase transactionDatabase;
    private UUID accountId;
    private Transaction testTransaction1, testTransaction2;

    @Before
    public void setUp() {
        transactionDatabase = new TransactionHSQLDB("SpendSense");
        transactionService = new TransactionService(transactionDatabase);
        accountId = UUID.fromString("00da8a4a-3bab-4591-a5f0-8f644a6b8f7f");

        // Ensure we start fresh
        List<Transaction> existingTransactions = transactionService.getAccountTrans(accountId);
        for (Transaction t : existingTransactions) {
            transactionService.deleteTransaction(t.getTransactionId());
        }

        testTransaction1 = new Transaction(
                accountId, "Groceries", 30.00, TransactionType.EXPENSE, LocalDateTime.now(), "Bought food"
        );
        testTransaction1.setId(UUID.randomUUID());

        testTransaction2 = new Transaction(
                accountId, "Salary", 500.00, TransactionType.INCOME, LocalDateTime.now(), "Monthly salary"
        );
        testTransaction2.setId(UUID.randomUUID());
    }


    @After
    public void tearDown() {
        // Clean up test data after each test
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
        assertEquals(testTransaction1.getTransactionId(), transactions.get(0).getTransactionId());
    }

    @Test
    public void testDeleteTransaction() {
        transactionService.addTransaction(testTransaction1);
        transactionService.addTransaction(testTransaction2);

        boolean deleted = transactionService.deleteTransaction(testTransaction1.getTransactionId());
        assertTrue(deleted);

        List<Transaction> transactions = transactionService.getAccountTrans(accountId);
        assertEquals(1, transactions.size());
        assertEquals(testTransaction2.getTransactionId(), transactions.get(0).getTransactionId());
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
        assertEquals(testTransaction1.getTransactionId(), expenses.get(0).getTransactionId());

        List<Transaction> incomes = transactionService.getAccTransByType(accountId, "INCOME");
        assertEquals(1, incomes.size());
        assertEquals(testTransaction2.getTransactionId(), incomes.get(0).getTransactionId());
    }
}