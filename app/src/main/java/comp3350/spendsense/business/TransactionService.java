package comp3350.spendsense.business;

import java.time.LocalDateTime;
import java.util.List;

import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.enums.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;
import comp3350.spendsense.persistence.PersistenceManager;
import comp3350.spendsense.presentation.configs.StringLiteralsPresentation;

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
            // Set to true use HSQLDB, false to use Stub
            inst = new TransactionService(PersistenceManager.getTransactionDB(true));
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
    public boolean deleteTransaction(int transactionID) {
        return transactionDB.deleteTransaction(transactionID);
    }

    /**************************************************
     * Returns a list of the transactions associated with the accountID
     *
     * @param accountID Account the transactions are associated with
     * @return The list of transactions
     **************************************************/
    @Override
    public List<Transaction> getAccountTrans(int accountID) {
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
    public List<Transaction> getAccTransByType(int accountID, String type)
    {
        return transactionDB.getTransactionsByType(accountID, type);
    }

    /**************************************************
     * Returns a transaction if all input passed in is valid
     *
     * @param userID        userID of current logged in account
     * @param category      category of transaction
     * @param amt           amount of transaction
     * @param t             type of transaction
     * @param description   description of transaction
     * @return              Transaction object if all inputs are valid, else null
     **************************************************/
    @Override
    public Transaction getTransaction(int userID, String category, String amt, String t, String description) {
        Transaction transaction = null;
        boolean added = true;

        double amount = 0.00;
        if(!amt.isEmpty() && !category.isEmpty()){
            amount = Double.parseDouble(amt);
        }else{
            added = false;
        }
        LocalDateTime time = LocalDateTime.now();


        TransactionType type;
        if(t.equals(StringLiteralsPresentation.INCOME)){
            type = TransactionType.INCOME;
        }else{
            type = TransactionType.EXPENSE;
        }

        if (added) {
            transaction = new Transaction(userID, category, amount, type, time, description);
        }
        return transaction;
    }

/**************************************************
 * Converts the parameters passed in to a Transaction object and adds it to the database
 *
 * @param userID        userID of current logged in account
 * @param category      category of transaction
 * @param amt           amount of transaction
 * @param t             type of transaction
 * @param description   description of transaction
 * @return              Transaction object if all inputs are valid, else null
 **************************************************/
    @Override
    public boolean createAndAddTransaction(int userID, String category, String amt, String t, String description){
        boolean created = false;
        Transaction transaction = getTransaction(userID,category,amt,t,description);
        if (transaction != null) {
            // Add transaction to service
            addTransaction(transaction);
            created = true;
        }
        return created;
    }
}
