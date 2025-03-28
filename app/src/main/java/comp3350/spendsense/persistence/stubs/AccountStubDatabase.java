package comp3350.spendsense.persistence.stubs;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.persistence.IAccountDatabase;

public class AccountStubDatabase implements IAccountDatabase {
    private List<Account> accounts;
    private int counter = 12; //Initially 0 users

    public AccountStubDatabase() {
        this.accounts = new ArrayList<>();

        // Adding 13 sample accounts with creative usernames
        addSampleAccount("QuantumWanderer", "quantumLeap42!", 1350.75, LocalDateTime.of(2020, 2, 29, 23, 59), 1);
        addSampleAccount("PixelPirate", "arrMatey99", 270.30, LocalDateTime.of(2024, 2, 8, 10, 30), 2);
        addSampleAccount("NeonSamurai", "bladeRunner2049", 980.00, LocalDateTime.of(2023, 12, 25, 18, 45), 3);
        addSampleAccount("EchoPhantom", "whisperInTheVoid", 1250.45, LocalDateTime.of(2025, 1, 1, 0, 0), 4);
        addSampleAccount("CodeAlchemist", "compileMagic!", 875.20, LocalDateTime.of(2022, 7, 20, 14, 55), 5);
        addSampleAccount("CyberNomad", "glitchHacker007", 555.55, LocalDateTime.of(2023, 10, 26, 1, 21), 6);
        addSampleAccount("MoonlightSentinel", "lunarGuardian", 720.88, LocalDateTime.of(2021, 6, 15, 8, 15), 7);
        addSampleAccount("CelestialVoyager", "cosmicDrift22", 365.40, LocalDateTime.of(2024, 2, 29, 23, 59), 8);
        addSampleAccount("ShadowCipher", "decodeTheDark", 1600.70, LocalDateTime.of(2022, 9, 30, 19, 0), 8);
        addSampleAccount("PhoenixReborn", "riseFromAshes!", 999.99, LocalDateTime.of(2021, 3, 14, 15, 9), 9);
        addSampleAccount("StormRider", "tempestFury77", 890.60, LocalDateTime.of(2020, 7, 20, 20, 17), 10);
        addSampleAccount("HorizonSeeker", "endlessExpanse", 200.15, LocalDateTime.of(2023, 8, 19, 12, 0), 11);
        addSampleAccount("AstralPioneer", "galaxyQuest42", 5200.00, LocalDateTime.of(2022, 5, 5, 5, 5), 12);
    }

    private void addSampleAccount(String username, String password, double balance, LocalDateTime createdAt, int id) {
        Account acc = new Account(username, password, balance, createdAt);
        acc.setID(id);
        accounts.add(acc);
    }

    /************************************************************
     * Retrieves an account by its UUID
     *
     * @param id    The UUID of the account.
     * @return The account if found, null otherwise.
     ************************************************************/
    @Override
    public Account getAccountById(int id) {
        Account acc = null;
        // Iterate through all accounts until account with the given id is found
        for (Account account : accounts) {
            if (account.getId() == id) {
                acc = account;
            }
        }
        return acc;
    }

    /************************************************************
     * Retrieves an account by its username
     *
     * @param username  The username of the account.
     * @return The account if found, null otherwise.
     ************************************************************/
    @Override
    public Account getAccountByUsername(String username) {
        Account acc = null;
        // Iterate through all accounts until account with given username is found
        for (Account account : accounts) {
            if (account.getUsername().equalsIgnoreCase(username)) {
                acc = account;
            }
        }

        return acc;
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
        boolean inserted = true;
        // Check if the account already exists
        for (Account account : accounts) {
            if (account.getId() == newAcc.getId()) {
                inserted = false;
            }
        }
        // If account does not already exist, add the new account.
        counter++;
        newAcc.setID(counter);
        accounts.add(newAcc);
        return inserted;
    }

    /************************************************************
     * Delete an account by its id
     *
     * @param id    The UUID of the account.
     * @return True if the account is deleted successfully, false if the account does not exist.
     ************************************************************/
    @Override
    public boolean deleteAccount(int id) {
        boolean deleted = false;
        // Find the account to be deleted
        for (int i = 0; i < accounts.size(); i++) {
            // Compare account ids to see if account has been found
            if (accounts.get(i).getId() == id) {
                accounts.remove(i);
                deleted = true;
            }
        }
        return deleted;
    }
}
