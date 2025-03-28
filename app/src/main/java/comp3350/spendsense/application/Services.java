package comp3350.spendsense.application;

import comp3350.spendsense.persistence.IAccountDatabase;
import comp3350.spendsense.persistence.IBudgetDatabase;
import comp3350.spendsense.persistence.IGoalDatabase;
import comp3350.spendsense.persistence.ITransactionDatabase;

import comp3350.spendsense.persistence.hsqldb.AccountHSQLDB;
import comp3350.spendsense.persistence.hsqldb.BudgetHSQLDB;
import comp3350.spendsense.persistence.hsqldb.GoalHSQLDB;
import comp3350.spendsense.persistence.hsqldb.TransactionHSQLDB;

import comp3350.spendsense.persistence.stubs.AccountStubDatabase;
import comp3350.spendsense.persistence.stubs.BudgetStubDatabase;
import comp3350.spendsense.persistence.stubs.GoalStubDatabase;
import comp3350.spendsense.persistence.stubs.TransactionStubDatabase;

public class Services {
    private static IAccountDatabase accountsDB = null;
    private static ITransactionDatabase transactionDB = null;
    private static IGoalDatabase goalDB = null;
    private static IBudgetDatabase budgetDB = null;
    private static boolean forProduction = true; //Change to true to use HSQLDB, otherwise false for stubDB

    /**************************************************
     * Gets and initializes the accounts database
     **************************************************/
    public static synchronized IAccountDatabase getAccountDatabase()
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

    /**************************************************
     * Gets and initializes the transactions database
     **************************************************/
    public static synchronized ITransactionDatabase getTransactionDatabase()
    {
        if (transactionDB == null) {
            if(forProduction) {
                transactionDB = new TransactionHSQLDB(Main.getDBPathName());
            }else {
                transactionDB = new TransactionStubDatabase();
            }
        }
        return transactionDB;
    }

    /**************************************************
     * Gets and initializes the goals database
     **************************************************/
    public static synchronized IGoalDatabase getGoalDatabase()
    {
        if (goalDB == null) {
            if(forProduction){
                goalDB = new GoalHSQLDB(Main.getDBPathName());
            }else{
                goalDB = new GoalStubDatabase();
            }
        }
        return goalDB;
    }

    /**************************************************
     * Gets and initializes the budgets database
     **************************************************/
    public static synchronized IBudgetDatabase getBudgetDatabase()
    {
        if (budgetDB == null) {
            if(forProduction){
                budgetDB = new BudgetHSQLDB(Main.getDBPathName());
            }else{
                budgetDB = new BudgetStubDatabase();
            }
        }
        return budgetDB;
    }

}
