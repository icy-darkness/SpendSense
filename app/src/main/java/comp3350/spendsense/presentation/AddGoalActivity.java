package comp3350.spendsense.presentation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import comp3350.spendsense.R;
import comp3350.spendsense.business.GoalService;
import comp3350.spendsense.business.IGoalService;
import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.Goal;

public class AddGoalActivity extends Activity {
    private IGoalService goalService;
    private IUserService userService;
    private int currentUserID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_goal);

        // Initialize UI elements
        EditText nameText = findViewById(R.id.getGoalName);
        EditText targetText = findViewById(R.id.getTargetAmount);
        EditText currentText = findViewById(R.id.getCurrentAmount);
        EditText deadlineText = findViewById(R.id.getDeadline);
        Button submitButton = findViewById(R.id.buttonSubmitGoal);

        // Set click listener for the submit button
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goalService = GoalService.getInstance();
                userService = UserService.getInstance();

                // Check if a user is logged in and retrieve their ID
                try {
                    currentUserID = userService.getLoggedInUser().getId();
                } catch (IllegalStateException e) {
                    Toast.makeText(AddGoalActivity.this, StringLiteralsPresentation.NO_USER, Toast.LENGTH_SHORT).show();
                }

                // Retrieve user input from fields
                String name = nameText.getText().toString().trim();
                String targ = targetText.getText().toString().trim();
                String curr = currentText.getText().toString().trim();
                String deadline = deadlineText.getText().toString().trim();

                // Create a new goal
                Goal goal = goalService.getGoal(currentUserID, name, targ, curr, deadline);

                if (goal != null) {
                    // Add goal to service
                    goalService.addGoal(goal);

                    Toast.makeText(AddGoalActivity.this, StringLiteralsPresentation.GOAL_ADDED, Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(AddGoalActivity.this, GoalActivity.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(AddGoalActivity.this, StringLiteralsPresentation.GOAL_FAILED, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
