package comp3350.spendsense.persistence;

import java.util.List;
import comp3350.spendsense.objects.Account;

public interface IAccountDatabase {
    List<Account> getAllAccounts();
    Account insertAccount(Account newAcc);
    Account updateAccount(Account acc);
    void deleteAccount(Account acc);
}
