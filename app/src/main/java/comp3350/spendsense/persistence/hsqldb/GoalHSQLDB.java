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

import comp3350.spendsense.business.TimeConfig;
import comp3350.spendsense.objects.Goal;
import comp3350.spendsense.persistence.IGoalDatabase;
import comp3350.spendsense.persistence.hsqldb.exceptions.PersistenceException;

public class GoalHSQLDB implements IGoalDatabase {
    private final String dbPath;
    private Connection persistentConnection;

    public GoalHSQLDB(final String dbPath) {
        this.dbPath = dbPath;

        try {
            persistentConnection = DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
        } catch (SQLException e) {
            throw new PersistenceException(e);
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
        final int accountID = rs.getInt("account_ID");
        final String name = rs.getString("name");
        final double targetAmount = rs.getDouble("target_amount");
        final double currentAmount = rs.getDouble("current_amount");
        final String deadline = rs.getString("deadline");
        final int goalID = rs.getInt("goal_ID");
        //Change format depending on what we want
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(TimeConfig.DATE_FORMAT);
        LocalDateTime date = LocalDateTime.parse(deadline, formatter);
        Goal goal = new Goal(accountID, name, targetAmount, currentAmount, date);
        goal.setId(goalID);
        return goal;
    }

    /**************************************************
     * Retrieves all goals associated with a specific account.
     *
     * @param accountId UUID of the account
     * @return A list of Goal objects belonging to the specified account
     **************************************************/
    @Override
    public List<Goal> getGoalsByAccount(int accountId) {
        List<Goal> goals = new ArrayList<>();

        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM goals WHERE account_id=?");
            st.setInt(1, accountId);

            final ResultSet rs = st.executeQuery();
            while(rs.next()) {
                Goal goal = fromResultSet(rs);
                goals.add(goal);
            }

            rs.close();
            st.close();
        }
        catch (SQLException e)
        {
            throw new PersistenceException(e);
        }

        return goals;
    }

    /**************************************************
     * Retrieves a goal by its unique goal ID.
     *
     * @param goalId UUID of the goal
     * @return Goal object if found, otherwise null
     **************************************************/
    @Override
    public Goal getGoalById(int goalId) {
        Goal goal = null;

        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM goals WHERE account_id=?");
            st.setInt(1, goalId);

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
            throw new PersistenceException(e);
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
            final PreparedStatement st = persistentConnection.prepareStatement("INSERT INTO GOALS (ACCOUNT_ID, NAME, TARGET_AMOUNT, CURRENT_AMOUNT, DEADLINE) VALUES(?, ?, ?, ?, ?)");

//            st.setInt(1, goal.getGoalID());
            st.setInt(1, goal.getAccountID());
            st.setString(2, goal.getName());
            st.setDouble(3, goal.getTargetAmount());
            st.setDouble(4, goal.getCurrentAmount());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String formattedDate = goal.getDeadline().format(formatter);
            st.setString(5, formattedDate);

            st.executeUpdate();
            inserted = true;
        } catch (SQLException e) {
            throw new PersistenceException(e);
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
    public boolean deleteGoal(int goalId) {
        boolean result = false;

        try {
            final PreparedStatement sc = persistentConnection.prepareStatement("DELETE FROM goals WHERE goal_id = ?");
            sc.setInt(1, goalId);
            sc.executeUpdate();
            result = true;
        } catch (SQLException e) {
            throw new PersistenceException(e);
        }

        return result;
    }
}
