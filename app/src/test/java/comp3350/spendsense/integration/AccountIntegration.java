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

    @Before
    public void setUp() {
        accountDatabase = new AccountHSQLDB("SpendSense");
        userService = new UserService(accountDatabase);

        testAccount1 = new Account("testUser1", "password123", 100.00, LocalDateTime.now());

        testAccount2 = new Account("testUser2", "securePass", 250.00, LocalDateTime.now());
    }

    @After
    public void tearDown() {
        deleteAccountIfExists("testUser1");
        deleteAccountIfExists("testUser2");
    }

    private void deleteAccountIfExists(String username) {
        Account acc = accountDatabase.getAccountByUsername(username);
        if (acc != null)
            accountDatabase.deleteAccount(acc.getId());
    }

    @Test
    public void testInsertAccount() {
        boolean added = accountDatabase.insertAccount(testAccount1);
        assertTrue(added);

        Account fetchedAccount = accountDatabase.getAccountByUsername(testAccount1.getUsername());
        assertNotNull(fetchedAccount);
        assertEquals(testAccount1.getUsername(), fetchedAccount.getUsername());
    }

    @Test
    public void testGetAccountByUsername() {
        accountDatabase.insertAccount(testAccount1);
        Account fetchedAccount = accountDatabase.getAccountByUsername("testUser1");

        assertNotNull(fetchedAccount);
        assertEquals(testAccount1.getCreatedAt(), fetchedAccount.getCreatedAt());
    }

    @Test
    public void testGetAllAccounts() {
        int numAccounts = accountDatabase.getAllAccounts().size();

        accountDatabase.insertAccount(testAccount1);
        accountDatabase.insertAccount(testAccount2);

        List<Account> accounts = accountDatabase.getAllAccounts();
        assertEquals(numAccounts + 2, accounts.size());
    }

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

    @Test
    public void successfulLogin() {
        LoginResult result = userService.logIn("QuantumWanderer", "quantumLeap42!");
        assertEquals(LoginResult.SUCCESS, result);
    }

    @Test
    public void failedLoginWrongPass() {
        LoginResult result = userService.logIn("QuantumWanderer", "wrong");
        assertEquals(LoginResult.WRONG_PASSWORD, result);
    }

    @Test
    public void failedLoginNoUser() {
        LoginResult result = userService.logIn("username", "pass");
        assertEquals(LoginResult.ACC_NOT_FOUND, result);
    }

    @Test
    public void testIsUserLoggedIn() {
        userService.logIn("QuantumWanderer", "quantumLeap42!");
        assertTrue(userService.isUserLoggedIn());
    }

    @Test
    public void testGetLoggedInUser() {
        userService.logIn("QuantumWanderer", "quantumLeap42!");

        Account loggedInAccount = userService.getLoggedInUser();
        assertNotNull(loggedInAccount);
        assertEquals("QuantumWanderer", loggedInAccount.getUsername());
    }

    @Test
    public void testCreateUser() {
        CreateUserResult created = userService.createUser("test123", "password123");
        assertSame("Successfully created new user", created, CreateUserResult.SUCCESS);

        Account acc = accountDatabase.getAccountByUsername("test123");
        assertNotNull(acc);
        assertEquals("test123", acc.getUsername());

        deleteAccountIfExists("test123");
    }

    @Test
    public void testDoesUserExist() {
        accountDatabase.insertAccount(testAccount1);

        assertTrue(userService.doesUserExist("testUser1"));
        assertFalse(userService.doesUserExist("fakeUser1"));
    }
}