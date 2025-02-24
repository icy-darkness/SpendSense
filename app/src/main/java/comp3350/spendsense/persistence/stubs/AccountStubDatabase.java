package comp3350.spendsense.persistence.stubs;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.persistence.IAccountDatabase;

public class AccountStubDatabase implements IAccountDatabase {
    private List<Account> accounts;

    public AccountStubDatabase() {
        this.accounts = new ArrayList<>();

        // Adding 13 sample accounts with creative usernames
        addSampleAccount("QuantumWanderer", "quantumLeap42!", 1350.75, LocalDateTime.of(2020, 2, 29, 23, 59), "f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454");
        addSampleAccount("PixelPirate", "arrMatey99", 270.30, LocalDateTime.of(2024, 2, 8, 10, 30), "9d9714bf-96b5-4371-986d-125f33769670");
        addSampleAccount("NeonSamurai", "bladeRunner2049", 980.00, LocalDateTime.of(2023, 12, 25, 18, 45), "00da8a4a-3bab-4591-a5f0-8f644a6b8f7f");
        addSampleAccount("EchoPhantom", "whisperInTheVoid", 1250.45, LocalDateTime.of(2025, 1, 1, 0, 0), "aace1dbe-6dd1-4b6d-a7d8-28918a4006f2");
        addSampleAccount("CodeAlchemist", "compileMagic!", 875.20, LocalDateTime.of(2022, 7, 20, 14, 55), "1c96a14f-3991-4a31-8717-309f888efee9");
        addSampleAccount("CyberNomad", "glitchHacker007", 555.55, LocalDateTime.of(2023, 10, 26, 1, 21), "6d2edab4-2b46-425e-a002-7026b29ee011");
        addSampleAccount("MoonlightSentinel", "lunarGuardian", 720.88, LocalDateTime.of(2021, 6, 15, 8, 15), "e31b8a40-b909-4a87-9ea2-d17069046d6e");
        addSampleAccount("CelestialVoyager", "cosmicDrift22", 365.40, LocalDateTime.of(2024, 2, 29, 23, 59), "37923b5a-f634-4149-887f-fc02ed7bea28");
        addSampleAccount("ShadowCipher", "decodeTheDark", 1600.70, LocalDateTime.of(2022, 9, 30, 19, 0), "8e016149-39f0-43f9-a2de-4346271ad4af");
        addSampleAccount("PhoenixReborn", "riseFromAshes!", 999.99, LocalDateTime.of(2021, 3, 14, 15, 9), "a515d2ad-10fd-4dce-8e4f-a4444b402f04");
        addSampleAccount("StormRider", "tempestFury77", 890.60, LocalDateTime.of(2020, 7, 20, 20, 17), "551f59e0-bfae-450a-b8a3-998086eee033");
        addSampleAccount("HorizonSeeker", "endlessExpanse", 200.15, LocalDateTime.of(2023, 8, 19, 12, 0), "6141d5cc-0642-4e85-b09c-ef6c3475353e");
        addSampleAccount("AstralPioneer", "galaxyQuest42", 5200.00, LocalDateTime.of(2022, 5, 5, 5, 5), "9cee089f-e7f2-4a46-9a1a-590510d88e94");
    }

    private void addSampleAccount(String username, String password, double balance, LocalDateTime createdAt, String uuid) {
        Account acc = new Account(username, password, balance, createdAt);
        acc.setId(UUID.fromString(uuid));
        accounts.add(acc);
    }

    /************************************************************
     * Retrieves an account by its UUID
     *
     * @param id    The UUID of the account.
     * @return The account if found, null otherwise.
     ************************************************************/
    @Override
    public Account getAccountById(UUID id) {
        // Iterate through all accounts until account with the given id is found
        for (Account account : accounts)
            if (account.getId().equals(id))
                return account;

        // Return null if the specified id is not found.
        return null;
    }

    /************************************************************
     * Retrieves an account by its username
     *
     * @param username  The username of the account.
     * @return The account if found, null otherwise.
     ************************************************************/
    @Override
    public Account getAccountByUsername(String username) {
        // Iterate through all accounts until account with given username is found
        for (Account account : accounts)
            if (account.getUsername().equalsIgnoreCase(username))
                return account;

        // Return null if the specified username is not found
        return null;
    }

    /************************************************************
     * Retrieves a list of all accounts
     *
     * @return A list of all accounts.
     ************************************************************/
    @Override
    public List<Account> getAllAccounts() {
        // Returns a copy to prevent modification
        return new ArrayList<>(accounts);
    }

    /************************************************************
     * Inserts a new account into the stub database.
     *
     * @param newAcc    The account to add.
     * @return True if account is added successfully, false if the account already exists.
     ************************************************************/
    @Override
    public boolean insertAccount(Account newAcc) {
        // Check if the account already exists
        for (Account account : accounts)
            if (account.getId().equals(newAcc.getId()))
                return false;

        // If account does not already exist, add the new account.
        accounts.add(newAcc);
        return true;
    }

    /************************************************************
     * Delete an account by its id
     *
     * @param id    The UUID of the account.
     * @return True if the account is deleted successfully, false if the account does not exist.
     ************************************************************/
    @Override
    public boolean deleteAccount(UUID id) {
        // Find the account to be deleted
        for (int i = 0; i < accounts.size(); i++)
            // Compare account ids to see if account has been found
            if (accounts.get(i).getId().equals(id)) {
                accounts.remove(i);
                return true;
            }

        // If the account is not found
        return false;
    }
}
