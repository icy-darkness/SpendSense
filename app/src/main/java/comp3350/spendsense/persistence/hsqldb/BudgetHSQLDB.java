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

import comp3350.spendsense.objects.Budget;
import comp3350.spendsense.persistence.IBudgetDatabase;

public class BudgetHSQLDB implements IBudgetDatabase {
    private final String dbPath;
    private Connection persistentConnection;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**************************************************
     * Constructs an instance of TransactionHSQLDB
     *
     * @param dbPath path where the database is stored
     **************************************************/
    public BudgetHSQLDB(final String dbPath){
        this.dbPath = dbPath;

        try {
            persistentConnection = DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    /**************************************************
     * Converts data from a result set into a Budget object
     *
     * @param rs The result set containing budget data
     * @return A Transaction object populated with result set data
     * @throws SQLException if a database access error occurs
     **************************************************/
    private Budget fromResultSet(final ResultSet rs) throws SQLException {
        final UUID id = UUID.fromString(rs.getString("budget_id"));
        final UUID accountID = UUID.fromString(rs.getString("account_id"));
        final String category = rs.getString("category");
        final double amount = rs.getDouble("amount");
        final LocalDateTime startDate = LocalDateTime.parse(rs.getString("start_date"), formatter);
        final LocalDateTime endDate = LocalDateTime.parse(rs.getString("end_date"), formatter);

        Budget budget = new Budget(accountID, category, amount, startDate, endDate);
        budget.setId(id);
        return budget;
    }

    /**************************************************
     * Retrieves all budgets associated with a specific account.
     *
     * @param accountId UUID of the account
     * @return A list of Budget objects belonging to the specified account
     **************************************************/
    @Override
    public List<Budget> getBudgetsByAccount(UUID accountId) {
        List<Budget> budgets = new ArrayList<>();
        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM budgets WHERE account_id = ?");
            st.setString(1, accountId.toString());

            final ResultSet rs = st.executeQuery();
            while(rs.next()) {
                budgets.add(fromResultSet(rs));
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return budgets;
    }

    /**************************************************
     * Retrieves all budgets of a specified category associated with a specific account.
     *
     * @param accountId UUID of the account
     * @param category the specified category of budgets
     * @return A list of Budget objects belonging to the specified account
     **************************************************/
    @Override
    public List<Budget> getBudgetsByCategory(UUID accountId, String category) {
        List<Budget> budgets = new ArrayList<>();
        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM budgets WHERE account_id = ? AND category = ?");
            st.setString(1, accountId.toString());
            st.setString(2, category);

            final ResultSet rs = st.executeQuery();
            while(rs.next()) {
                budgets.add(fromResultSet(rs));
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return budgets;
    }
    /**************************************************
     * Retrieves a budget by its unique budget ID.
     *
     * @param budgetId UUID of the budget
     * @return Budget object if found, otherwise null
     **************************************************/
    @Override
    public Budget getBudgetById(UUID budgetId) {
        Budget budget = null;
        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM budgets WHERE budget_id = ?");
            st.setString(1, budgetId.toString());

            final ResultSet rs = st.executeQuery();
            if(rs.next()){
                budget = fromResultSet(rs);
            }

            rs.close();
            st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return budget;
    }

    /**************************************************
     * Inserts a new budget into the database.
     *
     * @param budget Budget object to be inserted
     * @return true if the insertion was successful, otherwise false
     **************************************************/
    public boolean insertBudget(Budget budget) {
        try {
            final PreparedStatement st = persistentConnection.prepareStatement("INSERT INTO budgets VALUES (?, ?, ?, ?, ?, ?, ?)");

            st.setString(1, budget.getBudgetID().toString());
            st.setString(2, budget.getAccountID().toString());
            st.setString(3, budget.getCategory());
            st.setDouble(4, budget.getAmount());
            st.setString(5, budget.getStartDate().format(formatter));
            st.setString(6, budget.getEndDate().format(formatter));
            st.setDouble(7, budget.getRemainingAmount());

            st.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    /**************************************************
     * Deletes a budget from the database based on its budget ID.
     *
     * @param budgetId UUID of the budget to be deleted
     * @return true if deletion was successful, otherwise false
     **************************************************/
    @Override
    public boolean deleteBudget(UUID budgetId) {
        boolean result = false;
        try {
            final PreparedStatement st = persistentConnection.prepareStatement("DELETE FROM budgets WHERE budget_id = ?");
            st.setString(1, budgetId.toString());
            st.executeUpdate();
            result = true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return result;
    }

    /**************************************************
     * Sets the remaining variable from a budget from the database based on its budget ID.
     *
     * @param accountId UUID of the account
     * @param remaining the double value to be set
     * @return true if the setting was successful
     **************************************************/
    public boolean setRemainingBudget(UUID accountId, double remaining) {
        boolean result = false;
        try (PreparedStatement st = persistentConnection.prepareStatement("UPDATE budgets SET remaining = ? WHERE budget_id = ?")) {
            st.setDouble(1, remaining);
            st.setString(2, accountId.toString());
            st.executeUpdate();
            result = true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
    @Override
    /**************************************************
     * Sets the remaining variable from a budget from the database on all budgets by a specified user.
     *
     * @param budgetList list of budgets that have the remaining variable updated
     * @return true if the setting was successful
     **************************************************/
    public boolean setRemainingBudgetVar(List <Budget> budgetList) {
        boolean result = false;

        try (PreparedStatement st = persistentConnection.prepareStatement("UPDATE budgets SET remaining = ? WHERE budget_id = ?")) {
            for (Budget curr : budgetList)
            {

                st.setDouble(1, curr.getRemainingAmount());
                st.setString(2, curr.getBudgetID().toString());
                st.executeUpdate();
            }
            result = true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

}
