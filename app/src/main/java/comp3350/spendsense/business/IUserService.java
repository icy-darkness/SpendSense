package comp3350.spendsense.business;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.enums.LogInResult;

public interface IUserService {
    static UserService getInstance() { return UserService.getInstance();}
    LogInResult logIn(String user, String pass);
    Account getLoggedInUser();
    boolean isUserLoggedIn();
    boolean doesUserExist(String username);
    boolean createUser(String username, String password);
}
