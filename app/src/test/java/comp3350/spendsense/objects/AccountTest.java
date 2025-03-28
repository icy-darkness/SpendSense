package comp3350.spendsense.objects;
import org.junit.Test;
import static org.junit.Assert.*;

import java.time.LocalDateTime;


public class AccountTest {

    @Test
    public void testAccount(){
        Account account;

        System.out.println("\nStarting testAccount");

        account = new Account("PenguinNerf", "frostyBug67", 135.75, LocalDateTime.of(2021, 7, 12, 23, 17));
        assertNotNull(account);

        account.setID(100);
        assertEquals(100, account.getId());

        assertTrue("PenguinNerf".equals(account.getUsername()));
        assertTrue("frostyBug67".equals(account.getPassword()));
        assertTrue(135.75 == account.getBalance());

        System.out.println("Finished testAccount");
    }


}
