package comp3350.spendsense.persistence.stubs;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.persistence.IAccountDatabase;

public class AccountStubDatabase implements IAccountDatabase {
    private List<Account> accounts;

    public AccountStubDatabase() {
        this.accounts = new ArrayList<>();

        // Adding 13 sample accounts with creative usernames
        accounts.add(new Account(UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"), "QuantumWanderer", "quantumLeap42!", 1350.75, LocalDateTime.of(2020, 2, 29, 23, 59)));
        accounts.add(new Account(UUID.fromString("9d9714bf-96b5-4371-986d-125f33769670"),"PixelPirate", "arrMatey99", 270.30, LocalDateTime.of(2024, 2, 8, 10, 30)));
        accounts.add(new Account(UUID.fromString("00da8a4a-3bab-4591-a5f0-8f644a6b8f7f"),"NeonSamurai", "bladeRunner2049", 980.00, LocalDateTime.of(2023, 12, 25, 18, 45)));
        accounts.add(new Account(UUID.fromString("aace1dbe-6dd1-4b6d-a7d8-28918a4006f2"),"EchoPhantom", "whisperInTheVoid", 1250.45, LocalDateTime.of(2025, 1, 1, 0, 0)));
        accounts.add(new Account(UUID.fromString("1c96a14f-3991-4a31-8717-309f888efee9"),"CodeAlchemist", "compileMagic!", 875.20,  LocalDateTime.of(2022, 7, 20, 14, 55)));
        accounts.add(new Account(UUID.fromString("6d2edab4-2b46-425e-a002-7026b29ee011"),"CyberNomad", "glitchHacker007", 555.55, LocalDateTime.of(2023, 10, 26, 1, 21)));
        accounts.add(new Account(UUID.fromString("e31b8a40-b909-4a87-9ea2-d17069046d6e"),"MoonlightSentinel", "lunarGuardian", 720.88, LocalDateTime.of(2021, 6, 15, 8, 15)));
        accounts.add(new Account(UUID.fromString("37923b5a-f634-4149-887f-fc02ed7bea28"),"CelestialVoyager", "cosmicDrift22", 365.40, LocalDateTime.of(2024, 2, 29, 23, 59)));
        accounts.add(new Account(UUID.fromString("8e016149-39f0-43f9-a2de-4346271ad4af"),"ShadowCipher", "decodeTheDark", 1600.70, LocalDateTime.of(2022, 9, 30, 19, 0)));
        accounts.add(new Account(UUID.fromString("a515d2ad-10fd-4dce-8e4f-a4444b402f04"),"PhoenixReborn", "riseFromAshes!", 999.99, LocalDateTime.of(2021, 3, 14, 15, 9)));
        accounts.add(new Account(UUID.fromString("551f59e0-bfae-450a-b8a3-998086eee033"),"StormRider", "tempestFury77", 890.60, LocalDateTime.of(2020, 7, 20, 20, 17)));
        accounts.add(new Account(UUID.fromString("6141d5cc-0642-4e85-b09c-ef6c3475353e"),"HorizonSeeker", "endlessExpanse", 200.15, LocalDateTime.of(2023, 8, 19, 12, 0)));
        accounts.add(new Account(UUID.fromString("9cee089f-e7f2-4a46-9a1a-590510d88e94"),"AstralPioneer", "galaxyQuest42", 5200.00, LocalDateTime.of(2022, 5, 5, 5, 5)));
    }
    @Override
    public List<Account> getAllAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    @Override
    public Account insertAccount(Account newAcc) {
        accounts.add(newAcc);
        return newAcc;
    }

    @Override
    public Account updateAccount(Account acc) {
        int index;

        index = accounts.indexOf(acc);
        if (index >= 0)
        {
            accounts.set(index, acc);
        }
        return acc;
    }

    @Override
    public void deleteAccount(Account acc) {
        int index;

        index = accounts.indexOf(acc);
        if (index >= 0) {
            accounts.remove(index);
        }
    }
}
