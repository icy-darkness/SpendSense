package comp3350.spendsense.presentation;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.UUID;
import comp3350.spendsense.persistence.stubs.TransactionStubDatabase;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.R;

public class TransactionActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private TransactionAdapter transactionAdapter;
    private List<Transaction> transactionList;
    private TransactionStubDatabase transactionDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_list);

        recyclerView = findViewById(R.id.recyclerViewTransactions);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize stub database and fetch transactions
        transactionDatabase = new TransactionStubDatabase();
        transactionList = transactionDatabase.getTransactionsByAccount(UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"));

        // Set adapter
        transactionAdapter = new TransactionAdapter(transactionList);
        recyclerView.setAdapter(transactionAdapter);
    }
}

