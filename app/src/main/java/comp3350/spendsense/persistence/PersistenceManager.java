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

    public static synchronized IAccountDatabase getAccountDB(boolean forProduction) {
        if (accountDB == null)
            if (forProduction)
                accountDB = new AccountHSQLDB(Main.getDBPathName());
            else
                accountDB = new AccountStubDatabase();

        return accountDB;
    }

    public static synchronized ITransactionDatabase getTransactionDB(boolean forProduction) {
        if (transactionDB == null)
            if (forProduction)
                transactionDB = new TransactionHSQLDB(Main.getDBPathName());
            else
                transactionDB = new TransactionStubDatabase();

        return transactionDB;
    }

    public static synchronized IGoalDatabase getGoalDB(boolean forProduction) {
        if (goalDB == null)
            if (forProduction)
                goalDB = new GoalHSQLDB(Main.getDBPathName());
            else
                goalDB = new GoalStubDatabase();

        return goalDB;
    }
}
