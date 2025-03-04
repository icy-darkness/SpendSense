package comp3350.spendsense.presentation;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.business.ITransactionService;
import comp3350.spendsense.business.TransactionService;
import comp3350.spendsense.business.UserService;
import comp3350.spendsense.objects.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;
import comp3350.spendsense.persistence.stubs.AccountStubDatabase;
import comp3350.spendsense.persistence.stubs.TransactionStubDatabase;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.business.IUserService;
import comp3350.spendsense.R;

public class TransactionActivity extends NavigationActivity{
    private RecyclerView recyclerView;
    private TransactionAdapter transactionAdapter;
    private List<Transaction> transactionList;
    private ITransactionService transactionService;
    private IUserService userService;
    private UUID currentUserID;

    /*
     * TransactionActivity manages the display and interaction of financial transactions.
     * It allows users to view, add, and delete transactions related to their account.
     */

    /**
     * Called when the activity is first created.
     * Initializes UI components, sets up event listeners, and loads transactions.
     * */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setActivityContent(R.layout.activity_transaction_list);
        bottomNavigationView.setSelectedItemId(R.id.nav_income);

//        setContentView(R.layout.activity_transaction_list);
        // Initialize RecyclerView for displaying transactions
        recyclerView = findViewById(R.id.recyclerViewTransactions);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize buttons
        Button addTransactionButton = findViewById(R.id.buttonAddTransaction);
        Button deleteTransactionButton = findViewById(R.id.buttonDeleteTransaction);

        // Initialize stub database and fetch transactions
        transactionService = new TransactionService(TransactionStubDatabase.getInstance());
        userService = UserService.getInstance(new AccountStubDatabase());

        if(userService.isUserLoggedIn()){
            currentUserID = userService.getLoggedInUser().getId();
        } else {
            Toast.makeText(this, "No user logged in!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Load and display the user's transactions
        updateTransactionList();


        // Set up event listeners for buttons
        addTransactionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addNewTransaction();
            }
        });

        deleteTransactionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { deleteNewTransaction();}
        });
    }


    /**
     * Fetches the latest transactions for the logged-in user and updates the RecyclerView.
     */
    private void updateTransactionList() {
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

        if (transactionService.addTransaction(newTransaction)) {
            Toast.makeText(this, "Transaction Added!", Toast.LENGTH_SHORT).show();
            updateTransactionList();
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

        if(!transactionList.isEmpty())
            if (transactionService.deleteTransaction(transactionList.get(transactionList.size() - 1).getTransactionId())) {
                Toast.makeText(this, "Transaction Deleted!", Toast.LENGTH_SHORT).show();
                updateTransactionList();
            } else {
                Toast.makeText(this, "Failed to delete transaction!", Toast.LENGTH_SHORT).show();
            }
        else
            Toast.makeText(this, "No transactions to delete.", Toast.LENGTH_SHORT).show();
    }
}

