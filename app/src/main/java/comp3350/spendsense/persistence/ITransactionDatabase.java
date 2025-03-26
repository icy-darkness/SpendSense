package comp3350.spendsense.persistence;

import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Transaction;

public interface ITransactionDatabase {
    List<Transaction> getTransactionsByAccount(int accountId);
    List<Transaction> getTransactionsByType(int accountId, String type);
    boolean insertTransaction(Transaction transaction);
    boolean deleteTransaction(int transactionId);
}
