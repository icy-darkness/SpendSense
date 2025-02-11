package comp3350.spendsense.business;
import java.security.AccessControlContext;

import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.objects.Account;
import comp3350.spendsense.persistence.stubs.AccountStubDatabase;

public class UserService implements IUserService{
    private AccountStubDatabase db = new AccountStubDatabase();
//    public UserService(AccountStubDatabase database)
    public UserService()
    {
//        db = database;
    }

    public int LogIn(String user, String pass)
    {
        Account search = db.getAccountByUsername(user);
        if(search != null)
        {
            //case where user is found in stubdb

            if(search.getPassword().equals(pass))
            {
                //Case where pass and user is found in the system; case sensitive
                System.out.println("Logged in");
                return 1;
            }
            else
            {
                //case where user is found but wrong password; case sensitive
                System.out.println("Wrong password");
                return 0;
            }
        }
        else
        {
            System.out.println("No user found");
            return 0;
        }

    }

}
