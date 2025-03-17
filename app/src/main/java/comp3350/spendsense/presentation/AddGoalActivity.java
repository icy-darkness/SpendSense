package comp3350.spendsense.presentation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.UUID;

import comp3350.spendsense.R;
import comp3350.spendsense.business.GoalService;
import comp3350.spendsense.business.IGoalService;
import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.Goal;

public class AddGoalActivity extends Activity {
    private IGoalService goalService;
    private IUserService userService;
    private UUID currentUserID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_goal);

        EditText nameText = findViewById(R.id.getGoalName);
        EditText targetText = findViewById(R.id.getTargetAmount);
        EditText currentText = findViewById(R.id.getCurrentAmount);
        EditText deadlineText = findViewById(R.id.getDeadline);
        Button submitButton = findViewById(R.id.buttonSubmitGoal);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goalService = GoalService.getInstance();
                userService = UserService.getInstance();

                if (userService.isUserLoggedIn()) {
                    currentUserID = userService.getLoggedInUser().getId();
                }

                String name = nameText.getText().toString().trim();
                String targ = targetText.getText().toString().trim();
                String curr = currentText.getText().toString().trim();
                String deadline = deadlineText.getText().toString().trim();

                Goal goal = goalService.getGoal(currentUserID, name, targ, curr, deadline);
                if (goal != null) {
                    goalService.addGoal(goal);

                    Toast.makeText(AddGoalActivity.this, "Goal Added!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(AddGoalActivity.this, GoalActivity.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(AddGoalActivity.this, "Failed to add Goal!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
