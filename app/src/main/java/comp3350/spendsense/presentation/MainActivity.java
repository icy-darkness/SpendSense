package comp3350.spendsense.presentation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import comp3350.spendsense.R;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.LogInResult;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_login);  // Set the layout for this activity

        // Reference the EditText and Button from the layout
        EditText userNameText = findViewById(R.id.username_input);
        EditText passwordText = findViewById(R.id.password_input);
        Button loginButton = findViewById(R.id.login_btn);

        // Set an OnClickListener for the button
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Retrieve text from the EditText
                String username = userNameText.getText().toString();
                String password = passwordText.getText().toString();
                // Display it using a Toast to test
                UserService u = new UserService();
                LogInResult i = u.LogIn(username,password);
                Toast.makeText(MainActivity.this, "Input: " + username + " " + password + " " + i, Toast.LENGTH_SHORT).show();

                if(i == LogInResult.SUCCESS)
                {
                    Intent intent = new Intent(MainActivity.this, TransactionActivity.class);
                    startActivity(intent);
                }
            }
        });
    }
}


