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
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import comp3350.spendsense.R;
import comp3350.spendsense.business.BudgetService;
import comp3350.spendsense.objects.Budget;

public class BudgetAdapter extends RecyclerView.Adapter<BudgetAdapter.BudgetViewHolder> {
    private List<Budget> budgetList;
    private OnBudgetClickListener listener;
    private int selectedPosition = RecyclerView.NO_POSITION;
    private Budget selectedBudget = null;

    public interface OnBudgetClickListener {
        void onBudgetClick(Budget budget);
    }

    public BudgetAdapter(List<Budget> budgetList, OnBudgetClickListener listener) {
        this.budgetList = budgetList;
        this.listener = listener;

    }

    @NonNull
    @Override
    public BudgetViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_budget_item, parent, false);
        return new BudgetViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BudgetViewHolder holder, int position) {
        Budget budget = budgetList.get(position);
        Context context = holder.itemView.getContext();

        // Bind data
        holder.tvCategory.setText(context.getString(R.string.category_label, budget.getCategory()));
        holder.tvAmount.setText(context.getString(R.string.amount_label, budget.getAmount()));
        holder.tvRemaining.setText(context.getString(R.string.remaining_label,
                budget.getRemainingAmount()));
//        holder.tvDaily.setText(context.getString(R.string.daily_label,
//                budgetService.getDailyAmount(budget.getBudgetID())));

        // Format dates
        SimpleDateFormat sdf = new SimpleDateFormat(StringLiteralsPresentation.DATE_FORMAT, Locale.getDefault());
        String startDate = sdf.format(Date.from(budget.getStartDate().atZone(ZoneId.systemDefault()).toInstant()));
        String endDate = sdf.format(Date.from(budget.getEndDate().atZone(ZoneId.systemDefault()).toInstant()));
        holder.tvDateRange.setText(context.getString(R.string.date_range_label, startDate, endDate));

        // Apply background color based on selection
        if (position == selectedPosition) {
            holder.itemView.setBackgroundColor(Color.parseColor(StringLiteralsPresentation.GREEN)); // Highlight selected item
        } else {
            holder.itemView.setBackgroundColor(Color.WHITE); // Default background
        }

        // Set click listener
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onBudgetClick(budget);
            }

            int newPosition = holder.getBindingAdapterPosition(); // Use getBindingAdapterPosition()
            if (newPosition == RecyclerView.NO_POSITION) return; // Ensure valid position

            // Update selected position and refresh UI
            int previousPosition = selectedPosition;
            selectedPosition = newPosition;
            selectedBudget = budget; // Store selected transaction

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

    public Budget getSelectedBudget() {
        return selectedBudget;
    }

    @Override
    public int getItemCount() {
        int size = 0;
        if(budgetList != null){
            size = budgetList.size();
        }
        return size;
    }

    public static class BudgetViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategory, tvAmount, tvRemaining, tvDateRange;

        public BudgetViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tvBudgetCategory);
            tvAmount = itemView.findViewById(R.id.tvTotalAmount);
            tvRemaining = itemView.findViewById(R.id.tvRemaining);
//            tvDaily = itemView.findViewById(R.id.tvDailyAmount);
            tvDateRange = itemView.findViewById(R.id.tvDateRange);
        }
    }
}
