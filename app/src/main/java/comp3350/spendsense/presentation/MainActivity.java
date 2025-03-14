package comp3350.spendsense.presentation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

import comp3350.spendsense.R;
import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.enums.LogInResult;
import comp3350.spendsense.application.Main;


public class MainActivity extends Activity {
    // Handles user authentication
    private IUserService userService;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_login); // Set the layout for this activity

        copyDatabaseToDevice();

        // Reference the EditText and Button from the layout
        EditText userNameText = findViewById(R.id.username_input);
        EditText passwordText = findViewById(R.id.password_input);
        Button loginButton = findViewById(R.id.login_btn);
        Button createAccountButton = findViewById(R.id.create_account_btn);


        // Initialize UserService with a stub database via DI
        userService = UserService.getInstance();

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
                        Toast.makeText(MainActivity.this, StringLiteralsPresentation.LOGIN_SUCCESS, Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(MainActivity.this, TransactionActivity.class);
                        intent.putExtra(StringLiteralsPresentation.TRANSACTION, StringLiteralsPresentation.INCOME);
                        startActivity(intent);
                        break;
                    case ACC_NOT_FOUND:
                        Toast.makeText(MainActivity.this, StringLiteralsPresentation.NO_ACCOUNT, Toast.LENGTH_SHORT).show();
                        break;
                    case WRONG_PASSWORD:
                        Toast.makeText(MainActivity.this, StringLiteralsPresentation.INCORRECT_PASSWORD, Toast.LENGTH_SHORT).show();
                        break;
                }
            }
        });

        createAccountButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Retrieve the username and password from EditText
                String username = userNameText.getText().toString().trim();
                String password = passwordText.getText().toString().trim();

                // Check if the password is at least 8 characters long
                if (password.length() < 8) {
                    Toast.makeText(MainActivity.this, StringLiteralsPresentation.PASSWORD_LENGTH, Toast.LENGTH_SHORT).show();
                    return;
                }

                // Check if the username already exists
                if (userService.doesUserExist(username)) {
                    Toast.makeText(MainActivity.this, StringLiteralsPresentation.USER_EXISTS, Toast.LENGTH_SHORT).show();
                    return;
                }

                // Attempt to create the user via calling UserService
                boolean accountCreated = userService.createUser(username, password);

                // Handle account creation result
                if (accountCreated) {
                    Toast.makeText(MainActivity.this, StringLiteralsPresentation.ACCOUNT_SUCCESS, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, StringLiteralsPresentation.ACCOUNT_FAIL, Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    /**
     * Copies the database to the device
     */
    private void copyDatabaseToDevice() {
        final String DB_PATH = StringLiteralsPresentation.DB_PATH;

        String[] assetNames;
        Context context = getApplicationContext();
        File dataDirectory = context.getDir(DB_PATH, Context.MODE_PRIVATE);
        AssetManager assetManager = getAssets();

        try {

            assetNames = assetManager.list(DB_PATH);
            for (int i = 0; i < assetNames.length; i++) {
                assetNames[i] = DB_PATH + StringLiteralsPresentation.FORWARD_SLASH + assetNames[i];
            }

            copyAssetsToDirectory(assetNames, dataDirectory);

            Main.setDBPathName(dataDirectory.toString() + StringLiteralsPresentation.FORWARD_SLASH + Main.getDBPathName());

        } catch (final IOException ioe) {
            System.out.println(StringLiteralsPresentation.ASSETS_FAIL);
        }
    }

    /**
     * Copies the files in the asset to directory
     */
    public void copyAssetsToDirectory(String[] assets, File directory) throws IOException {
        AssetManager assetManager = getAssets();

        for (String asset : assets) {
            String[] components = asset.split(StringLiteralsPresentation.FORWARD_SLASH);
            String copyPath = directory.toString() + StringLiteralsPresentation.FORWARD_SLASH + components[components.length - 1];

            char[] buffer = new char[1024];
            int count;

            File outFile = new File(copyPath);

            if (!outFile.exists()) {
                InputStreamReader in = new InputStreamReader(assetManager.open(asset));
                FileWriter out = new FileWriter(outFile);

                count = in.read(buffer);
                while (count != -1) {
                    out.write(buffer, 0, count);
                    count = in.read(buffer);
                }

                out.close();
                in.close();
            }
        }
    }
}
