package comp3350.spendsense.integration;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;
import java.util.List;

import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.enums.CreateUserResult;
import comp3350.spendsense.persistence.IAccountDatabase;
import comp3350.spendsense.persistence.hsqldb.AccountHSQLDB;
import comp3350.spendsense.objects.enums.LoginResult;

public class AccountIntegration {
    private IAccountDatabase accountDatabase;
    private IUserService userService;
    private Account testAccount1, testAccount2;

    /**************************************************
     * Sets up the database and test accounts before each test.
     **************************************************/
    @Before
    public void setUp() {
        accountDatabase = new AccountHSQLDB("SpendSense");
        userService = new UserService(accountDatabase);

        testAccount1 = new Account("testUser1", "password123", 100.00, LocalDateTime.now());
        testAccount2 = new Account("testUser2", "securePass", 250.00, LocalDateTime.now());
    }

    /**************************************************
     * Cleans up any created accounts after each test.
     **************************************************/
    @After
    public void tearDown() {
        deleteAccountIfExists("testUser1");
        deleteAccountIfExists("testUser2");
    }

    /**************************************************
     * Deletes an account by username if it exists.
     *
     * @param username The username to delete
     **************************************************/
    private void deleteAccountIfExists(String username) {
        Account acc = accountDatabase.getAccountByUsername(username);
        if (acc != null)
            accountDatabase.deleteAccount(acc.getId());
    }

    /**************************************************
     * Tests inserting a new account into the database.
     **************************************************/
    @Test
    public void testInsertAccount() {
        boolean added = accountDatabase.insertAccount(testAccount1);
        assertTrue(added);

        Account fetchedAccount = accountDatabase.getAccountByUsername(testAccount1.getUsername());
        assertNotNull(fetchedAccount);
        assertEquals(testAccount1.getUsername(), fetchedAccount.getUsername());
    }

    /**************************************************
     * Tests retrieving an account by username.
     **************************************************/
    @Test
    public void testGetAccountByUsername() {
        accountDatabase.insertAccount(testAccount1);
        Account fetchedAccount = accountDatabase.getAccountByUsername("testUser1");

        assertNotNull(fetchedAccount);
        assertEquals(testAccount1.getCreatedAt(), fetchedAccount.getCreatedAt());
    }

    /**************************************************
     * Tests retrieving all accounts from the database.
     **************************************************/
    @Test
    public void testGetAllAccounts() {
        int numAccounts = accountDatabase.getAllAccounts().size();

        accountDatabase.insertAccount(testAccount1);
        accountDatabase.insertAccount(testAccount2);

        List<Account> accounts = accountDatabase.getAllAccounts();
        assertEquals(numAccounts + 2, accounts.size());
    }

    /**************************************************
     * Tests deleting an account by its ID.
     **************************************************/
    @Test
    public void testDeleteAccount() {
        int numAccounts = accountDatabase.getAllAccounts().size();

        accountDatabase.insertAccount(testAccount1);
        accountDatabase.insertAccount(testAccount2);

        Account fetchedAccount = accountDatabase.getAccountByUsername("testUser2");
        boolean deleted = accountDatabase.deleteAccount(fetchedAccount.getId());
        assertTrue(deleted);

        List<Account> accounts = accountDatabase.getAllAccounts();
        assertEquals(numAccounts + 1, accounts.size());
    }

    /**************************************************
     * Tests successful login for an existing user.
     **************************************************/
    @Test
    public void successfulLogin() {
        LoginResult result = userService.login("QuantumWanderer", "quantumLeap42!");
        assertEquals(LoginResult.SUCCESS, result);
    }

    /**************************************************
     * Tests login failure due to incorrect password.
     **************************************************/
    @Test
    public void failedLoginWrongPass() {
        LoginResult result = userService.login("QuantumWanderer", "wrong");
        assertEquals(LoginResult.WRONG_PASSWORD, result);
    }

    /**************************************************
     * Tests login failure for a non-existent user.
     **************************************************/
    @Test
    public void failedLoginNoUser() {
        LoginResult result = userService.login("username", "pass");
        assertEquals(LoginResult.ACC_NOT_FOUND, result);
    }

    /**************************************************
     * Tests checking if a user is logged in after login.
     **************************************************/
    @Test
    public void testIsUserLoggedIn() {
        userService.login("QuantumWanderer", "quantumLeap42!");
        assertTrue(userService.isUserLoggedIn());
    }

    /**************************************************
     * Tests retrieving the currently logged in user.
     **************************************************/
    @Test
    public void testGetLoggedInUser() {
        userService.login("QuantumWanderer", "quantumLeap42!");

        Account loggedInAccount = userService.getLoggedInUser();
        assertNotNull(loggedInAccount);
        assertEquals("QuantumWanderer", loggedInAccount.getUsername());
    }

    /**************************************************
     * Tests successful creation of a new user.
     **************************************************/
    @Test
    public void testCreateUser() {
        CreateUserResult created = userService.createUser("test123", "password123");
        assertSame("Successfully created new user", created, CreateUserResult.SUCCESS);

        Account acc = accountDatabase.getAccountByUsername("test123");
        assertNotNull(acc);
        assertEquals("test123", acc.getUsername());

        deleteAccountIfExists("test123");
    }

    /**************************************************
     * Tests if the system correctly identifies whether a user exists.
     **************************************************/
    @Test
    public void testDoesUserExist() {
        accountDatabase.insertAccount(testAccount1);

        assertTrue(userService.doesUserExist("testUser1"));
        assertFalse(userService.doesUserExist("fakeUser1"));
    }
}
