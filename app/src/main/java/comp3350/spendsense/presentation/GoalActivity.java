package comp3350.spendsense.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saving_goals);

        setupGoalList();
        setupUserAndGoalServices();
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
                1,
                "",
                10,
                100,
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
            if (goalService.deleteGoal(goalList.get(goalList.size() - 1).getGoalId())) {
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

