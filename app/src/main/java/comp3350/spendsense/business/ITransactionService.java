package comp3350.spendsense.business;

import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Transaction;

public interface ITransactionService {
    static TransactionService getInstance() { return TransactionService.getInstance();}
    boolean addTransaction(Transaction trans);
    boolean deleteTransaction(int transactionID);
    List<Transaction> getAccountTrans(int accountID);
    List<Transaction> getAccTransByType(int accountID,String type);
    Transaction getTransaction (int userID, String category, String amt, String t, String description);
}
