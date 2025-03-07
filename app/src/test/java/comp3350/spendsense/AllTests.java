package comp3350.spendsense;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.spendsense.business.TransactionServiceTest;
import comp3350.spendsense.business.UserServiceTest;
import comp3350.spendsense.business.GoalServiceTest;
import comp3350.spendsense.integration.AccountIntegration;
import comp3350.spendsense.integration.GoalIntegration;
import comp3350.spendsense.integration.TransactionIntegration;
import comp3350.spendsense.objects.AccountTest;
import comp3350.spendsense.objects.GoalTest;
import comp3350.spendsense.objects.TransactionTest;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        AccountTest.class,
        GoalTest.class,
        TransactionTest.class,
        TransactionServiceTest.class,
        UserServiceTest.class,
        GoalServiceTest.class,
        TransactionIntegration.class,
        AccountIntegration.class,
        GoalIntegration.class
})
public class AllTests
{

}