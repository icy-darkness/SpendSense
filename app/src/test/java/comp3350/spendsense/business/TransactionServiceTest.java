package comp3350.spendsense.business;

import org.junit.Before;
import org.junit.Test;

import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TransactionServiceTest {
//    private TransactionService transactionService;
//    private ITransactionDatabase transactiondb;
//
//    @Before
//    public void setUp() {
//        transactiondb = mock(ITransactionDatabase.class);
//        transactionService = new TransactionService(transactiondb);
//    }
//
//    @Test
//    public void testTransactionService(){
//        System.out.println("\nStarting test TransactionService");
//        Transaction transaction = new Transaction(UUID.fromString("e1127c8a-7f96-4006-8090-9bbe8847de8c"), UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"), "Salary", 3500.00, TransactionType.INCOME, LocalDateTime.of(2022, 2, 1, 9, 0), "Monthly salary credited");
//        List<Transaction> trans =new ArrayList<>();
//
//        List<Transaction> transactions =new ArrayList<>();
//        transactions.add(transaction);
//        when(transactiondb.insertTransaction(transaction)).thenReturn(true);
//
//        trans = transactionService.getAccountTrans(UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"));



//    }
}
