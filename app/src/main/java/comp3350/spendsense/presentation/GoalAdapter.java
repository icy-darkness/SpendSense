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
    private List<Goal> goalList;

    public GoalAdapter(List<Goal> goalList) {
        this.goalList = goalList;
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
        holder.tvTargetAmount.setText(context.getString(R.string.amount_label, goal.getTargetAmount()));
        holder.tvCurrentAmount.setText(context.getString(R.string.amount_label, goal.getCurrentAmount()));

        // Format the deadline from LocalDateTime to a readable string
        LocalDateTime localDateTime = goal.getDeadline();

        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.systemDefault());
        Date date = Date.from(zonedDateTime.toInstant());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        String formattedDate = sdf.format(date);

        holder.tvDeadline.setText(context.getString(R.string.date_label, formattedDate));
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


    //NEED TO DO
    public Goal getSelectedGoal() {
        return null;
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
    public void updateData(List<Goal> newGoals) {
        goalList.clear();
        goalList.addAll(newGoals);
        notifyDataSetChanged();
    }

}