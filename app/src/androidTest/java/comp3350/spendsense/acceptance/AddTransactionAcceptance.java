package comp3350.spendsense.acceptance;

import static androidx.test.espresso.Espresso.closeSoftKeyboard;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.contrib.RecyclerViewActions.actionOnItemAtPosition;
import static androidx.test.espresso.matcher.ViewMatchers.withHint;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.runner.AndroidJUnit4;

import org.junit.After;
import org.junit.Rule;
import org.junit.Test;
import org.junit.Before;
import org.junit.runner.RunWith;

import comp3350.spendsense.R;
import comp3350.spendsense.presentation.MainActivity;

@RunWith(AndroidJUnit4.class)
public class AddTransactionAcceptance {
    @Rule
    public ActivityScenarioRule<MainActivity> activityRule = new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setUp() {
        ApplicationProvider.getApplicationContext()
                .deleteDatabase("SpendSense");

        activityRule = new ActivityScenarioRule<>(MainActivity.class);

        // Log in first
        onView(withId(R.id.username_input)).perform(typeText("QuantumWanderer"));
        onView(withId(R.id.password_input)).perform(typeText("quantumLeap42!"));
        closeSoftKeyboard();
        onView(withId(R.id.login_btn)).perform(click());

        // Wait for TransactionActivity to load
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }

    @Test
    public void addTransactionTest() {
        // Tap the add transaction button
        onView(withId(R.id.buttonAddTransaction)).perform(click());

        // Fill in the form
        onView(withHint("Category")).perform(typeText("Espresso Coffee"));
        onView(withHint("Amount")).perform(typeText("6.99"));
        onView(withHint("Description (Optional)")).perform(typeText("Latte at cafe"));

        // Submit the transaction
        onView(withId(R.id.buttonSubmit)).perform(click());

        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}

        // Verify that the new transaction appears
        onView(withText("Category: Espresso Coffee")).check(matches(isDisplayed()));
        onView(withText("Amount: $6.99")).check(matches(isDisplayed()));
        onView(withText("Description: Latte at cafe")).check(matches(isDisplayed()));
    }

    @After
    public void tearDown() {
        // Click transaction
        onView(withId(R.id.recyclerViewTransactions))
                .perform(actionOnItemAtPosition(1, click()));

        // Click delete
        onView(withId(R.id.buttonDeleteTransaction)).perform(click());
    }
}
