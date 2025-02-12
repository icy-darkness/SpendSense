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
import comp3350.spendsense.persistence.stubs.AccountStubDatabase;

public class MainActivity extends Activity {
    // Handles user authentication
    private UserService userService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_login); // Set the layout for this activity

        // Reference the EditText and Button from the layout
        EditText userNameText = findViewById(R.id.username_input);
        EditText passwordText = findViewById(R.id.password_input);
        Button loginButton = findViewById(R.id.login_btn);

        // Initialize UserService with a stub database via DI
        userService = UserService.getInstance(new AccountStubDatabase());

        // Set an OnClickListener for the button
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Retrieve text from the EditText
                String username = userNameText.getText().toString().trim();
                String password = passwordText.getText().toString().trim();

                // Attempt to login via calling UserService
                LogInResult loginResult = userService.logIn(username, password);

                // Handle login result and tell the user the outcome
                switch (loginResult) {
                    case SUCCESS:
                        Toast.makeText(MainActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(MainActivity.this, TransactionActivity.class);
                        startActivity(intent);
                        break;
                    case ACC_NOT_FOUND:
                        Toast.makeText(MainActivity.this, "No account found with that username.", Toast.LENGTH_SHORT).show();
                        break;
                    case WRONG_PASSWORD:
                        Toast.makeText(MainActivity.this, "Password is incorrect, try again.", Toast.LENGTH_SHORT).show();
                        break;
                }
            }
        });
    }
}
