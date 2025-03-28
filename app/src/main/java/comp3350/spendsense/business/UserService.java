package comp3350.spendsense.business;

import java.time.LocalDateTime;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.enums.CreateUserResult;
import comp3350.spendsense.objects.enums.LoginResult;
import comp3350.spendsense.persistence.IAccountDatabase;
import comp3350.spendsense.persistence.PersistenceManager;
import comp3350.spendsense.presentation.configs.StringLiteralsPresentation;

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
    public LoginResult login(String user, String pass) {
        LoginResult result = LoginResult.SUCCESS;
        // Get the account from database
        Account search = this.accountDB.getAccountByUsername(user);

        // Check if the account is in the database
        if (search == null) {
            result = LoginResult.ACC_NOT_FOUND;
        }

        // Check if the password matches the username
        if (!result.equals(LoginResult.ACC_NOT_FOUND) && !search.getPassword().equals(pass)) {
            result = LoginResult.WRONG_PASSWORD;
        }

        // Successful login
        loggedInUser = search;
        return result;
    }

    /**************************************************
     * Retrieves the currently logged in user
     *
     * @return  Returns the currently logged in account
     **************************************************/
    public Account getLoggedInUser() {
        if(loggedInUser == null) {
            throw new IllegalStateException(StringLiteralsPresentation.NO_USER);
        }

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
     * Checks if the length of the password is valid
     *
     * @param password  The password to check for
     * @return          SUCCESS if valid, else INVALID_PASSWORD
     **************************************************/
    private CreateUserResult isPasswordValid(String password){
        CreateUserResult result;
        // Check if the password is at least 8 characters long
        if (password.length() < 8) {
            result = CreateUserResult.INVALID_PASSWORD;
        } else {
            result = CreateUserResult.SUCCESS;
        }
        return result;
    }

    /**************************************************
     * Checks if a user already exists in the database
     *
     * @param username  The username to check for
     * @return          USER_EXISTS if the username already exists, SUCCESS otherwise
     **************************************************/
    private CreateUserResult isUsernameValid(String username){
        CreateUserResult result;
        // Check if the username already exists
        if (doesUserExist(username)) {
            result = CreateUserResult.USER_EXISTS;
        } else {
            result = CreateUserResult.SUCCESS;
        }
        return result;
    }


    /**************************************************
     * Creates a new account
     *
     * @param username  The username for the new account
     * @param password  The password for the new account
     * @return          True if account created successfully, false otherwise
     **************************************************/
    public CreateUserResult createUser(String username, String password) {
        CreateUserResult result;

        //Check if username is valid
        result = isUsernameValid(username);
        if(result.equals(CreateUserResult.SUCCESS)){
            //If username is valid, check if password is valid
            result = isPasswordValid(password);
            if(result.equals(CreateUserResult.SUCCESS)){
                // Create a new account with the current time as createdAt and a balance of 0
                Account newAccount = new Account(username, password, 0.0, LocalDateTime.now());
                boolean created = accountDB.insertAccount(newAccount);
            }
        }
        return result;
    }

    /**************************************************
     * Deletes a user with a specific id
     *
     * @param id  The id of the user to delete
     * @return    true if deleted, else false
     **************************************************/
    @Override
    public boolean deleteUser(int id){
        return accountDB.deleteAccount(id);
    }
}
