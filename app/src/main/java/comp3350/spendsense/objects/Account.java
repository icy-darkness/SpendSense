package comp3350.spendsense.objects;

// Import Packages
import java.util.UUID;

public class Account {
    private final UUID id;
    private String username;
    private String password;
    private final long createdAt;
    private double balance;

    /************************************************************
     * Constructs a new Account object
     *
     * @param username  Username for the account
     * @param password  Password for the account
     * @param balance   Starting balance of the account
     ************************************************************/
    public Account(String username, String password, double balance){
        this.id = UUID.randomUUID();
        this.username = username;
        this.password = password;
        this.createdAt = System.currentTimeMillis();
        this.balance = balance;

    }

    //Get functions that will return class values
    public String getUsername() { return username;}
    public String getPassword() { return password;}
    public double getBalance() { return balance;}
    public UUID getId() { return id;}

    //sets the balance of the account. will be affect budget and be affected by transactions
    public void setBalance(double newBalance)
    {
        balance = newBalance;
    }
}
