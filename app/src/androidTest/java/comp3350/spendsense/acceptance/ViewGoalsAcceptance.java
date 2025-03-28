package comp3350.spendsense.acceptance;

import static androidx.test.espresso.Espresso.closeSoftKeyboard;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;

import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.runner.AndroidJUnit4;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import comp3350.spendsense.R;
import comp3350.spendsense.presentation.MainActivity;

@RunWith(AndroidJUnit4.class)
public class ViewGoalsAcceptance {
    @Rule
    public ActivityScenarioRule<MainActivity> activityRule = new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setUp() {
        // Enter credentials
        onView(ViewMatchers.withId(R.id.username_input)).perform(typeText("QuantumWanderer"));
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
    }
}