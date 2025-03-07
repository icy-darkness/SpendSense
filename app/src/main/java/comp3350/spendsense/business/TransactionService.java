package comp3350.spendsense.business;

import java.util.List;
import java.util.UUID;

import comp3350.spendsense.application.Services;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;

public class TransactionService implements ITransactionService {
    private final ITransactionDatabase transactionDB;
    private static TransactionService inst = null;

    /**************************************************
     * Builds an instance of TransactionService
     *
     * @param database  The database of the transactions
     **************************************************/
    public TransactionService(ITransactionDatabase database) {
        this.transactionDB = database;
    }

    public static TransactionService getInstance(){
        if(inst == null){
            inst = new TransactionService(Services.getTransactionDatabase());
        }
        return inst;
    }

    /**************************************************
     * Adds a transaction to the database
     *
     * @param trans Transaction to be added to the database
     * @return True if addition was successful, false if it failed.
     **************************************************/
    @Override
    public boolean addTransaction(Transaction trans) {
        return transactionDB.insertTransaction(trans);
    }

    /**************************************************
     * Deletes a transaction from the database
     *
     * @param transactionID The id of the transaction to be deleted
     * @return True if deletion worked, false otherwise
     **************************************************/
    @Override
    public boolean deleteTransaction(UUID transactionID) {
        return transactionDB.deleteTransaction(transactionID);
    }

    /**************************************************
     * Returns a list of the transactions associated with the accountID
     *
     * @param accountID Account the transactions are associated with
     * @return The list of transactions
     **************************************************/
    @Override
    public List<Transaction> getAccountTrans(UUID accountID) {
        return transactionDB.getTransactionsByAccount(accountID);
    }

    /**************************************************
     * Returns a list of transactions based on the type(INCOME or EXPENSE)
     *
     * @param accountID  account we want the transactions from
     * @param type      transaction type we want to get
     * @return          list of transactions by type if successful, null otherwise
     **************************************************/
    @Override
    public List<Transaction> getAccTransByType(UUID accountID, String type)
    {
        return transactionDB.getTransactionsByType(accountID, type);
    }
}
