package comp3350.spendsense.persistence;

import comp3350.spendsense.application.Main;
import comp3350.spendsense.persistence.hsqldb.AccountHSQLDB;
import comp3350.spendsense.persistence.hsqldb.GoalHSQLDB;
import comp3350.spendsense.persistence.hsqldb.TransactionHSQLDB;
import comp3350.spendsense.persistence.stubs.AccountStubDatabase;
import comp3350.spendsense.persistence.stubs.GoalStubDatabase;
import comp3350.spendsense.persistence.stubs.TransactionStubDatabase;

public class PersistenceManager {
    private static IAccountDatabase accountDB = null;
    private static ITransactionDatabase transactionDB = null;
    private static IGoalDatabase goalDB = null;

    /**************************************************
     * Returns the singleton instance of the account database.
     *
     * @param forProduction Whether to use the real HSQLDB (true) or the stub (false)
     * @return The IAccountDatabase instance
     **************************************************/
    public static synchronized IAccountDatabase getAccountDB(boolean forProduction) {
        if (accountDB == null)
            if (forProduction)
                accountDB = new AccountHSQLDB(Main.getDBPathName());
            else
                accountDB = new AccountStubDatabase();

        return accountDB;
    }

    /**************************************************
     * Returns the singleton instance of the transaction database.
     *
     * @param forProduction Whether to use the real HSQLDB (true) or the stub (false)
     * @return The ITransactionDatabase instance
     **************************************************/
    public static synchronized ITransactionDatabase getTransactionDB(boolean forProduction) {
        if (transactionDB == null)
            if (forProduction)
                transactionDB = new TransactionHSQLDB(Main.getDBPathName());
            else
                transactionDB = new TransactionStubDatabase();

        return transactionDB;
    }

    /**************************************************
     * Returns the singleton instance of the goal database.
     *
     * @param forProduction Whether to use the real HSQLDB (true) or the stub (false)
     * @return The IGoalDatabase instance
     **************************************************/
    public static synchronized IGoalDatabase getGoalDB(boolean forProduction) {
        if (goalDB == null)
            if (forProduction)
                goalDB = new GoalHSQLDB(Main.getDBPathName());
            else
                goalDB = new GoalStubDatabase();

        return goalDB;
    }
}
