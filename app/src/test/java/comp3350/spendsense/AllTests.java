package comp3350.spendsense;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.spendsense.business.TransactionServiceTest;
import comp3350.spendsense.business.UserServiceTest;
import comp3350.spendsense.objects.AccountTest;
import comp3350.spendsense.objects.BudgetTest;
import comp3350.spendsense.objects.GoalTest;
import comp3350.spendsense.objects.TransactionTest;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    AccountTest.class,
    BudgetTest.class,
    GoalTest.class,
    TransactionTest.class,
    TransactionServiceTest.class,
    UserServiceTest.class
})
public class AllTests
{

}
