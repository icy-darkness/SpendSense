package comp3350.spendsense.business;

import java.util.List;
import java.util.UUID;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.Account;
public interface ITransactionService {
    void addTransaction(Transaction trans);
    void deleteTransaction(UUID transactionID);
    List<Transaction> getAccountTrans(UUID accountID);
}
