package comp3350.spendsense.presentation.configs;

/************************************************************
 * This class defines a collection of constant string literals
 * used throughout the presentation layer
 ************************************************************/
public class StringLiteralsPresentation {

    //Transaction activity string literals
    public static final String SELECTED = "Selected: ";
    public static final String NO_SELECTION = "No selection made";
    public static final String TRANS_ADDED = "Transaction added!";
    public static final String TRANS_FAILED = "Failed to add transaction!";

    //Goal activity string literals
    public static final String GOAL_ADDED = "Goal Added!";
    public static final String GOAL_FAILED = "Failed to add goal";
    public static final String GOAL_DELETED = "Goal Deleted!";
    public static final String GOAL_DELETE_FAILED = "Failed to delete goal";
    public static final String NO_GOAL_SELECTED = "No goal selected!";

    //String literals for MainActivity
    public static final String NO_ACCOUNT = "No account found with that username.";
    public static final String INCORRECT_PASSWORD = "Password is incorrect, try again.";
    public static final String LOGIN_SUCCESS = "Login Successful!";
    public static final String PASSWORD_LENGTH = "Password must be at least 8 characters long.";
    public static final String USER_EXISTS = "Username already exists. Try a different one.";
    public static final String ACCOUNT_SUCCESS = "Account created successfully! Use your credentials and click log in now.";

    //Transaction activity string literals
    public static final String TRANS_DELETED = "Transaction Deleted!";
    public static final String TRANS_DELETE_FAILED = "Failed to delete transaction!";
    public static final String NO_TRANS_SELECTED = "No transaction selected!";

    //Goal and Transaction adapter Strings for choosing color of selected item
    public static final String GREEN = "#A9FFA9";
    public static final String DARK_GREEN = "#DDFFDD";

    //Income, Transaction and Expense String literals used throughout presentation layer
    public static final String INCOME = "Income";
    public static final String EXPENSE = "Expense";
    public static final String TRANSACTION = "Transaction";
    public static final String INC = "INCOME";
    public static final String EXP = "EXPENSE";
    public static final String NO_USER = "No user logged in!";

    //Regex
    public static final String FORWARD_SLASH = "/";

    //String literals for the persistence layer
    public static final String DB_PATH = "db";
    public static final String ASSETS_FAIL = "Failed to copy assets";


}
