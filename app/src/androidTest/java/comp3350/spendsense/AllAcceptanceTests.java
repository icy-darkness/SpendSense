package comp3350.spendsense;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.spendsense.acceptance.LoginAcceptance;
import comp3350.spendsense.acceptance.TransactionAcceptance;
import comp3350.spendsense.acceptance.GoalAcceptance;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        LoginAcceptance.class,
        TransactionAcceptance.class,
        GoalAcceptance.class
})

public class AllAcceptanceTests {
}
