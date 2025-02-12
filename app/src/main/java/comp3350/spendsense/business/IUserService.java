package comp3350.spendsense.business;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.LogInResult;

public interface IUserService {
    LogInResult LogIn(String user, String pass);
    public Account getLoggedInUser();
}
