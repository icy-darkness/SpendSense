package comp3350.spendsense.business;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.enums.CreateUserResult;
import comp3350.spendsense.objects.enums.LoginResult;

public interface IUserService {
    LoginResult login(String user, String pass);
    Account getLoggedInUser();
    boolean isUserLoggedIn();
    boolean doesUserExist(String username);
    CreateUserResult createUser(String username, String password);
    boolean deleteUser (int id);
}
