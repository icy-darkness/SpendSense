package comp3350.spendsense.objects;

// Import Packages
import java.time.format.DateTimeFormatter;
import  java.time.LocalDateTime;

import comp3350.spendsense.business.configs.TimeConfig;

public class Account {
    private int id; //userID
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
    public int getId() { return id;}

    public LocalDateTime getCreatedAt() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(TimeConfig.DATE_FORMAT);
        String formattedDate = LocalDateTime.now().format(formatter);
        LocalDateTime created = LocalDateTime.parse(formattedDate, formatter);
        return created;
    }

    public void setID(int id){
        this.id = id;
    }
}
