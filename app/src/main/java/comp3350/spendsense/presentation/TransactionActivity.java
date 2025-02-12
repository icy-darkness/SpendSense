package comp3350.spendsense.presentation;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;
//import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.business.ITransactionService;
import comp3350.spendsense.business.TransactionService;
import comp3350.spendsense.business.UserService;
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

        // This is only here to make sure that there will be results displayed
        transactionList = transactionService.getAccountTrans(currentUserID);

        // Set adapter
        transactionAdapter = new TransactionAdapter(transactionList);
        recyclerView.setAdapter(transactionAdapter);
    }
}

