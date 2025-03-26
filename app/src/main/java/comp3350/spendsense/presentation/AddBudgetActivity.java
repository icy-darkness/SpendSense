package comp3350.spendsense.presentation;

import android.app.Activity;
import android.content.Intent;
import android.nfc.FormatException;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import comp3350.spendsense.R;
import comp3350.spendsense.business.BudgetService;
import comp3350.spendsense.business.IBudgetService;
import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.Budget;

public class AddBudgetActivity extends Activity {
    private IBudgetService budgetService;
    private IUserService userService;
    private UUID currentUserID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_budget);

        // Initialize UI elements
        EditText categoryText = findViewById(R.id.getCategory);
        EditText amountText = findViewById(R.id.getAmount);
        EditText startDateText = findViewById(R.id.getStartDate);
        EditText endDateText = findViewById(R.id.getEndDate);
        Button submitButton = findViewById(R.id.buttonSubmitBudget);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                budgetService = BudgetService.getInstance();
                userService = UserService.getInstance();

                // Get logged in user
                if (userService.isUserLoggedIn()) {
                    currentUserID = userService.getLoggedInUser().getId();
                }

                // Get input values
                String category = categoryText.getText().toString().trim();
                String amountStr = amountText.getText().toString().trim();
                String startDateStr = startDateText.getText().toString().trim();
                String endDateStr = endDateText.getText().toString().trim();

                // Parse numerical values
                double amount = Double.parseDouble(amountStr);

                // Parse dates - adjust format pattern as needed
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate startDateLD = LocalDate.parse(startDateStr, formatter);
                LocalDate endDateLD = LocalDate.parse(endDateStr, formatter);

                // Convert LocalDate to LocalDateTime (at the start of the day)
                LocalDateTime startDate = startDateLD.atStartOfDay();
                LocalDateTime endDate = endDateLD.atStartOfDay();

                // Create Budget object
                Budget budget = budgetService.getBudget(currentUserID, category, amountStr, startDateStr, endDateStr);

                if (budget != null) {
                    budgetService.addBudget(budget);
                    Toast.makeText(AddBudgetActivity.this,
                            StringLiteralsPresentation.BUDGET_ADDED,
                            Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(AddBudgetActivity.this, BudgetActivity.class));
                } else {
                    Toast.makeText(AddBudgetActivity.this,
                            StringLiteralsPresentation.BUDGET_FAILED,
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
