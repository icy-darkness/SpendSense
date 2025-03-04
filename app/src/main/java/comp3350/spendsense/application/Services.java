package comp3350.spendsense.application;

import comp3350.spendsense.persistence.IAccountDatabase;
import comp3350.spendsense.persistence.ITransactionDatabase;
import comp3350.spendsense.persistence.hsqldb.AccountHSQLDB;
import comp3350.spendsense.persistence.hsqldb.TransactionHSQLDB;
import comp3350.spendsense.persistence.stubs.AccountStubDatabase;
import comp3350.spendsense.persistence.stubs.TransactionStubDatabase;

public class Services {
    private static IAccountDatabase accountsDB = null;
    private static ITransactionDatabase transactionDB = null;

    public static synchronized IAccountDatabase getAccountDatabase(boolean forProduction)
    {
        if (accountsDB == null) {
            if(forProduction){
                accountsDB = new AccountHSQLDB(Main.getDBPathName());
            }else{
                accountsDB = new AccountStubDatabase();
            }
        }
        return accountsDB;
    }

    public static synchronized ITransactionDatabase getTransactionDatabase(boolean forProduction)
    {
        if (transactionDB == null) {
            if(forProduction){
                transactionDB = new TransactionHSQLDB(Main.getDBPathName());
            }else{
                transactionDB = new TransactionStubDatabase();
            }
        }
        return transactionDB;
    }
}
