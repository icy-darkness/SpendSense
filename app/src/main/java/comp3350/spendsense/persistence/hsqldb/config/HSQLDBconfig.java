package comp3350.spendsense.persistence.hsqldb.config;

public class HSQLDBconfig {
    //HSQLDB connection string literals used throughout all the files
    public static final String URL = "jdbc:hsqldb:file:";
    public static final String SHUTDOWN = ";shutdown=true";
    public static final String USER = "SA";
    public static final String PASS = "";

    //AccountHSQLDB string literals
    public static final String USERNAME = "username";
    public static final String PASSWORD = "password";
    public static final String CREATED_AT = "createdAt";
    public static final String BALANCE = "balance";
    public static final String ID = "id";

    //GoalHSQLDB string literals
    public static final String ACCOUNT_ID = "account_ID";
    public static final String NAME = "name";
    public static final String TARGET_AMOUNT = "target_amount";
    public static final String CURRENT_AMOUNT = "current_amount";
    public static final String DEADLINE = "deadline";
    public static final String GOAL_ID = "goal_ID";

    //TransactionHSQLDB string literals
    public static final String CATEGORY = "category";
    public static final String AMOUNT = "amount";
    public static final String TRANSACTION_TYPE = "transaction_Type";
    public static final String DATE = "date";
    public static final String DESCRIPTION = "description";
    public static final String TRANSACTION_ID = "transaction_ID";

}
