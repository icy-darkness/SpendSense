package comp3350.spendsense.business;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;

public interface ITransactionService {
    boolean addTransaction(Transaction trans);
    boolean deleteTransaction(UUID transactionID);
    List<Transaction> getAccountTrans(UUID accountID);
}
