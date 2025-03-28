package comp3350.spendsense.acceptance;

import static androidx.test.espresso.Espresso.closeSoftKeyboard;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.contrib.RecyclerViewActions.actionOnItemAtPosition;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.runner.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.Before;
import org.junit.runner.RunWith;
import static org.hamcrest.Matchers.*;

import comp3350.spendsense.R;
import comp3350.spendsense.presentation.MainActivity;


@RunWith(AndroidJUnit4.class)
public class DeleteTransactionAcceptance {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule = new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setUp() {

        // Log in
        onView(withId(R.id.username_input)).perform(typeText("QuantumWanderer"));
        onView(withId(R.id.password_input)).perform(typeText("quantumLeap42!"));
        closeSoftKeyboard();
        onView(withId(R.id.login_btn)).perform(click());

        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}

        // Add new transaction
        onView(withId(R.id.buttonAddTransaction)).perform(click());

        // Fill in the form
        onView(withHint("Category")).perform(typeText("Espresso Coffee"));
        onView(withHint("Amount")).perform(typeText("6.99"));
        onView(withHint("Description (Optional)")).perform(typeText("Latte at cafe"));

        // Submit
        onView(withId(R.id.buttonSubmit)).perform(click());

        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }

    @Test
    public void deleteTransactionTest() {
        // Click the last transaction (which should be the one just added)
        onView(withId(R.id.recyclerViewTransactions))
                .perform(actionOnItemAtPosition(1, click())); // assumes it's added to top

        // Click delete
        onView(withId(R.id.buttonDeleteTransaction)).perform(click());

        // Optionally, check that it's no longer visible
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        // You can also verify by count or by checking for absence of text like "Coffee"
        onView(withId(R.id.recyclerViewTransactions))
                .check(matches(not(hasDescendant(withText(containsString("Coffee"))))));
    }
}