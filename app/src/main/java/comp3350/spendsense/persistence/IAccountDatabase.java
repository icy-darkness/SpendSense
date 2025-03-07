package comp3350.spendsense.persistence;

import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Account;

public interface IAccountDatabase {
    Account getAccountById(UUID id);
    Account getAccountByUsername(String username);
    List<Account> getAllAccounts();
    boolean insertAccount(Account account);
    boolean deleteAccount(UUID id);
}
