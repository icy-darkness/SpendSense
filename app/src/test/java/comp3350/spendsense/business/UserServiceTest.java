package comp3350.spendsense.business;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
import java.time.LocalDateTime;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.enums.CreateUserResult;
import comp3350.spendsense.objects.enums.LoginResult;
import comp3350.spendsense.persistence.stubs.AccountStubDatabase;

public class UserServiceTest {

    private IUserService userService;
    private Account testAccount1, testAccount2;

    @Before
    public void setUp() {
        userService = new UserService(new AccountStubDatabase());

        testAccount1 = new Account("user1", "password1", 100.0, LocalDateTime.now());

        testAccount2 = new Account("user2", "password2", 200.0, LocalDateTime.now());

        userService.createUser(testAccount1.getUsername(), testAccount1.getPassword());
        userService.createUser(testAccount2.getUsername(), testAccount2.getPassword());
    }

    @Test
    public void testGetInstance() {
        UserService instance1 = UserService.getInstance();
        UserService instance2 = UserService.getInstance();
        assertNotNull(instance1);
        assertNotNull(instance2);
        assertSame("getInstance() should return the same instance each time", instance1, instance2);
    }

    @Test
    public void testCreateUser_Success() {
        CreateUserResult created = userService.createUser("newUser", "newPassword");
        assertSame("Successfully created user", created, CreateUserResult.SUCCESS);
    }

    @Test
    public void testCreateUser_FailsWhenUserExists() {
        CreateUserResult created = userService.createUser("user1", "password1");
        assertSame("Username already exists so cannot create new user", created, CreateUserResult.USER_EXISTS);
    }

    @Test
    public void testCreateUser_FailsWhenPasswordIsShort() {
        CreateUserResult created = userService.createUser("user3", "pass");
        assertSame("Passwords is shorter than 8 characters", created, CreateUserResult.INVALID_PASSWORD);
    }

    @Test
    public void testLogin_Success() {
        LoginResult result = userService.login("user1", "password1");
        assertEquals(LoginResult.SUCCESS, result);
        assertNotNull(userService.getLoggedInUser());
    }

    @Test
    public void testLogin_Fail_AccountNotFound() {
        LoginResult result = userService.login("nonexistentUser", "password");
        assertEquals(LoginResult.ACC_NOT_FOUND, result);
    }

    @Test
    public void testLogin_Fail_WrongPassword() {
        LoginResult result = userService.login("user1", "wrongPassword");
        assertEquals(LoginResult.WRONG_PASSWORD, result);
    }

    @Test
    public void testGetLoggedInUser() {
        userService.login("user2", "password2");
        Account loggedIn = userService.getLoggedInUser();
        assertNotNull(loggedIn);
        assertEquals("user2", loggedIn.getUsername());
    }

    @Test
    public void testIsUserLoggedIn() {
        userService.login("user1", "password1");
        assertTrue(userService.isUserLoggedIn());
    }

    @Test
    public void testDeleteExistingAccount() {
        boolean result = userService.deleteUser(2);
        assertTrue("Account should be deleted", result);
    }

    @Test
    public void testDeleteNonExistingAccount() {
        boolean result = userService.deleteUser(99);
        assertFalse("Deleting a non-existent account should return false", result);
    }

    @Test
    public void testIsUserLoggedOutInitially() {
        assertFalse(userService.isUserLoggedIn());
    }
}
