package comp3350.spendsense.presentation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.UUID;

import comp3350.spendsense.R;
import comp3350.spendsense.business.GoalService;
import comp3350.spendsense.business.IGoalService;
import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.objects.Transaction;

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
                String name = nameText.getText().toString().trim();
                double target = 0.00;
                double current = 0.00;

                String deadline = deadlineText.getText().toString().trim();;
                LocalDateTime date = LocalDateTime.now();

                try {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                    date = LocalDateTime.parse(deadline + " 00:00:00", formatter);
                } catch (DateTimeParseException e) {
                    added = false;
                }

                if(date.isBefore(LocalDateTime.now())){
                    added = false;
                }

                if(added && !targetText.getText().toString().trim().isEmpty() && !currentText.getText().toString().trim().isEmpty()){
                    target = Double.parseDouble(targetText.getText().toString().trim());
                    current = Double.parseDouble(currentText.getText().toString().trim());
                }else{
                    added = false;
                }

                if(added && target<=current){
                    added = false;
                }

                goalService = GoalService.getInstance();
                userService = UserService.getInstance();
                if (userService.isUserLoggedIn()) {
                    currentUserID = userService.getLoggedInUser().getId();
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
