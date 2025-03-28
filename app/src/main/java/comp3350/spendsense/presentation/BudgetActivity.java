package comp3350.spendsense.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;

import comp3350.spendsense.R;
import comp3350.spendsense.business.BudgetService;
import comp3350.spendsense.business.IBudgetService;
import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.Budget;

public class BudgetActivity extends AppCompatActivity {
    protected BottomNavigationView bottomNavigationView;
    private RecyclerView recyclerView;
    private BudgetAdapter budgetAdapter;
    private IBudgetService budgetService;
    private IUserService userService;
    private int currentUserID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_budget_list);

        setupBudgetList();
        setupUserAndBudgetServices();

        bottomNavigationView = findViewById(R.id.bottomNav);
        bottomNavigationView.setSelectedItemId(R.id.nav_budget); // Highlights the Budget tab

        bottomNavigationView.setOnItemSelectedListener(item -> {
            boolean result = false;
            int itemId = item.getItemId();
            if (itemId == R.id.nav_income) {
                // Navigate to the Income/Transactions page
                Intent intent = new Intent(BudgetActivity.this, TransactionActivity.class);
                intent.putExtra(StringLiteralsPresentation.TRANSACTION, StringLiteralsPresentation.INCOME);
                startActivity(intent);
                result = true;
            } else if (itemId == R.id.nav_expense) {
                // Navigate to the Expense page if available (or handle accordingly)
                Intent intent = new Intent(BudgetActivity.this, TransactionActivity.class);
                intent.putExtra(StringLiteralsPresentation.TRANSACTION, StringLiteralsPresentation.EXPENSE);
                startActivity(intent);
                result = true;
            } else if (itemId == R.id.nav_goals) {
                Intent intent = new Intent(BudgetActivity.this, GoalActivity.class);
                startActivity(intent);
                result = true;
            } else if(itemId == R.id.nav_budget) {
                //already here
                result = true;
            }
            return result;
        });
    }


    private void setupBudgetList() {
        recyclerView = findViewById(R.id.recyclerViewBudgets);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Button addBudgetButton = findViewById(R.id.buttonAddBudget);
        Button deleteBudgetButton = findViewById(R.id.buttonDeleteBudget);

        userService = UserService.getInstance();
        budgetService = BudgetService.getInstance();
        addBudgetButton.setOnClickListener(v -> addNewBudget());
        deleteBudgetButton.setOnClickListener(v -> deleteBudget());
    }

    private void setupUserAndBudgetServices() {
        userService = UserService.getInstance();
        budgetService = BudgetService.getInstance();

        if (userService.isUserLoggedIn()) {
            currentUserID = userService.getLoggedInUser().getId();
            loadAllBudgets();
        } else {
            Toast.makeText(this, "No user logged in!", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void loadAllBudgets() {
        //This is the original list
        List<Budget> budgets = budgetService.getAccountBudgets(currentUserID);

        //We update the list to get all the remaining amount values
        boolean updated = budgetService.updateRemaining(budgets);

        if(updated) // if it happens
        {
            // then the budgets list will become a list that includes remaining amount
            budgets = budgetService.getAccountBudgets(currentUserID);
        }
        else {
            Toast.makeText(this, "Not able to update list to add remaining", Toast.LENGTH_SHORT).show();
        }

        //then the list gets updated
        budgetAdapter = new BudgetAdapter(budgets, budget -> {
            // Handle item click
            Toast.makeText(this, StringLiteralsPresentation.SELECTED, Toast.LENGTH_SHORT).show();
        });
        recyclerView.setAdapter(budgetAdapter);
    }

    private void addNewBudget() {
        Intent intent = new Intent(BudgetActivity.this, AddBudgetActivity.class);
        startActivity(intent);
    }

    private void deleteBudget() {
        Budget selectedBudget = budgetAdapter.getSelectedBudget();
        if (selectedBudget != null) {
            Toast.makeText(this, StringLiteralsPresentation.SELECTED + selectedBudget.getCategory(), Toast.LENGTH_SHORT).show();
            if (budgetService.deleteBudget(selectedBudget.getBudgetID())) {
                Toast.makeText(this, StringLiteralsPresentation.BUDGET_DELETED, Toast.LENGTH_SHORT).show();
                loadAllBudgets();
            } else {
                Toast.makeText(this, StringLiteralsPresentation.BUDGET_DELETE_FAILED, Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, StringLiteralsPresentation.NO_BUDGET_SELECTED, Toast.LENGTH_SHORT).show();
        }
    }
}
