package comp3350.spendsense.integration;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.Account;
import comp3350.spendsense.persistence.IAccountDatabase;
import comp3350.spendsense.persistence.hsqldb.AccountHSQLDB;
import comp3350.spendsense.objects.enums.LogInResult;

public class AccountIntegration {
    private IAccountDatabase accountDatabase;
    private IUserService userService;
    private Account testAccount1, testAccount2;

    @Before
    public void setUp() {
        accountDatabase = new AccountHSQLDB("SpendSense");
        userService = new UserService(accountDatabase);

        testAccount1 = new Account("testUser1", "password123", 100.00, LocalDateTime.now());
//        testAccount1.setID(17);

        testAccount2 = new Account("testUser2", "securePass", 250.00, LocalDateTime.now());
//        testAccount2.setID(8);
    }

    @After
    public void tearDown() {
        // Clean up test data after each test
        Account acc1 = accountDatabase.getAccountByUsername("testUser1");
        if(acc1 != null) {
            int id1 = acc1.getId();
            accountDatabase.deleteAccount(id1);
        }

        Account acc2 = accountDatabase.getAccountByUsername("testUser2");
        if(acc2 != null) {
            int id2 = acc2.getId();
            accountDatabase.deleteAccount(id2);
        }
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
        int numAccounts = 6;
        List<Account> accounts = accountDatabase.getAllAccounts();
        assertEquals(numAccounts, accounts.size());

        accountDatabase.insertAccount(testAccount1);
        accountDatabase.insertAccount(testAccount2);
        numAccounts += 2;

        accounts = accountDatabase.getAllAccounts();
        assertEquals(numAccounts, accounts.size());
    }

    @Test
    public void testDeleteAccount() {
        int numAccounts = 6;
        List<Account> accounts = accountDatabase.getAllAccounts();
        assertEquals(numAccounts, accounts.size());

        accountDatabase.insertAccount(testAccount1);
        accountDatabase.insertAccount(testAccount2);
        numAccounts += 2;

        Account fetchedAccount = accountDatabase.getAccountByUsername("testUser2");
        boolean deleted = accountDatabase.deleteAccount(fetchedAccount.getId());
        assertTrue(deleted);
        numAccounts -= 1;

        accounts = accountDatabase.getAllAccounts();
        assertEquals(numAccounts, accounts.size());
    }

    @Test
    public void successfulLogin() {
        LogInResult result = userService.logIn("QuantumWanderer", "quantumLeap42!");
        assertEquals(LogInResult.SUCCESS, result);
    }

    @Test
    public void failedLoginWrongPass() {
        LogInResult result = userService.logIn("QuantumWanderer", "wrong");
        assertEquals(LogInResult.WRONG_PASSWORD, result);
    }

    @Test
    public void failedLoginNoUser() {
        LogInResult result = userService.logIn("username", "pass");
        assertEquals(LogInResult.ACC_NOT_FOUND, result);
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
}