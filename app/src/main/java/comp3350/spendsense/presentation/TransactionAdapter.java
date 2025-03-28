package comp3350.spendsense.presentation;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import comp3350.spendsense.business.configs.TimeConfig;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.R;
import comp3350.spendsense.presentation.configs.StringLiteralsPresentation;


/**
 * TransactionAdapter is a RecyclerView adapter for displaying a list of transactions.
 * It binds transaction data to the UI components within each list item.
 */
public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {
    private List<Transaction> transactionList;
    private OnTransactionClickListener listener;
    private int selectedPosition = RecyclerView.NO_POSITION; // Track selected position
    private Transaction selectedTransaction = null; // Store selected transaction

    public interface OnTransactionClickListener {
        void onTransactionClick(Transaction transaction);
    }

    public TransactionAdapter(List<Transaction> transactionList, OnTransactionClickListener listener) {
        this.transactionList = transactionList;
        this.listener = listener;
    }

    /**
     * Creates a new ViewHolder when needed.
     * Inflates the layout for a single transaction item.
     */
    @NonNull
    @Override
    public TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_transaction_item, parent, false);
        return new TransactionViewHolder(view);
    }


    /**
     * Binds the data from a transaction object to the corresponding UI elements.
     * @param holder   The ViewHolder that should be updated.
     * @param position The position of the item in the list.
     */
    @Override
    public void onBindViewHolder(@NonNull TransactionViewHolder holder, int position) {
        Transaction transaction = transactionList.get(position);
        Context context = holder.itemView.getContext();
        holder.tvCategory.setText(context.getString(R.string.category_label, transaction.getCategory()));
        holder.tvAmount.setText(context.getString(R.string.amount_label, transaction.getAmount()));
        holder.tvTransactionType.setText(context.getString(R.string.transaction_type_label, transaction.getTransactionType()));
        holder.tvDescription.setText(context.getString(R.string.description_label, transaction.getDescription()));
        // Step 1: Get current LocalDateTime
        LocalDateTime localDateTime = transaction.getDate();

        // Step 2: Convert LocalDateTime to Date
        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.systemDefault());
        Date date = Date.from(zonedDateTime.toInstant());
        // Convert timestamp to readable date
        SimpleDateFormat sdf = new SimpleDateFormat(TimeConfig.DATE_FORMAT, Locale.getDefault());
        String formattedDate = sdf.format(date);

        holder.tvDate.setText(context.getString(R.string.date_label, formattedDate));

        // Apply background color based on selection
        if (position == selectedPosition) {
            holder.itemView.setBackgroundColor(Color.parseColor(StringLiteralsPresentation.GREEN)); // Highlight selected item
        } else {
            holder.itemView.setBackgroundColor(Color.WHITE); // Default background
        }

        // Set click listener
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onTransactionClick(transaction);
            }

            int newPosition = holder.getBindingAdapterPosition(); // Use getBindingAdapterPosition()
            if (newPosition == RecyclerView.NO_POSITION) return; // Ensure valid position

            // Update selected position and refresh UI
            int previousPosition = selectedPosition;
            selectedPosition = newPosition;
            selectedTransaction = transaction; // Store selected transaction

            notifyItemChanged(previousPosition); // Refresh previously selected item
            notifyItemChanged(selectedPosition); // Refresh newly selected item
        });

        holder.itemView.setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:  // When the user touches the item
                    holder.itemView.setBackgroundColor(Color.parseColor(StringLiteralsPresentation.DARK_GREEN));
                    break;
                case MotionEvent.ACTION_UP:    // When the user lifts their finger
                    holder.itemView.setBackgroundColor(Color.WHITE); // Reset to default
                    v.performClick(); // Call performClick() to handle actual click event
                    break;
                case MotionEvent.ACTION_CANCEL:
                    holder.itemView.setBackgroundColor(Color.WHITE); // Reset to default
                    break;
            }
            return true; // Return true to consume the event
        });
    }

    /**
     * Returns the currently selected transaction.
     */
    public Transaction getSelectedTransaction() {
        return selectedTransaction;
    }

    /**
     * Returns the total number of items in the transaction list.
     */
    @Override
    public int getItemCount() {
        int size = 0;
        if(transactionList != null){
            size = transactionList.size();
        }
        return size;
    }


    /**
     * ViewHolder class that represents each transaction item in the list.
     * It holds references to the UI components within the item view.
     */
    public static class TransactionViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategory, tvAmount, tvTransactionType, tvDate, tvDescription;

        /**
         * Initializes the ViewHolder and binds UI components.
         * @param itemView The view representing a single transaction item.
         */
        public TransactionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvAmount = itemView.findViewById(R.id.tvAmount);
            tvTransactionType = itemView.findViewById(R.id.tvTransactionType);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvDescription = itemView.findViewById(R.id.tvDescription);
        }
    }
}

