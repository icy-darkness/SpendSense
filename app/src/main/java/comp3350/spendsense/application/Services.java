package comp3350.spendsense.application;

import comp3350.spendsense.persistence.IAccountDatabase;
import comp3350.spendsense.persistence.hsqldb.AccountHSQLDB;
import comp3350.spendsense.persistence.stubs.AccountStubDatabase;

public class Services {
    private static IAccountDatabase accountsDB = null;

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
}
