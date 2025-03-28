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

import comp3350.spendsense.business.configs.TimeConfig;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.enums.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;
import comp3350.spendsense.persistence.hsqldb.config.HSQLDBconfig;
import comp3350.spendsense.persistence.hsqldb.exceptions.PersistenceException;
import comp3350.spendsense.presentation.configs.StringLiteralsPresentation;

public class TransactionHSQLDB implements ITransactionDatabase {
    private final String dbPath;
    private Connection persistentConnection;

    /**************************************************
     * Constructs an instance of TransactionHSQLDB
     *
     * @param dbPath path where the database is stored
     **************************************************/
    public TransactionHSQLDB(final String dbPath) {
        this.dbPath = dbPath;

        try {
            persistentConnection = DriverManager.getConnection(HSQLDBconfig.URL + dbPath + HSQLDBconfig.SHUTDOWN, HSQLDBconfig.USER, HSQLDBconfig.PASS);
        } catch (SQLException e) {
            throw new PersistenceException(e);
        }
    }

    /**************************************************
     * Converts data from a result set into a Transaction object
     *
     * @param rs The result set containing transaction data
     * @return A Transaction object populated with result set data
     **************************************************/
    private Transaction fromResultSet(final ResultSet rs) throws SQLException {
        final int accountID = rs.getInt(HSQLDBconfig.ACCOUNT_ID);
        final String category = rs.getString(HSQLDBconfig.CATEGORY);
        final double amount = rs.getDouble(HSQLDBconfig.AMOUNT);
        final String transactionType = rs.getString(HSQLDBconfig.TRANSACTION_TYPE);
        final String date = rs.getString(HSQLDBconfig.DATE);
        final String description = rs.getString(HSQLDBconfig.DESCRIPTION);
        final int transactionID = rs.getInt(HSQLDBconfig.TRANSACTION_ID);
        //Change format depending on what we want
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(TimeConfig.DATE_FORMAT);
        LocalDateTime created = LocalDateTime.parse(date, formatter);
        //TransactionType
        TransactionType type;
        if(transactionType.equalsIgnoreCase(StringLiteralsPresentation.INC)){
            type = TransactionType.INCOME;
        }else{
            type = TransactionType.EXPENSE;
        }
        Transaction transaction = new Transaction(accountID, category, amount, type, created, description);
        transaction.setId(transactionID);
        return transaction;

    }

    /**************************************************
     * Retrieves all transactions associated with a specific account
     *
     * @param accountId The ID of the account
     * @return A list of transactions associated with the given account
     **************************************************/
    @Override
    public List<Transaction> getTransactionsByAccount(int accountId) {
        List<Transaction> transactions = new ArrayList<>();

        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM transactions WHERE account_id=?");
            st.setInt(1, accountId);

            final ResultSet rs = st.executeQuery();
            while(rs.next()) {
                Transaction trans = fromResultSet(rs);
                transactions.add(trans);
            }

            rs.close();
            st.close();
        }
        catch (SQLException e)
        {
            throw new PersistenceException(e);
        }

        return transactions;
    }

    /**************************************************
     * Retrieves transactions by account and transaction type
     *
     * @param accountId The ID of the account
     * @param transactionType The type of transaction (INCOME or EXPENSE)
     * @return A list of transactions filtered by the given account and type
     **************************************************/
    @Override
    public List<Transaction> getTransactionsByType(int accountId, String transactionType) {
        List<Transaction> transactions = new ArrayList<>();

        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM transactions WHERE account_id=? AND transaction_type=?");
            st.setInt(1, accountId);
            st.setString(2,transactionType);

            final ResultSet rs = st.executeQuery();
            int i = 0;
            while(rs.next()) {
                Transaction trans = fromResultSet(rs);
                transactions.add(trans);
                i++;
            }

            rs.close();
            st.close();
        }
        catch (SQLException e)
        {
            throw new PersistenceException(e);
        }

        return transactions;
    }

    /**************************************************
     * Inserts a new transaction into the database
     *
     * @param transaction The transaction to insert
     * @return True if the transaction was inserted successfully, else false
     **************************************************/
    @Override
    public boolean insertTransaction(Transaction transaction) {
        boolean inserted = false;
        try {
            final PreparedStatement st = persistentConnection.prepareStatement("INSERT INTO transactions (ACCOUNT_ID, CATEGORY, AMOUNT, TRANSACTION_TYPE, DATE, DESCRIPTION) VALUES(?, ?, ?, ?, ?, ?)");

            st.setInt(1, transaction.getAccountID());
            st.setString(2, transaction.getCategory());
            st.setDouble(3,transaction.getAmount());
            String type;
            if(transaction.getTransactionType().equals(TransactionType.INCOME)){
                type = StringLiteralsPresentation.INC;
            }else{
                type = StringLiteralsPresentation.EXP;
            }
            st.setString(4, type);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(TimeConfig.DATE_FORMAT);
            String formattedDate = transaction.getDate().format(formatter);
            st.setString(5, formattedDate);
            st.setString(6, transaction.getDescription());

            st.executeUpdate();
            inserted = true;
        } catch (SQLException e) {
            throw new PersistenceException(e);
        }
        return inserted;
    }

    /**************************************************
     * Deletes a transaction from the database
     *
     * @param transactionId The ID of the transaction to delete
     * @return True if the transaction was deleted successfully, else false
     **************************************************/
    @Override
    public boolean deleteTransaction(int transactionId) {
        boolean result = false;

        try {
            final PreparedStatement sc = persistentConnection.prepareStatement("DELETE FROM transactions WHERE transaction_id = ?");
            sc.setInt(1, transactionId);
            sc.executeUpdate();
            result = true;
        } catch (SQLException e) {
            throw new PersistenceException(e);
        }

        return result;
    }
}
