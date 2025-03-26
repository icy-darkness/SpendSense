package comp3350.spendsense.persistence.hsqldb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.persistence.IGoalDatabase;

public class GoalHSQLDB implements IGoalDatabase {
    private final String dbPath;
    private Connection persistentConnection;

    /**************************************************
     * Constructs an instance of GoalHSQLDB
     *
     * @param dbPath path where the database is stored
     **************************************************/
    public GoalHSQLDB(final String dbPath) {
        this.dbPath = dbPath;

        try {
            persistentConnection = DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**************************************************
     * Converts data from the result set into a Goal object.
     *
     * @param rs  The result set containing goal data
     * @return    A Goal object populated with result set data
     * @throws SQLException if a database access error occurs
     **************************************************/
    private Goal fromResultSet(final ResultSet rs) throws SQLException {
        final String accountID = rs.getString("account_ID");
        final String name = rs.getString("name");
        final double targetAmount = rs.getDouble("target_amount");
        final double currentAmount = rs.getDouble("current_amount");
        final String deadline = rs.getString("deadline");
        final String goalID = rs.getString("goal_ID");
        //Change format depending on what we want
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime date = LocalDateTime.parse(deadline, formatter);
        Goal goal = new Goal(UUID.fromString(accountID), name, targetAmount, currentAmount, date);
        goal.setId(UUID.fromString(goalID));
        return goal;
    }

    /**************************************************
     * Retrieves all goals associated with a specific account.
     *
     * @param accountId UUID of the account
     * @return A list of Goal objects belonging to the specified account
     **************************************************/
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

    /**************************************************
     * Retrieves a goal by its unique goal ID.
     *
     * @param goalId UUID of the goal
     * @return Goal object if found, otherwise null
     **************************************************/
    @Override
    public Goal getGoalById(UUID goalId) {
        Goal goal;

        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM goals WHERE account_id=?");
            st.setString(1, goalId.toString());

            final ResultSet rs = st.executeQuery();
            if(rs.next()){
                goal = fromResultSet(rs);
            }else{
                //Does not exist
                goal = null;
            }

            rs.close();
            st.close();

        }
        catch (SQLException e)
        {
            e.printStackTrace();
            goal = null;
        }
        return goal;
    }

    /**************************************************
     * Inserts a new goal into the database.
     *
     * @param goal Goal object to be inserted
     * @return true if the insertion was successful, otherwise false
     **************************************************/
    @Override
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
            String formattedDate = goal.getDeadline().format(formatter);
            st.setString(6, formattedDate);

            st.executeUpdate();
            inserted = true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return inserted;
    }

    /**************************************************
     * Deletes a goal from the database based on its goal ID.
     *
     * @param goalId UUID of the goal to be deleted
     * @return true if deletion was successful, otherwise false
     **************************************************/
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
