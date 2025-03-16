package comp3350.spendsense.presentation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.time.LocalDateTime;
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
                boolean added = true;

                goalService = GoalService.getInstance();
                userService = UserService.getInstance();
                if (userService.isUserLoggedIn()) {
                    currentUserID = userService.getLoggedInUser().getId();
                }

                String name = nameText.getText().toString().trim();
                String targ = targetText.getText().toString().trim();
                String curr = currentText.getText().toString().trim();
                double target = 0.00;
                double current = 0.00;

                String deadline = deadlineText.getText().toString().trim();
                LocalDateTime date = goalService.convertDate(deadline);
                if(date == null || name.isEmpty()){
                    added = false;
                }

                if(added && !targ.isEmpty() && !curr.isEmpty()){
                    target = Double.parseDouble(targ);
                    current = Double.parseDouble(curr);
                    if(target <= current){
                        added = false;
                    }
                }else{
                    added = false;
                }

                if (added) {
                    Goal goal = new Goal(currentUserID, name, target, current, date);
                    goal.setId(UUID.randomUUID());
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
