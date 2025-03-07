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

import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;

public class TransactionHSQLDB implements ITransactionDatabase {
    private final String dbPath;
    private Connection persistentConnection;

    public TransactionHSQLDB(final String dbPath) {
        this.dbPath = dbPath;

        try {
            persistentConnection = DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Transaction fromResultSet(final ResultSet rs) throws SQLException {
        final String accountID = rs.getString("account_ID");
        final String category = rs.getString("category");
        final double amount = rs.getDouble("amount");
        final String transactionType = rs.getString("transaction_Type");
        final String date = rs.getString("date");
        final String description = rs.getString("description");
        final String transactionID = rs.getString("transaction_ID");
        //Change format depending on what we want
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime created = LocalDateTime.parse(date, formatter);
        //TransactionType
        TransactionType type;
        if(transactionType.equalsIgnoreCase("INCOME")){
            type = TransactionType.INCOME;
        }else{
            type = TransactionType.EXPENSE;
        }
        Transaction transaction = new Transaction(UUID.fromString(accountID), category, amount, type, created, description);
        transaction.setId(UUID.fromString(transactionID));
        return transaction;

    }
    @Override
    public List<Transaction> getTransactionsByAccount(UUID accountId) {
        List<Transaction> transactions = new ArrayList<>();

        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM transactions WHERE account_id=?");
            st.setString(1, accountId.toString());

            final ResultSet rs = st.executeQuery();
            while(rs.next()) {
                Transaction trans = fromResultSet(rs);
                transactions.add(trans);
            }

            rs.close();
            st.close();

            return transactions;
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    //TO DO: getTransactions by account and transactionType;
    public List<Transaction> getTransactionsByType(UUID accountId, String transactionType) {
        List<Transaction> transactions = new ArrayList<>();

        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM transactions WHERE account_id=? AND transaction_type=?");
            st.setString(1, accountId.toString());
            st.setString(2,transactionType);

            final ResultSet rs = st.executeQuery();
            int i = 0;
            while(rs.next()) {
                Transaction trans = fromResultSet(rs);
                transactions.add(trans);
                i++;
            }

            System.out.println("elements: " + i);

            rs.close();
            st.close();

            return transactions;
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            return null;
        }
    }


    @Override
    //TODO:Finish
    public List<Transaction> getTransactionsByCategory(UUID accountId, String category) {
        return Collections.emptyList();
    }

    @Override
    public Transaction getTransactionById(UUID transactionId) {
        Transaction transaction;

        try {
            final PreparedStatement st = persistentConnection.prepareStatement("SELECT * FROM transactions WHERE transaction_id=?");
            st.setString(1, transactionId.toString());

            final ResultSet rs = st.executeQuery();
            if(rs.next()){
                transaction = fromResultSet(rs);
            }else{
                //Does not exist
                transaction = null;
            }

            rs.close();
            st.close();

        }
        catch (SQLException e)
        {
            e.printStackTrace();
            transaction = null;
        }
        return transaction;
    }

    @Override
    public boolean insertTransaction(Transaction transaction) {
        boolean inserted = false;
        try {
            final PreparedStatement st = persistentConnection.prepareStatement("INSERT INTO transactions VALUES(?, ?, ?, ?, ?, ?, ?)");

            st.setString(1, transaction.getTransactionId().toString());
            st.setString(2, transaction.getAccountID().toString());
            st.setString(3, transaction.getCategory());
            st.setDouble(4,transaction.getAmount());
            String type;
            if(transaction.getTransactionType().equals(TransactionType.INCOME)){
                type = "INCOME";
            }else{
                type = "EXPENSE";
            }
            st.setString(5, type);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String formattedDate = transaction.getDate().format(formatter);
            st.setString(6, formattedDate);
            st.setString(7, transaction.getDescription());

            st.executeUpdate();
            inserted = true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return inserted;
    }

    @Override
    public boolean deleteTransaction(UUID transactionId) {
        try {
            final PreparedStatement sc = persistentConnection.prepareStatement("DELETE FROM transactions WHERE transaction_id = ?");
            sc.setString(1, transactionId.toString());
            sc.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
