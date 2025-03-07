package comp3350.spendsense.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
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
import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.objects.TransactionType;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.TransactionType;

public class TransactionActivity extends AppCompatActivity {

    protected BottomNavigationView bottomNavigationView;
    private RecyclerView recyclerView;
    private TransactionAdapter transactionAdapter;
    private ITransactionService transactionService;
    private IUserService userService;
    private UUID currentUserID;
    private ImageButton homeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_list);

        setupBottomNavigation();
        setupTransactionList();
        setupUserAndTransactionServices();
        setUpHomeButton();
    }
    private void setUpHomeButton() {
        homeButton = findViewById(R.id.homeButton);

        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an Intent to start the MainActivity (assuming it's your homepage)
                Intent intent = new Intent(TransactionActivity.this, HomepageActivity.class);

                // Clear the back stack and start the activity as a new task
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);

            }
        });
    }

    private void setupBottomNavigation() {
        bottomNavigationView = findViewById(R.id.bottomNav);
        bottomNavigationView.setSelectedItemId(R.id.nav_income);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_income)
            {
                filterTransaction("income");
                return true;
            } else if (itemId == R.id.nav_expense) {
                filterTransaction("expense");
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

    private void setupUserAndTransactionServices() {
        userService = UserService.getInstance();
        transactionService = TransactionService.getInstance();

        if (userService.isUserLoggedIn()) {
            currentUserID = userService.getLoggedInUser().getId();
            allTransactionList();
        } else {
            Toast.makeText(this, "No user logged in!", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
    private void filterTransaction(String type)
    {
            List<Transaction> transactionList = transactionService.getAccTransByType(currentUserID, type);
            transactionAdapter.updateData(transactionList);
    }

    private void allTransactionList() {
        List<Transaction> transactionList = transactionService.getAccountTrans(currentUserID);
        transactionAdapter = new TransactionAdapter(transactionList);
        recyclerView.setAdapter(transactionAdapter);
    }


    /**
     * Creates and adds a new transaction to the user's account.
     * Displays a success or failure message based on the operation result.
     */
    private void addNewTransaction() {
        Transaction newTransaction = new Transaction(
                currentUserID,
                "",
                50.00,
                TransactionType.EXPENSE,
                LocalDateTime.now(),
                "Bought a gift card for girlfriend"
        );
        newTransaction.setId(UUID.randomUUID());

        if (transactionService.addTransaction(newTransaction)) {
            Toast.makeText(this, "Transaction Added!", Toast.LENGTH_SHORT).show();
            allTransactionList();
        } else {
            Toast.makeText(this, "Failed to add transaction!", Toast.LENGTH_SHORT).show();
        }
    }


    /**
     * Deletes the most recent transaction from the user's account.
     * Displays a success or failure message based on the operation result.
     */
    private void deleteNewTransaction() {
        List<Transaction> transactionList = transactionService.getAccountTrans(currentUserID);

        if (!transactionList.isEmpty()) {
            if (transactionService.deleteTransaction(transactionList.get(transactionList.size() - 1).getTransactionId())) {
                Toast.makeText(this, "Transaction Deleted!", Toast.LENGTH_SHORT).show();
                allTransactionList();
            } else {
                Toast.makeText(this, "Failed to delete transaction!", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "No transactions to delete.", Toast.LENGTH_SHORT).show();
        }
    }
}

