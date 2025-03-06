package comp3350.spendsense.presentation;

import android.content.Context;
import android.view.LayoutInflater;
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
import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.R;


/**
 * GoalAdapter is a RecyclerView adapter for displaying a list of Goals.
 * It binds Goal data to the UI components within each list item.
 */
public class GoalAdapter extends RecyclerView.Adapter<GoalAdapter.GoalViewHolder> {
    private List<Goal> GoalList;

    public GoalAdapter(List<Goal> GoalList) {
        this.GoalList = GoalList;
    }

    /**
     * Creates a new ViewHolder when needed.
     * Inflates the layout for a single Goal item.
     */
    @NonNull
    @Override
    public GoalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_saving_goals, parent, false);
        return new GoalViewHolder(view);
    }

    /**
     * Binds the data from a Goal object to the corresponding UI elements.
     * @param holder   The ViewHolder that should be updated.
     * @param position The position of the item in the list.
     */
    @Override
    public void onBindViewHolder(@NonNull GoalViewHolder holder, int position) {
        Goal Goal = GoalList.get(position);
        Context context = holder.itemView.getContext();
        holder.tvCategory.setText(context.getString(R.string.category_label, Goal.getCategory()));
        holder.tvAmount.setText(context.getString(R.string.amount_label, Goal.getAmount()));
        holder.tvGoalType.setText(context.getString(R.string.Goal_type_label, Goal.getGoalType()));
        holder.tvDescription.setText(context.getString(R.string.description_label, Goal.getDescription()));
        // Step 1: Get current LocalDateTime
        LocalDateTime localDateTime = Goal.getDate();

        // Step 2: Convert LocalDateTime to Date
        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.systemDefault());
        Date date = Date.from(zonedDateTime.toInstant());
        // Convert timestamp to readable date
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        String formattedDate = sdf.format(date);

        holder.tvDate.setText(context.getString(R.string.date_label, formattedDate));
    }


    /**
     * Returns the total number of items in the Goal list.
     */
    @Override
    public int getItemCount() {
        int size = 0;
        if(GoalList != null){
            size = GoalList.size();
        }
        return size;
    }


    /**
     * ViewHolder class that represents each Goal item in the list.
     * It holds references to the UI components within the item view.
     */
    public static class GoalViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategory, tvAmount, tvGoalType, tvDate, tvDescription;

        /**
         * Initializes the ViewHolder and binds UI components.
         * @param itemView The view representing a single Goal item.
         */
        public GoalViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvAmount = itemView.findViewById(R.id.tvAmount);
            tvGoalType = itemView.findViewById(R.id.tvGoalType);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvDescription = itemView.findViewById(R.id.tvDescription);
        }
    }
    public void updateData(List<Goal> newGoals) {
        GoalList.clear();
        GoalList.addAll(newGoals);
        notifyDataSetChanged();
    }

}