package comp3350.spendsense.business;
import java.security.AccessControlContext;

import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.objects.Account;
import comp3350.spendsense.persistence.stubs.AccountStubDatabase;

public class UserService implements IUserService{
    AccountStubDatabase db;
    public UserService(AccountStubDatabase database)
    {
        db = database;
    }

    public Account LogIn(String user, String pass)
    {
        Account search = db.getAccountByUsername(user);
        if(search != null)
        {
            //case where user is found in stubdb

            if(search.getPassword().equals(pass))
            {
                //Case where pass and user is found in the system; case sensitive
                System.out.println("Logged in");
                return search;
            }
            else
            {
                //case where user is found but wrong password; case sensitive
                System.out.println("Wrong password");
                return null;
            }
        }
        else
        {
            System.out.println("No user found");
            return null;
        }

    }

}
