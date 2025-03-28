package comp3350.spendsense;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.spendsense.acceptance.AddTransactionAcceptance;
import comp3350.spendsense.acceptance.DeleteTransactionAcceptance;
import comp3350.spendsense.acceptance.LoginAcceptance;
import comp3350.spendsense.acceptance.ViewGoalsAcceptance;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        LoginAcceptance.class,
        AddTransactionAcceptance.class,
        DeleteTransactionAcceptance.class,
        ViewGoalsAcceptance.class
})

public class AllAcceptanceTests {
}
