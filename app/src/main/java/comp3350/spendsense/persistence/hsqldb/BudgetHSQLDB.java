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
        final int id = rs.getInt("budget_id");
        final int accountID = rs.getInt("account_id");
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
     * @param accountId ID of the account
     * @return A list of Budget objects belonging to the specified account
     **************************************************/
    @Override
    public List<Budget> getBudgetsByAccount(int accountId) {
        List<Budget> budgets = new ArrayList<>();
        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM budgets WHERE account_id = ?");
            st.setInt(1, accountId);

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
     * @param accountId ID of the account
     * @param category the specified category of budgets
     * @return A list of Budget objects belonging to the specified account
     **************************************************/
    @Override
    public List<Budget> getBudgetsByCategory(int accountId, String category) {
        List<Budget> budgets = new ArrayList<>();
        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM budgets WHERE account_id = ? AND category = ?");
            st.setInt(1, accountId);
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
     * @param budgetId ID of the budget
     * @return Budget object if found, otherwise null
     **************************************************/
    @Override
    public Budget getBudgetById(int budgetId) {
        Budget budget = null;
        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM budgets WHERE budget_id = ?");
            st.setInt(1, budgetId);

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

            st.setInt(1, budget.getBudgetID());
            st.setInt(2, budget.getAccountID());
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
     * @param budgetId ID of the budget to be deleted
     * @return true if deletion was successful, otherwise false
     **************************************************/
    @Override
    public boolean deleteBudget(int budgetId) {
        boolean result = false;
        try {
            final PreparedStatement st = persistentConnection.prepareStatement("DELETE FROM budgets WHERE budget_id = ?");
            st.setInt(1, budgetId);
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
     * @param accountId ID of the account
     * @param remaining the double value to be set
     * @return true if the setting was successful
     **************************************************/
    public boolean setRemainingBudget(int accountId, double remaining) {
        boolean result = false;
        try (PreparedStatement st = persistentConnection.prepareStatement("SELECT * WHERE budget_id = ?")) {
            st.executeUpdate();
            result = true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    /**************************************************
     * Sets the remaining variable from a budget from the database on all budgets by a specified user.
     *
     * @param budgetList list of budgets that have the remaining variable updated
     * @return true if the setting was successful
     **************************************************/
    @Override
    public boolean setRemainingBudgetVar(List <Budget> budgetList) {
        boolean result = false;

        try (PreparedStatement st = persistentConnection.prepareStatement("UPDATE budgets SET remaining_amount = ? WHERE budget_id = ?")) {
            for (Budget curr : budgetList)
            {
                st.setDouble(1, curr.getRemainingAmount());
                st.setInt(2, curr.getBudgetID());
                st.executeUpdate();
            }
            result = true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    public int getNewId() {
        int newId = 0;
        try (PreparedStatement st = persistentConnection.prepareStatement("SELECT MAX(budget_id) AS max_id FROM budgets");
             ResultSet rs = st.executeQuery())
            {

            if (rs.next()) {
                newId = rs.getInt("max_id");
            }
            return newId + 1;

        } catch (SQLException e) {
            return -1; // Consider throwing an exception instead for production
        }
    }

}
