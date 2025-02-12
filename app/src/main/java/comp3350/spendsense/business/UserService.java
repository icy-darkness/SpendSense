package comp3350.spendsense.business;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.LogInResult;
import comp3350.spendsense.persistence.IAccountDatabase;

public class UserService implements IUserService{
    // Database for account details
    private final IAccountDatabase accountDB;

    /**************************************************
     * Builds an instance of UserService
     *
     * @param database  The database to use for authentication
     **************************************************/
    public UserService(IAccountDatabase database)
    {
        this.accountDB = database;
    }

    /**************************************************
     * Attempts to log in a user with the provided credentials.
     *
     * @param user  username entered by the user
     * @param pass  password entered by the user
     * @return      A LogInResult indicating successful login, wrong password, or account not found
     **************************************************/
    public LogInResult LogIn(String user, String pass) {
        // Get the account from database
        Account search = this.accountDB.getAccountByUsername(user);

        // Check if the account is in the database
        if (search == null)
            return LogInResult.ACC_NOT_FOUND;

        // Check if the password matches the username
        if (!search.getPassword().equals(pass))
            return LogInResult.WRONG_PASSWORD;

        // Successful login
        return LogInResult.SUCCESS;
    }
}
