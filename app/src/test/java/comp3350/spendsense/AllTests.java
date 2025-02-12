package comp3350.spendsense;
import junit.framework.Test;
import junit.framework.TestSuite;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.spendsense.objects.AccountTest;
import comp3350.spendsense.objects.BudgetTest;
import comp3350.spendsense.objects.GoalTest;
import comp3350.spendsense.objects.TransactionTest;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    AccountTest.class,
    BudgetTest.class,
    GoalTest.class,
    TransactionTest.class
})
public class AllTests
{

}
