package comp3350.spendsense.objects;

// Import Packages
import java.util.UUID;
import  java.time.LocalDateTime;

public class Account {
    private UUID id; //userID
    private String username;
    private String password;
    private final LocalDateTime createdAt; //time when account was created
    private double balance; //account balance

    /************************************************************
     * Constructs a new Account object
     *
     * @param username  Username for the account
     * @param password  Password for the account
     * @param balance   Starting balance of the account
     * @param createdAt Time when account was created
     ************************************************************/
    public Account(String username, String password, double balance, LocalDateTime createdAt){
        this.username = username;
        this.password = password;
        this.createdAt = createdAt;
        this.balance = balance;
    }

     /* Getter method to retrieve username*/
    public String getUsername() { return username;}

    /* Getter method to retrieve password of the user */
    public String getPassword() { return password;}

    /* Getter method to get account balance */
    public double getBalance() { return balance;}

    /* Getter method to retrieve userID */
    public UUID getId() { return id;}

    /*Setter method to set userID */
    public void setId(UUID id) {
        if (this.id == null)
            this.id = id;
        else
            throw new IllegalStateException("ID has already been set.");
    }

}
