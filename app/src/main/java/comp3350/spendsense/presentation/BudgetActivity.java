package comp3350.spendsense.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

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
    private BudgetService budgetService;
    private IUserService userService;
    private UUID currentUserID;
    private ImageButton homeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_budget_list);

        setupBottomNavigation();
        setupBudgetList();
        setupUserAndBudgetServices();

    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNav);
        bottomNavigationView.setSelectedItemId(R.id.nav_budgets); // Highlights the Budget tab

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_income) {
                // Navigate to the Income/Transactions page
                Intent intent = new Intent(BudgetActivity.this, TransactionActivity.class);
                intent.putExtra(StringLiteralsPresentation.TRANSACTION, StringLiteralsPresentation.INCOME);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_expense) {
                // Navigate to the Expense page if available (or handle accordingly)
                Intent intent = new Intent(BudgetActivity.this, TransactionActivity.class);
                intent.putExtra(StringLiteralsPresentation.TRANSACTION, StringLiteralsPresentation.EXPENSE);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_goals) {
                Intent intent = new Intent(BudgetActivity.this, GoalActivity.class);
                startActivity(intent);
                return true;
            } else if(itemId == R.id.nav_budgets) {
                //already here
                return true;
            }else {
                return false;
            }
        });
    }

    private void setupBudgetList() {
        recyclerView = findViewById(R.id.recyclerViewBudgets);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Button addBudgetButton = findViewById(R.id.buttonAddBudget);
        Button deleteBudgetButton = findViewById(R.id.buttonDeleteBudget);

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
        List<Budget> budgets = budgetService.getAccountBudgets(currentUserID);
        budgetAdapter = new BudgetAdapter(budgets);
        recyclerView.setAdapter(budgetAdapter);
    }

    private void addNewBudget() {
        Budget newBudget = new Budget(
                UUID.randomUUID(),
                currentUserID,
                "Groceries",
                500.00,
                LocalDateTime.now(),
                LocalDateTime.now().plusDays(30)
        );

        if (budgetService.addBudget(newBudget)) {
            Toast.makeText(this, "Budget Added!", Toast.LENGTH_SHORT).show();
            loadAllBudgets();
        } else {
            Toast.makeText(this, "Failed to add budget!", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteBudget() {
        List<Budget> budgets = budgetService.getAccountBudgets(currentUserID);
        if (!budgets.isEmpty()) {
            if (budgetService.deleteBudget(budgets.get(budgets.size()-1).getBudgetID())) {
                Toast.makeText(this, "Budget Deleted!", Toast.LENGTH_SHORT).show();
                loadAllBudgets();
            } else {
                Toast.makeText(this, "Failed to delete budget!", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "No budgets to delete!", Toast.LENGTH_SHORT).show();
        }
    }
    private void updateBudget()
    {

    }

}