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
import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.R;
import comp3350.spendsense.presentation.configs.StringLiteralsPresentation;


/**
 * GoalAdapter is a RecyclerView adapter for displaying a list of Goals.
 * It binds Goal data to the UI components within each list item.
 */
public class GoalAdapter extends RecyclerView.Adapter<GoalAdapter.GoalViewHolder> {
    private List<Goal> goalList;
    private OnGoalClickListener listener;
    private int selectedPosition = RecyclerView.NO_POSITION; // Track selected position
    private Goal selectedGoal = null; // Store selected transaction

    public interface OnGoalClickListener {
        void onGoalClick(Goal goal);
    }

    public GoalAdapter(List<Goal> goalList, OnGoalClickListener listener)
    {
        this.goalList = goalList;
        this.listener = listener;
    }

    /**
     * Creates a new ViewHolder when needed.
     * Inflates the layout for a single Goal item.
     */
    @NonNull
    @Override
    public GoalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.goal_item, parent, false);
        return new GoalViewHolder(view);
    }

    /**
     * Binds the data from a Goal object to the corresponding UI elements.
     * @param holder   The ViewHolder that should be updated.
     * @param position The position of the item in the list.
     */
    @Override
    public void onBindViewHolder(@NonNull GoalViewHolder holder, int position) {
        Goal goal = goalList.get(position);  // assuming you renamed the member to goalList
        Context context = holder.itemView.getContext();

        holder.tvGoalName.setText(context.getString(R.string.category_label, goal.getName()));
        holder.tvTargetAmount.setText(context.getString(R.string.target_label, goal.getTargetAmount()));
        holder.tvCurrentAmount.setText(context.getString(R.string.current_label, goal.getCurrentAmount()));

        // Format the deadline from LocalDateTime to a readable string
        LocalDateTime localDateTime = goal.getDeadline();

        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.systemDefault());
        Date date = Date.from(zonedDateTime.toInstant());
        SimpleDateFormat sdf = new SimpleDateFormat(TimeConfig.DATE_FORMAT_2, Locale.getDefault());
        String formattedDate = sdf.format(date);

        holder.tvDeadline.setText(context.getString(R.string.deadline_label, formattedDate));

        // Apply background color based on selection
        if (position == selectedPosition) {
            holder.itemView.setBackgroundColor(Color.parseColor(StringLiteralsPresentation.GREEN)); // Highlight selected item
        } else {
            holder.itemView.setBackgroundColor(Color.WHITE); // Default background
        }

        // Set click listener
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onGoalClick(goal);
            }

            int newPosition = holder.getBindingAdapterPosition(); // Use getBindingAdapterPosition()
            if (newPosition == RecyclerView.NO_POSITION) return; // Ensure valid position

            // Update selected position and refresh UI
            int previousPosition = selectedPosition;
            selectedPosition = newPosition;
            selectedGoal = goal; // Store selected transaction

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
     * Returns the currently selected goal.
     */
    public Goal getSelectedGoal() {
        return selectedGoal;
    }

    /**
     * Returns the total number of items in the Goal list.
     */
    @Override
    public int getItemCount() {
        int size = 0;
        if(goalList != null){
            size = goalList.size();
        }
        return size;
    }


    /**
     * ViewHolder class that represents each Goal item in the list.
     * It holds references to the UI components within the item view.
     */
    public static class GoalViewHolder extends RecyclerView.ViewHolder {
        TextView tvGoalName, tvTargetAmount, tvCurrentAmount, tvDeadline;

        public GoalViewHolder(@NonNull View itemView) {
            super(itemView);
            tvGoalName = itemView.findViewById(R.id.tvGoalName);
            tvTargetAmount = itemView.findViewById(R.id.tvTargetAmount);
            tvCurrentAmount = itemView.findViewById(R.id.tvCurrentAmount);
            tvDeadline = itemView.findViewById(R.id.tvDeadline);
        }
    }


}
