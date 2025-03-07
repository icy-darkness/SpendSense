package comp3350.spendsense.persistence.hsqldb;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.objects.TransactionType;
import comp3350.spendsense.persistence.IGoalDatabase;
import comp3350.spendsense.persistence.ITransactionDatabase;

public class GoalHSQLDB implements IGoalDatabase {
    private final String dbPath;
    private Connection persistentConnection;

    public GoalHSQLDB(final String dbPath) {
        this.dbPath = dbPath;

        try {
            persistentConnection = DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Goal fromResultSet(final ResultSet rs) throws SQLException {
        final String goalID = rs.getString("goal_ID");
        final String accountID = rs.getString("account_ID");
        final String name = rs.getString("name");
        final double targetAmount = rs.getDouble("target_Amount");
        final double currentAmount = rs.getDouble("current_Amount");
        final String deadline = rs.getString("deadline");

        // Parse the deadline string to LocalDateTime
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime deadlineDateTime = LocalDateTime.parse(deadline, formatter);

        // Create and return the Goal object
        Goal goal = new Goal(UUID.fromString(accountID), name, targetAmount, currentAmount, deadlineDateTime);
        goal.setId(UUID.fromString(goalID));
        return goal;
    }
    @Override
    public List<Goal> getGoalsByAccount(UUID accountId) {
        List<Goal> goals = new ArrayList<>();

        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM goals WHERE account_id=?");
            st.setString(1, accountId.toString());

            final ResultSet rs = st.executeQuery();
            while(rs.next()) {
                Goal goal = fromResultSet(rs);
                goals.add(goal);
            }

            rs.close();
            st.close();

            return goals;
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Goal getGoalById(UUID goalId) {
        Goal goal;

        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM goals WHERE goal_id=?");
            st.setString(1, goalId.toString());

            final ResultSet rs = st.executeQuery();
            if(rs.next()) {
                goal = fromResultSet(rs);
            } else {
                // Goal does not exist
                goal = null;
            }

            rs.close();
            st.close();
        }
        catch (SQLException e) {
            e.printStackTrace();
            goal = null;
        }
        return goal;
    }

    public boolean insertGoal(Goal goal) {
        boolean inserted = false;
        try {
            final PreparedStatement st = persistentConnection.prepareStatement("INSERT INTO goals VALUES(?, ?, ?, ?, ?, ?)");

            st.setString(1, goal.getGoalID().toString());
            st.setString(2, goal.getAccountID().toString());
            st.setString(3, goal.getName());
            st.setDouble(4, goal.getTargetAmount());
            st.setDouble(5, goal.getCurrentAmount());

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String formattedDeadline = goal.getDeadline().format(formatter);
            st.setString(6, formattedDeadline);

            st.executeUpdate();
            inserted = true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return inserted;
    }


    @Override
    public boolean deleteGoal(UUID goalId) {
        try {
            final PreparedStatement sc = persistentConnection.prepareStatement("DELETE FROM goals WHERE goal_id = ?");
            sc.setString(1, goalId.toString());
            sc.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
