package comp3350.spendsense.business;

import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Transaction;

public interface ITransactionService {
    static TransactionService getInstance() { return TransactionService.getInstance();}
    boolean addTransaction(Transaction trans);
    boolean deleteTransaction(UUID transactionID);
    List<Transaction> getAccountTrans(UUID accountID);
    List<Transaction> getAccTransByType(UUID accountID,String type);
    Transaction getTransaction (UUID userID, String category, String amt, String t, String description);
}
