package comp3350.spendsense.business;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
import java.time.LocalDateTime;
import java.util.UUID;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.enums.LogInResult;
import comp3350.spendsense.persistence.stubs.AccountStubDatabase;

public class UserServiceTest {

    private IUserService userService;
    private Account testAccount1, testAccount2;

    @Before
    public void setUp() {
        userService = new UserService(new AccountStubDatabase());

        testAccount1 = new Account("user1", "password1", 100.0, LocalDateTime.now());
//        testAccount1.setId(UUID.randomUUID());

        testAccount2 = new Account("user2", "password2", 200.0, LocalDateTime.now());
//        testAccount2.setId(UUID.randomUUID());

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
        boolean created = userService.createUser("newUser", "newPass");
        assertTrue(created);
    }

    @Test
    public void testCreateUser_FailsWhenUserExists() {
        boolean created = userService.createUser("user1", "password1");
        assertFalse(created);
    }

    @Test
    public void testLogin_Success() {
        LogInResult result = userService.logIn("user1", "password1");
        assertEquals(LogInResult.SUCCESS, result);
        assertNotNull(userService.getLoggedInUser());
    }

    @Test
    public void testLogin_Fail_AccountNotFound() {
        LogInResult result = userService.logIn("nonexistentUser", "password");
        assertEquals(LogInResult.ACC_NOT_FOUND, result);
    }

    @Test
    public void testLogin_Fail_WrongPassword() {
        LogInResult result = userService.logIn("user1", "wrongPassword");
        assertEquals(LogInResult.WRONG_PASSWORD, result);
    }

    @Test
    public void testGetLoggedInUser() {
        userService.logIn("user2", "password2");
        Account loggedIn = userService.getLoggedInUser();
        assertNotNull(loggedIn);
        assertEquals("user2", loggedIn.getUsername());
    }

    @Test
    public void testIsUserLoggedIn() {
        userService.logIn("user1", "password1");
        assertTrue(userService.isUserLoggedIn());
    }

    @Test
    public void testIsUserLoggedOutInitially() {
        assertFalse(userService.isUserLoggedIn());
    }
}
