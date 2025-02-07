package comp3350.spendsense.objects;

import java.util.UUID;

public class Account {
    private final UUID id;
    private String username;
    private String password;
    private final long createdAt;
    private double balance;

    public Account(String username, String password, double balance){
        this.id = UUID.randomUUID();
        this.username = username;
        this.password = password;
        this.createdAt = System.currentTimeMillis();
        this.balance = balance;
    }
}
