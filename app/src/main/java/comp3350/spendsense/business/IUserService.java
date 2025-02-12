package comp3350.spendsense.business;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.LogInResult;
import comp3350.spendsense.persistence.IAccountDatabase;

public interface IUserService {
    static UserService getInstance(IAccountDatabase database) { return UserService.getInstance(database);}
    LogInResult logIn(String user, String pass);
    Account getLoggedInUser();
    boolean isUserLoggedIn();
}
