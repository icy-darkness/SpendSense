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

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import comp3350.spendsense.R;
import comp3350.spendsense.presentation.MainActivity;

@RunWith(AndroidJUnit4.class)
public class GoalAcceptance {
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
    public void viewGoalsTest() {
        // Click savings from bottom nav bar
        onView(withId(R.id.nav_goals)).perform(click());

        // Confirm on goals screen
        onView(withId(R.id.recyclerViewGoals)).check(matches(isDisplayed()));

        // Tap the add goal button
        onView(withId(R.id.buttonAddGoal)).perform(click());

        // Fill in the form
        onView(withHint("Goal Name")).perform(typeText("Bahamas Trip"));
        onView(withHint("Target Amount")).perform(typeText("3500"));
        onView(withHint("Current Amount")).perform(typeText("100"));
        onView(withHint("Deadline (YYYY-MM-DD)")).perform(typeText("2025-12-12"));

        // Submit the goal
        onView(withId(R.id.buttonSubmitGoal)).perform(click());

        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}

        // Verify that the new goal appears
        onView(withText("Category: Bahamas Trip")).check(matches(isDisplayed()));
        onView(withText("Target: $3500.00")).check(matches(isDisplayed()));
        onView(withText("Amount: $100.00")).check(matches(isDisplayed()));

        // Click the goal.
        onView(withId(R.id.recyclerViewGoals))
                .perform(actionOnItemAtPosition(2, click()));

        // Click delete
        onView(withId(R.id.buttonDeleteGoal)).perform(click());

        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}

        // Verify that the transaction is gone
        onView(withId(R.id.recyclerViewGoals))
                .check(matches(not(hasDescendant(withText(containsString("Bahamas"))))));
    }
}