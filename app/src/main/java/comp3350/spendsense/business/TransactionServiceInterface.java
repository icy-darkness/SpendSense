package comp3350.spendsense.business;

import java.util.UUID;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.Account;
public interface TransactionServiceInterface {
    void addTransaction(Transaction trans);
    void deleteTransaction(UUID transactionID);
    Account getAccountTrans(UUID accountID);
}
