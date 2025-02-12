package comp3350.spendsense.business;

import comp3350.spendsense.objects.LogInResult;
import comp3350.spendsense.persistence.stubs.AccountStubDatabase;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class UserServiceTest {
    private IUserService userService;

    @Before
    public void setUp() {
        userService = new UserService(new AccountStubDatabase());
    }

    @Test
    public void testGetInstance() {
        IUserService instance1 = IUserService.getInstance(new AccountStubDatabase());
        IUserService instance2 = IUserService.getInstance(new AccountStubDatabase());

        assertNotNull("getInstance() should not return null", instance1);
        assertNotNull("getInstance() should not return null", instance2);

        assertSame("getInstance() should return the same instance every time", instance1, instance2);
    }

    @Test
    public void testLogInSuccess() {
        assertSame("Login should successfully login.", userService.logIn("QuantumWanderer", "quantumLeap42!"), LogInResult.SUCCESS);
    }

    @Test
    public void testLogInFail() {
        assertSame("Login should fail due to wrong password.", userService.logIn("QuantumWanderer", "WrongPass"), LogInResult.WRONG_PASSWORD);
        assertSame("Login should fail due to no user found.", userService.logIn("TestUser", "Password"), LogInResult.ACC_NOT_FOUND);
    }

    @Test
    public void isUserLoggedIn() {
        assertFalse("User should not be logged in.", userService.isUserLoggedIn());

        userService.logIn("QuantumWanderer", "quantumLeap42!");

        assertTrue("User should be logged in after valid login.", userService.isUserLoggedIn());
    }
}
