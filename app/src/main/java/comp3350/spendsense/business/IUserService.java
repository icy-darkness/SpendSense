package comp3350.spendsense.business;

import comp3350.spendsense.objects.Account;
public interface IUserService {
    Account LogIn(String user, String pass); //, AccountDatabase ??????);
}
