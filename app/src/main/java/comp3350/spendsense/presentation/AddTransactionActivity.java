package comp3350.spendsense.presentation;

import android.content.Intent;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import comp3350.spendsense.R;
import comp3350.spendsense.business.ITransactionService;
import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.business.TransactionService;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.Transaction;

public class AddTransactionActivity extends Activity{

    private ITransactionService transactionService;
    private IUserService userService;
    private int currentUserID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        // Initialize UI elements
        EditText catText = findViewById(R.id.getCategory);
        EditText amtText = findViewById(R.id.getAmount);
        EditText descText = findViewById(R.id.getDescription);
        Button submitButton = findViewById(R.id.buttonSubmit);

        // Initialize Spinner for selecting transaction type
        Spinner spinnerTransactionType = findViewById(R.id.spinnerTransactionType);
        String[] transactionTypes = {StringLiteralsPresentation.INCOME, StringLiteralsPresentation.EXPENSE};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, transactionTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTransactionType.setAdapter(adapter);
        spinnerTransactionType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedType = parent.getItemAtPosition(position).toString();
                Toast.makeText(AddTransactionActivity.this, StringLiteralsPresentation.SELECTED + selectedType, Toast.LENGTH_SHORT).show();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                Toast.makeText(AddTransactionActivity.this, StringLiteralsPresentation.NO_SELECTION, Toast.LENGTH_SHORT).show();
            }
        });

        // Set click listener for the submit button
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                transactionService = TransactionService.getInstance();
                userService = UserService.getInstance();

                // Check if a user is logged in and retrieve their ID
                try {
                    currentUserID = userService.getLoggedInUser().getId();
                } catch (IllegalStateException e) {
                    Toast.makeText(AddTransactionActivity.this, StringLiteralsPresentation.NO_USER, Toast.LENGTH_SHORT).show();
                }

                // Retrieve user input from fields
                String category = catText.getText().toString().trim();
                String amt = amtText.getText().toString().trim();
                String description = descText.getText().toString().trim();
                String t = spinnerTransactionType.getSelectedItem().toString();

                // Create a new transaction
                Transaction transaction = transactionService.getTransaction(currentUserID,category,amt,t,description);

                if (transaction != null) {
                    // Add transaction to service
                    transactionService.addTransaction(transaction);
                    Toast.makeText(AddTransactionActivity.this, StringLiteralsPresentation.TRANS_ADDED, Toast.LENGTH_SHORT).show();

                    if(transaction.getTransactionType().name().equals(StringLiteralsPresentation.INC)){
                        Intent intent = new Intent(AddTransactionActivity.this, TransactionActivity.class);
                        intent.putExtra(StringLiteralsPresentation.TRANSACTION, StringLiteralsPresentation.INCOME);
                        startActivity(intent);
                    }else {
                        Intent intent = new Intent(AddTransactionActivity.this, TransactionActivity.class);
                        intent.putExtra(StringLiteralsPresentation.TRANSACTION, StringLiteralsPresentation.EXPENSE);
                        startActivity(intent);
                    }
                } else {
                    Toast.makeText(AddTransactionActivity.this, StringLiteralsPresentation.TRANS_FAILED, Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}
