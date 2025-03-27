package comp3350.spendsense;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.spendsense.integration.AccountIntegration;
import comp3350.spendsense.integration.GoalIntegration;
import comp3350.spendsense.integration.TransactionIntegration;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        TransactionIntegration.class,
        AccountIntegration.class,
        GoalIntegration.class
})

public class AllIntegrationTests {
}
