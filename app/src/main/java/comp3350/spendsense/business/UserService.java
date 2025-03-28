package comp3350.spendsense.business;

import java.time.LocalDateTime;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.enums.LoginResult;
import comp3350.spendsense.persistence.IAccountDatabase;
import comp3350.spendsense.persistence.PersistenceManager;

public class UserService implements IUserService{
    // Database for account details
    private static UserService instance;
    private final IAccountDatabase accountDB;
    private Account loggedInUser;

    /**************************************************
     * Builds an instance of UserService
     *
     * @param database  The database to use for authentication
     **************************************************/
    public UserService(IAccountDatabase database)
    {
        this.accountDB = database;
        this.loggedInUser = null;
    }

    /**************************************************
     * Get the static instance of UserService
     *
     * @return          The static instance of UserService
     **************************************************/
    public static UserService getInstance(){
        if (instance == null) {
            // Set to true use HSQLDB, false to use Stub
            instance = new UserService(PersistenceManager.getAccountDB(true));
        }
        return instance;
    }

    /**************************************************
     * Attempts to log in a user with the provided credentials.
     *
     * @param user  username entered by the user
     * @param pass  password entered by the user
     * @return      A LogInResult indicating successful login, wrong password, or account not found
     **************************************************/
    public LoginResult logIn(String user, String pass) {
        // Get the account from database
        Account search = this.accountDB.getAccountByUsername(user);

        // Check if the account is in the database
        if (search == null)
            return LoginResult.ACC_NOT_FOUND;

        // Check if the password matches the username
        if (!search.getPassword().equals(pass))
            return LoginResult.WRONG_PASSWORD;

        // Successful login
        loggedInUser = search;
        return LoginResult.SUCCESS;
    }

    /**************************************************
     * Retrieves the currently logged in user
     *
     * @return  Returns the currently logged in account
     **************************************************/
    public Account getLoggedInUser() {
        return loggedInUser;
    }

    /**************************************************
     * Checks if the user is logged in
     *
     * @return True if the user is logged in, false otherwise
     **************************************************/
    public boolean isUserLoggedIn() {
        return loggedInUser != null;
    }

    /**************************************************
     * Checks if a user already exists in the database
     *
     * @param username  The username to check for
     * @return          True if the username already exists, false otherwise
     **************************************************/
    public boolean doesUserExist(String username) {
        Account account = accountDB.getAccountByUsername(username);
        return account != null;  // If account is found, return true
    }

    /**************************************************
     * Creates a new account
     *
     * @param username  The username for the new account
     * @param password  The password for the new account
     * @return          True if account created successfully, false otherwise
     **************************************************/
    public boolean createUser(String username, String password) {
        boolean created = true;
        Account newAccount = null;

        // Check if the username already exists
        if (doesUserExist(username)) {
            created = false;  // Username already exists, return false
        }else{
            // Create a new account with the current time as createdAt and a balance of 0
            newAccount = new Account(username, password, 0.0, LocalDateTime.now());
            created = accountDB.insertAccount(newAccount);
        }

        // Save the new account to the database
       return created;
    }
}
