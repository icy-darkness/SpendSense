package comp3350.spendsense.business;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.enums.LoginResult;

public interface IUserService {
    static UserService getInstance() { return UserService.getInstance();}
    LoginResult logIn(String user, String pass);
    Account getLoggedInUser();
    boolean isUserLoggedIn();
    boolean doesUserExist(String username);
    boolean createUser(String username, String password);
}
