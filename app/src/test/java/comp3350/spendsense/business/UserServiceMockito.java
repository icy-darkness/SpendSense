package comp3350.spendsense.business;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.enums.CreateUserResult;
import comp3350.spendsense.objects.enums.LoginResult;
import comp3350.spendsense.persistence.IAccountDatabase;

public class UserServiceMockito {
    private IUserService userService;
    private IAccountDatabase mockDatabase;
    private Account testAccount1, testAccount2;

    @Before
    public void setUp() {
        mockDatabase = mock(IAccountDatabase.class);
        userService = new UserService(mockDatabase);

        testAccount1 = new Account("user1", "password1", 100.0, LocalDateTime.now());
        testAccount2 = new Account("user2", "password2", 200.0, LocalDateTime.now());

        when(mockDatabase.getAccountByUsername("user1")).thenReturn(testAccount1);
        when(mockDatabase.getAccountByUsername("user2")).thenReturn(testAccount2);
        when(mockDatabase.getAccountByUsername("nonexistentUser")).thenReturn(null);

        when(mockDatabase.insertAccount(any(Account.class))).thenReturn(true);
    }

    @Test
    public void testGetInstance() {
        UserService instance1 = UserService.getInstance();
        UserService instance2 = UserService.getInstance();

        assertNotNull(instance1);
        assertNotNull(instance2);
        assertSame(instance1, instance2);
    }

    @After
    public void tearDown() {
        Mockito.reset(mockDatabase);
    }

    @Test
    public void testCreateUser_Success() {
        when(mockDatabase.getAccountByUsername("newUser")).thenReturn(null);

        CreateUserResult created = userService.createUser("newUser", "newPassword");
        assertSame("Successfully created user", created, CreateUserResult.SUCCESS);

        verify(mockDatabase).insertAccount(any(Account.class));
    }

    @Test
    public void testCreateUser_FailsWhenUserExists() {
        // Already mocked: user1 exists
        CreateUserResult created = userService.createUser("user1", "password1");
        assertSame("Username already exists so cannot create new user", created, CreateUserResult.USER_EXISTS);
        verify(mockDatabase, never()).insertAccount(any());
    }

    @Test
    public void testLogin_Success() {
        LoginResult result = userService.login("user1", "password1");
        assertEquals(LoginResult.SUCCESS, result);
        assertNotNull(userService.getLoggedInUser());
        assertEquals("user1", userService.getLoggedInUser().getUsername());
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
    public void testIsUserLoggedOutInitially() {
        assertFalse(userService.isUserLoggedIn());
    }
}
