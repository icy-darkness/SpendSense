package comp3350.spendsense.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;
import java.util.UUID;

import comp3350.spendsense.R;
import comp3350.spendsense.business.IGoalService;
import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.business.GoalService;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.Goal;

public class GoalActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private GoalAdapter goalAdapter;
    private IGoalService goalService;
    private IUserService userService;
    private UUID currentUserID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saving_goals);


        setupGoalList();
        setupUserAndGoalServices();

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNav);
        bottomNavigationView.setSelectedItemId(R.id.nav_goals); // Highlights the Goals tab

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_income) {
                // Navigate to the Income/Transactions page
                Intent intent = new Intent(GoalActivity.this, TransactionActivity.class);
                intent.putExtra(StringLiteralsPresentation.TRANSACTION, StringLiteralsPresentation.INCOME);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_expense) {
                // Navigate to the Expense page if available (or handle accordingly)
                Intent intent = new Intent(GoalActivity.this, TransactionActivity.class);
                intent.putExtra(StringLiteralsPresentation.TRANSACTION, StringLiteralsPresentation.EXPENSE);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_goals) {
                // You are already in the Goals tab; you can refresh if needed
                return true;
            } else if (itemId == R.id.nav_budgets) {
                Intent intent = new Intent(GoalActivity.this, BudgetActivity.class);
                startActivity(intent);
                return true;
            } else {
                return false;
            }
        });
    }


    /**
     * Sets up the layout for the page
     */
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

    /**
     * Sets up services needed for goals and users
     */
    private void setupUserAndGoalServices() {
        userService = UserService.getInstance();
        goalService = GoalService.getInstance();

        if (userService.isUserLoggedIn()) {
            currentUserID = userService.getLoggedInUser().getId();
            allGoalList();
        } else {
            Toast.makeText(this, StringLiteralsPresentation.NO_USER, Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    /**
     * Shows all the goals of the current user
     */
    private void allGoalList() {
        List<Goal> goalList = goalService.getAccountGoals(currentUserID);
        goalAdapter = new GoalAdapter(goalList);


        //-------------------------------------------------------
//                goal -> {
//            // Handle item click
//            Toast.makeText(this, StringLiteralsPresentation.SELECTED + goal.getName(), Toast.LENGTH_SHORT).show();
//        });
        recyclerView.setAdapter(goalAdapter);
    }


    /**
     * Creates and adds a new Goal to the user's account.
     * Displays a success or failure message based on the operation result.
     */
    private void addNewGoal() {
        Intent intent = new Intent(GoalActivity.this, AddGoalActivity.class);
        startActivity(intent);
    }


    /**
     * Deletes the most recent Goal from the user's account.
     * Displays a success or failure message based on the operation result.
     */
    private void deleteNewGoal() {
        Goal selectedGoal = goalAdapter.getSelectedGoal();
        if (selectedGoal != null) {
            Toast.makeText(this, StringLiteralsPresentation.SELECTED + selectedGoal.getName(), Toast.LENGTH_SHORT).show();
            if (goalService.deleteGoal(selectedGoal.getGoalID())) {
                Toast.makeText(this, StringLiteralsPresentation.GOAL_DELETED, Toast.LENGTH_SHORT).show();
                allGoalList();
            } else {
                Toast.makeText(this, StringLiteralsPresentation.GOAL_DELETE_FAILED, Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, StringLiteralsPresentation.NO_GOAL_SELECTED, Toast.LENGTH_SHORT).show();
        }
    }
}
