package comp3350.spendsense.business;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;

public interface ITransactionService {
    static TransactionService getInstance() { return TransactionService.getInstance();}
    boolean addTransaction(Transaction trans);
    boolean deleteTransaction(UUID transactionID);
    List<Transaction> getAccountTrans(UUID accountID);
    List<Transaction> getAccTransByType(UUID accountID,String type);
    Transaction getTransactionID(UUID transID);
    public ITransactionDatabase getDB();
}
