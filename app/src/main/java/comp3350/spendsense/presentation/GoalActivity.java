package comp3350.spendsense.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.R;
import comp3350.spendsense.business.IGoalService;
import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.business.GoalService;
import comp3350.spendsense.business.UserService;
//import comp3350.spendsense.objects.GoalType;
import comp3350.spendsense.objects.Goal;

public class GoalActivity extends AppCompatActivity {

    protected BottomNavigationView bottomNavigationView;
    private RecyclerView recyclerView;
    private GoalAdapter goalAdapter;
    private IGoalService goalService;
    private IUserService userService;
    private UUID currentUserID;
    private ImageButton homeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saving_goals);


        setupGoalList();
        setupUserAndGoalServices();
        setUpHomeButton();

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNav);
        bottomNavigationView.setSelectedItemId(R.id.nav_goals); // Highlights the Goals tab

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_income) {
                // Navigate to the Income/Transactions page
                startActivity(new Intent(GoalActivity.this, TransactionActivity.class));
                return true;
            } else if (itemId == R.id.nav_expense) {
                // Navigate to the Expense page if available (or handle accordingly)
                startActivity(new Intent(GoalActivity.this, TransactionActivity.class));
                return true;
            } else if (itemId == R.id.nav_goals) {
                // You are already in the Goals tab; you can refresh if needed
                return true;
            } else {
                return false;
            }
        });
    }
    private void setUpHomeButton() {
        homeButton = findViewById(R.id.homeButton);

        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an Intent to start the MainActivity (assuming it's your homepage)
                Intent intent = new Intent(GoalActivity.this, HomepageActivity.class);

                // Clear the back stack and start the activity as a new task
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);

            }
        });
    }


    private void setupBottomNavigation() {
        bottomNavigationView = findViewById(R.id.bottomNav);
        bottomNavigationView.setSelectedItemId(R.id.nav_goals);  // Ensure this ID matches your menu item
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_income) {
                startActivity(new Intent(GoalActivity.this, TransactionActivity.class));
                return true;
            } else if (itemId == R.id.nav_expense) {
                // If you have an expense page, navigate to it here
                startActivity(new Intent(GoalActivity.this, TransactionActivity.class));
                return true;
            } else if (itemId == R.id.nav_goals) {
                // Already on Goals, do nothing or refresh if needed
                return true;
            } else {
                return false;
            }
        });

    }

    private void setupGoalList() {
        recyclerView = findViewById(R.id.recyclerViewGoals);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize buttons
        Button addGoalButton = findViewById(R.id.buttonAddGoal);
        Button deleteGoalButton = findViewById(R.id.buttonDeleteGoal);

        // Initialize stub database and fetch Goals
        userService = UserService.getInstance();
        goalService = GoalService.getInstance();
        addGoalButton.setOnClickListener(v -> addNewGoal());
        deleteGoalButton.setOnClickListener(v -> deleteNewGoal());
    }

    private void setupUserAndGoalServices() {
        userService = UserService.getInstance();
        goalService = GoalService.getInstance();

        if (userService.isUserLoggedIn()) {
            currentUserID = userService.getLoggedInUser().getId();
            allGoalList();
        } else {
            Toast.makeText(this, "No user logged in!", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void allGoalList() {
        List<Goal> goalList = goalService.getAccountGoals(currentUserID);
        goalAdapter = new GoalAdapter(goalList);
        recyclerView.setAdapter(goalAdapter);
    }


    /**
     * Creates and adds a new Goal to the user's account.
     * Displays a success or failure message based on the operation result.
     */
    private void addNewGoal() {
        Goal newGoal = new Goal(
                currentUserID,
                "Sample Goal",
                100,
                10,
                LocalDateTime.now()
        );
        newGoal.setId(UUID.randomUUID());

        if (goalService.addGoal(newGoal)) {
            Toast.makeText(this, "Goal Added!", Toast.LENGTH_SHORT).show();
            allGoalList();
        } else {
            Toast.makeText(this, "Failed to add Goal!", Toast.LENGTH_SHORT).show();
        }
    }


    /**
     * Deletes the most recent Goal from the user's account.
     * Displays a success or failure message based on the operation result.
     */
    private void deleteNewGoal() {
        List<Goal> goalList = goalService.getAccountGoals(currentUserID);

        if (!goalList.isEmpty()) {
            if (goalService.deleteGoal(goalList.get(goalList.size() - 1).getGoalID())) {
                Toast.makeText(this, "Goal Deleted!", Toast.LENGTH_SHORT).show();
                allGoalList();
            } else {
                Toast.makeText(this, "Failed to delete Goal!", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "No Goals to delete.", Toast.LENGTH_SHORT).show();
        }
    }
}

