package comp3350.spendsense.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.R;
import comp3350.spendsense.business.ITransactionService;
import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.business.TransactionService;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.enums.TransactionType;
import comp3350.spendsense.objects.Transaction;

public class TransactionActivity extends AppCompatActivity {

    protected BottomNavigationView bottomNavigationView;
    private RecyclerView recyclerView;
    private TransactionAdapter transactionAdapter;
    private ITransactionService transactionService;
    private IUserService userService;
    private UUID currentUserID;


    /**
     * Initializes the activity, sets up UI components, and loads initial transactions.
     * Ensures a user is logged in before proceeding.
     *
     * @param savedInstanceState The saved instance state from a previous configuration.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_list);

        Intent intent = getIntent();
        String trans = intent.getStringExtra(StringLiteralsPresentation.TRANSACTION);

        setupBottomNavigation(trans);
        setupTransactionList();
        setupUserAndTransactionServices(trans);
    }


    /**
     * Configures the bottom navigation bar and sets up listeners for navigation items.
     * Clicking on different tabs filters transactions or navigates to the goal activity.
     */
    private void setupBottomNavigation(String trans) {
        bottomNavigationView = findViewById(R.id.bottomNav);
        if(trans.equals(StringLiteralsPresentation.INCOME)){
            bottomNavigationView.setSelectedItemId(R.id.nav_income);
        }else{
            bottomNavigationView.setSelectedItemId(R.id.nav_expense);
        }

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_income)
            {
                filterTransaction(StringLiteralsPresentation.INC);
                return true;
            } else if (itemId == R.id.nav_expense) {
                filterTransaction(StringLiteralsPresentation.EXP);
                return true;
            } else if (itemId == R.id.nav_goals) {
                Intent intent = new Intent(TransactionActivity.this, GoalActivity.class);
                startActivity(intent);
                return true;
            } else {
                return false;
            }
        });
    }


    /**
     * Sets up the RecyclerView for displaying transactions and initializes buttons for adding and deleting transactions.
     */
    private void setupTransactionList() {
        recyclerView = findViewById(R.id.recyclerViewTransactions);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize buttons
        Button addTransactionButton = findViewById(R.id.buttonAddTransaction);
        Button deleteTransactionButton = findViewById(R.id.buttonDeleteTransaction);

        // Initialize stub database and fetch transactions
        userService = UserService.getInstance();
        transactionService = TransactionService.getInstance();
        addTransactionButton.setOnClickListener(v -> addNewTransaction());
        deleteTransactionButton.setOnClickListener(v -> deleteNewTransaction());
    }


    /**
     * Sets up the RecyclerView for displaying transactions and initializes buttons for adding and deleting transactions.
     */
    private void setupUserAndTransactionServices(String trans) {
        userService = UserService.getInstance();
        transactionService = TransactionService.getInstance();

        if (userService.isUserLoggedIn()) {
            currentUserID = userService.getLoggedInUser().getId();
            if(trans.equals(StringLiteralsPresentation.INCOME)){
                filterTransaction(StringLiteralsPresentation.INC);
            }else{
                filterTransaction(StringLiteralsPresentation.EXP);
            }
        } else {
            Toast.makeText(this, StringLiteralsPresentation.NO_USER, Toast.LENGTH_SHORT).show();
            finish();
        }
    }


    /**
     * Filters transactions based on the specified type and updates the RecyclerView.
     *
     * @param type The type of transaction to filter (INCOME or EXPENSE).
     */
    private void filterTransaction(String type)
    {
        List<Transaction> transactionList = transactionService.getAccTransByType(currentUserID, type);
        transactionAdapter = new TransactionAdapter(transactionList);
        recyclerView.setAdapter(transactionAdapter);
    }



    /**
     * Creates and adds a new transaction to the user's account.
     * Displays a success or failure message based on the operation result.
     */
    private void addNewTransaction() {
        TransactionType type;
        int selectedItemID = bottomNavigationView.getSelectedItemId();
        String desc = "";
        int amount = 0;
        String category = "";

        if (selectedItemID == R.id.nav_expense) {
            type = TransactionType.EXPENSE;
            desc = "Bought a gift card for girlfriend";
            amount = 50;
            category = "Misc Spending";
        } else {
            type = TransactionType.INCOME;
            desc = "Income from job";
            amount = 450;
            category = "Salary";
        }
        Transaction newTransaction = new Transaction(
                currentUserID,
                category,
                amount,
                type,
                LocalDateTime.now(),
                desc
        );
        newTransaction.setId(UUID.randomUUID());

        if (transactionService.addTransaction(newTransaction)) {
            Toast.makeText(this, "Transaction Added!", Toast.LENGTH_SHORT).show();
            filterTransaction(type.name());
        } else {
            Toast.makeText(this, "Failed to add transaction!", Toast.LENGTH_SHORT).show();
        }
    }


    /**
     * Deletes the most recent transaction from the user's account.
     * Displays a success or failure message based on the operation result.
     */
    private void deleteNewTransaction() {
        int selectedItemID = bottomNavigationView.getSelectedItemId();
        TransactionType type;

        if (selectedItemID == R.id.nav_expense) {
            type = TransactionType.EXPENSE;
        } else {
            type = TransactionType.INCOME;
        }
        List<Transaction> transactionList = transactionService.getAccTransByType(currentUserID, type.name());

        if (!transactionList.isEmpty()) {
            if (transactionService.deleteTransaction(transactionList.get(transactionList.size() - 1).getTransactionId())) {
                Toast.makeText(this, "Transaction Deleted!", Toast.LENGTH_SHORT).show();
                filterTransaction(type.name());
            } else {
                Toast.makeText(this, "Failed to delete transaction!", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "No transactions to delete.", Toast.LENGTH_SHORT).show();
        }
    }
}
