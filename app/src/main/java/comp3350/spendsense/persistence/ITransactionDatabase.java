package comp3350.spendsense.persistence;

import java.util.List;

import comp3350.spendsense.objects.Transaction;
public interface ITransactionDatabase {
    List<Transaction> getAllTransactions();
    Transaction insertTransaction(Transaction t);
    Transaction updateTransaction(Transaction t);
    void deleteTransaction(Transaction t);
}
