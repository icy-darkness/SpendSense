package comp3350.spendsense.business;

import comp3350.spendsense.application.Services;
import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.LogInResult;
import comp3350.spendsense.persistence.IAccountDatabase;

public class UserService implements IUserService{
    // Database for account details
    private static UserService instance;
    private final IAccountDatabase accountDB;
    private Account loggedInUser;
    boolean forProduction = true;

    /**************************************************
     * Builds an instance of UserService
     *
//   * @param database  The database to use for authentication
     **************************************************/
    public UserService()
    {
        this.accountDB = Services.getAccountDatabase(forProduction);
        this.loggedInUser = null;
    }

    /**************************************************
     * Get the static instance of UserService
     *
     * @return          The static instance of UserService
     **************************************************/
    public static UserService getInstance(){
        if (instance == null) {
            instance = new UserService();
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
    public LogInResult logIn(String user, String pass) {
        // Get the account from database
        Account search = this.accountDB.getAccountByUsername(user);

        // Check if the account is in the database
        if (search == null)
            return LogInResult.ACC_NOT_FOUND;

        // Check if the password matches the username
        if (!search.getPassword().equals(pass))
            return LogInResult.WRONG_PASSWORD;

        // Successful login
        loggedInUser = search;
        return LogInResult.SUCCESS;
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
}
