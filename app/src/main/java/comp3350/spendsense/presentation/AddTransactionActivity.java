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

import java.time.LocalDateTime;
import java.util.UUID;

import comp3350.spendsense.R;
import comp3350.spendsense.business.ITransactionService;
import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.business.TransactionService;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.enums.TransactionType;

public class AddTransactionActivity extends Activity{

    private ITransactionService transactionService;
    private IUserService userService;
    private UUID currentUserID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        EditText catText = findViewById(R.id.getCategory);
        EditText amtText = findViewById(R.id.getAmount);
        EditText descText = findViewById(R.id.getDescription);
        Button submitButton = findViewById(R.id.buttonSubmit);

        // Initialize Spinner
        Spinner spinnerTransactionType = findViewById(R.id.spinnerTransactionType);
        String[] transactionTypes = {"Income", "Expense"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, transactionTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTransactionType.setAdapter(adapter);
        spinnerTransactionType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedType = parent.getItemAtPosition(position).toString();
                Toast.makeText(AddTransactionActivity.this, "Selected: " + selectedType, Toast.LENGTH_SHORT).show();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Optional: Handle case where nothing is selected
            }
        });

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean added = true;

                String category = catText.getText().toString().trim();
                String amt = amtText.getText().toString().trim();
                double amount = 0.00;
                if(!amt.isEmpty() && !category.isEmpty()){
                    amount = Double.parseDouble(amt);
                }else{
                    added = false;
                }
                String description = descText.getText().toString().trim();
                LocalDateTime time = LocalDateTime.now();

                String t = spinnerTransactionType.getSelectedItem().toString();
                TransactionType type;
                if(t.equals(StringLiteralsPresentation.INCOME)){
                    type = TransactionType.INCOME;
                }else{
                    type = TransactionType.EXPENSE;
                }

                transactionService = TransactionService.getInstance();
                userService = UserService.getInstance();
                if (userService.isUserLoggedIn()) {
                    currentUserID = userService.getLoggedInUser().getId();
                }


                if (added) {
                    Transaction transaction = new Transaction(currentUserID, category, amount, type, time, description);
                    transaction.setId(UUID.randomUUID());
                    transactionService.addTransaction(transaction);
                    Toast.makeText(AddTransactionActivity.this, "Transaction added!", Toast.LENGTH_SHORT).show();
                    if(type.name().equals(StringLiteralsPresentation.INC)){
                        Intent intent = new Intent(AddTransactionActivity.this, TransactionActivity.class);
                        intent.putExtra(StringLiteralsPresentation.TRANSACTION, StringLiteralsPresentation.INCOME);
                        startActivity(intent);
                    }else {
                        Intent intent = new Intent(AddTransactionActivity.this, TransactionActivity.class);
                        intent.putExtra(StringLiteralsPresentation.TRANSACTION, StringLiteralsPresentation.EXPENSE);
                        startActivity(intent);
                    }
                } else {
                    Toast.makeText(AddTransactionActivity.this, "Failed to add transaction!", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}
