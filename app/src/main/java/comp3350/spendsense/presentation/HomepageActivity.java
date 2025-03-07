package comp3350.spendsense.presentation;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import comp3350.spendsense.R;

public class HomepageActivity extends AppCompatActivity {

    private Button transactionButton;
    private Button goalButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage);

        transactionButton = findViewById(R.id.transactionButton);
        goalButton = findViewById(R.id.goalButton);

        transactionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomepageActivity.this, TransactionActivity.class);
                startActivity(intent);
            }
        });

        goalButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomepageActivity.this, GoalActivity.class);
                startActivity(intent);
            }
        });
    }
}