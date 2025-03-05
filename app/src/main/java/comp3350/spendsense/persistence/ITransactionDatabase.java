package comp3350.spendsense.persistence;

import java.util.List;
import java.util.UUID;
import comp3350.spendsense.objects.Transaction;

public interface ITransactionDatabase {
    List<Transaction> getTransactionsByAccount(UUID accountId);
    List<Transaction> getTransactionsByCategory(UUID accountId, String category);
    List<Transaction> getTransactionsByType(UUID accountId, String type);
    Transaction getTransactionById(UUID transactionId);
    boolean insertTransaction(Transaction transaction);
    boolean deleteTransaction(UUID transactionId);
}
