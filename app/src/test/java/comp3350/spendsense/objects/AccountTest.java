package comp3350.spendsense.objects;
import org.junit.Test;
import comp3350.spendsense.objects.Account;
import static org.junit.Assert.*;

import java.time.LocalDateTime;
import java.util.UUID;

public class AccountTest {

    @Test
    public void testAccount(){
        Account account;

        System.out.println("\nStarting testAccount");

        account = new Account("PenguinNerf", "frostyBug67", 135.75, LocalDateTime.of(2021, 7, 12, 23, 17));
//        account.setId(UUID.fromString("9d9714bf-96b5-4371-986d-125f33769670"));
        assertNotNull(account);
//        assertTrue("9d9714bf-96b5-4371-986d-125f33769670".equals((account.getId()).toString()));
        assertTrue("PenguinNerf".equals(account.getUsername()));
        assertTrue("frostyBug67".equals(account.getPassword()));
        assertTrue(135.75 == account.getBalance());

        System.out.println("Finished testAccount");
    }

}
