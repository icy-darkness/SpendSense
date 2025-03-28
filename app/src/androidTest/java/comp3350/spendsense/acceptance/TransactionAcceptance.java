package comp3350.spendsense.acceptance;

import static androidx.test.espresso.Espresso.closeSoftKeyboard;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.contrib.RecyclerViewActions.actionOnItemAtPosition;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.withHint;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.runner.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.Before;
import org.junit.runner.RunWith;

import comp3350.spendsense.R;
import comp3350.spendsense.presentation.MainActivity;
import static androidx.test.espresso.Espresso.onData;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.is;

@RunWith(AndroidJUnit4.class)
public class TransactionAcceptance {
    @Rule
    public ActivityScenarioRule<MainActivity> activityRule = new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setUp() {
        // Log in first
        onView(withId(R.id.username_input)).perform(typeText("QuantumWanderer"));
        onView(withId(R.id.password_input)).perform(typeText("quantumLeap42!"));
        closeSoftKeyboard();

        // Click login
        onView(withId(R.id.login_btn)).perform(click());
    }

    @Test
    public void addDeleteTransactionTest() {
        // Tap the add transaction button
        onView(withId(R.id.buttonAddTransaction)).perform(click());

        // Fill in the form
        onView(withHint("Category")).perform(typeText("Espresso Coffee"));
        onView(withHint("Amount")).perform(typeText("6.99"));
        onView(withId(R.id.spinnerTransactionType)).perform(click());
        onData(allOf(is(instanceOf(String.class)), is("Expense"))).perform(click());
        onView(withHint("Description (Optional)")).perform(typeText("Latte at cafe"));

        // Submit the transaction
        onView(withId(R.id.buttonSubmit)).perform(click());

        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}

        // Verify that the new transaction appears
        onView(withText("Category: Espresso Coffee")).check(matches(isDisplayed()));
        onView(withText("Amount: $6.99")).check(matches(isDisplayed()));
        onView(withText("Description: Latte at cafe")).check(matches(isDisplayed()));

        // Click transaction
        onView(withId(R.id.recyclerViewTransactions))
                .perform(actionOnItemAtPosition(2, click()));

        // Click delete
        onView(withId(R.id.buttonDeleteTransaction)).perform(click());

        // Wait for transaction to show up
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}

        onView(withId(R.id.recyclerViewTransactions))
                .check(matches(not(hasDescendant(withText(containsString("Coffee"))))));
    }
}
