package comp3350.spendsense;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.spendsense.business.TransactionServiceMockito;
import comp3350.spendsense.business.UserServiceMockito;
import comp3350.spendsense.business.GoalServiceMockito;

import comp3350.spendsense.objects.AccountTest;
import comp3350.spendsense.objects.GoalTest;
import comp3350.spendsense.objects.TransactionTest;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        AccountTest.class,
        GoalTest.class,
        TransactionTest.class,
        TransactionServiceMockito.class,
        UserServiceMockito.class,
        GoalServiceMockito.class,
})

public class AllUnitTests {
}
