package comp3350.spendsense.presentation;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.widget.Button;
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

public class TransactionActivity extends Activity {
    private RecyclerView recyclerView;
    private TransactionAdapter transactionAdapter;
    private List<Transaction> transactionList;
    private ITransactionService transactionService;
    private IUserService userService;
    private UUID currentUserID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_list);

        recyclerView = findViewById(R.id.recyclerViewTransactions);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Button addTransactionButton = findViewById(R.id.buttonAddTransaction);
        Button deleteTransactionButton = findViewById(R.id.buttonDeleteTransaction);

        // Initialize stub database and fetch transactions
        transactionService = new TransactionService(new TransactionStubDatabase());
        userService = UserService.getInstance(new AccountStubDatabase());

        if(userService.isUserLoggedIn()){
            currentUserID = userService.getLoggedInUser().getId();
        } else {
            Toast.makeText(this, "No user logged in!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        updateTransactionList();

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

    private void updateTransactionList() {
        List<Transaction> transactionList = transactionService.getAccountTrans(currentUserID);
        transactionAdapter = new TransactionAdapter(transactionList);
        recyclerView.setAdapter(transactionAdapter);
    }

    private void addNewTransaction() {
        Transaction newTransaction = new Transaction(
                UUID.randomUUID(),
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

    private void deleteNewTransaction() {
        List<Transaction> transactionList = transactionService.getAccountTrans(currentUserID);

        if (transactionService.deleteTransaction(transactionList.get(transactionList.size() - 1).getTransactionId())) {
            Toast.makeText(this, "Transaction Deleted!", Toast.LENGTH_SHORT).show();
            updateTransactionList();
        } else {
            Toast.makeText(this, "Failed to delete transaction!", Toast.LENGTH_SHORT).show();
        }
    }
}

