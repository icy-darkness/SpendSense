package comp3350.spendsense.persistence.hsqldb;

import android.util.Log;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


import comp3350.spendsense.objects.Account;
import comp3350.spendsense.persistence.IAccountDatabase;

public class AccountHSQLDB implements IAccountDatabase {

    private final String dbPath;

    /**************************************************
     * Builds an instance of AccountHSQLDB
     *
     * @param dbPath path where the database is
     **************************************************/
    public AccountHSQLDB(final String dbPath) {
        this.dbPath = dbPath;
    }

    /**************************************************
     * Gets connection to the HSQLDB
     **************************************************/
    private Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    /**************************************************
     * Converts data from result set into an Account object
     *
     * @param rs  The result set given
     * @return returns an Account object with result set data
     **************************************************/
    private Account fromResultSet(final ResultSet rs) throws SQLException {
        final String username = rs.getString("username");
        final String password = rs.getString("password");
        final String createdAt = rs.getString("createdAt");
        final double balance = rs.getDouble("balance");
        final String id = rs.getString("id");
        //Change format depending on what we want
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime created = LocalDateTime.parse(createdAt, formatter);
        Account acc = new Account(username, password, balance, created);
        acc.setId(UUID.fromString(id));
        return acc;
    }
    /**************************************************
     * Attempts to log in a user with the provided credentials.
     *
     * @param id   userid
     * @return     returns Account of id if successful, else null
     **************************************************/
    @Override
    public Account getAccountById(UUID id) {
        Account account = null;

        try (final Connection c = connection()) {
            final PreparedStatement st = c.prepareStatement("SELECT * FROM accounts WHERE id=?");
            st.setString(1, id.toString());

            final ResultSet rs = st.executeQuery();
            if(rs.next()){
                account =fromResultSet(rs);
            }else{
                //Does not exist
                account = null;
            }

            rs.close();
            st.close();
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            account = null;
        }

        return account;
    }

    /**************************************************
     * Attempts to log in a user with the provided credentials.
     *
     * @param username   username used to look for account
     * @return     returns Account of username if successful, else null
     **************************************************/
    @Override
    public Account getAccountByUsername(String username) {
        Account account = null;

        try (Connection c = connection()) {
            PreparedStatement st = c.prepareStatement("SELECT * FROM accounts WHERE username = ?");
            st.setString(1, username);

            ResultSet rs = st.executeQuery();
            if(rs.next()){
                account = fromResultSet(rs);
            }else{
                //Does not exist
                account = null;
            }

            rs.close();
            st.close();
        }
        catch (SQLException e)
        {
           e.printStackTrace();
           account = null;
        }

        return account;
    }

    /**************************************************
     * Gets a list of all Accounts in the database
     *
     * @return     returns a list of all accounts
     **************************************************/
    @Override
    public List<Account> getAllAccounts() {
        List<Account> accounts = new ArrayList<>();

        try (final Connection c = connection()) {
            final PreparedStatement st = c.prepareStatement("SELECT * FROM accounts");
            final ResultSet rs = st.executeQuery();
            while (rs.next()) {
                final Account account = fromResultSet(rs);
                accounts.add(account);
            }
            rs.close();
            st.close();
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            accounts = null;
        }

        return accounts;
    }

    /**************************************************
     * Inserts the account provided into the database
     *
     * @param account Account to be inserted
     * @return        returns true if successful, else false
     **************************************************/
    @Override
    public boolean insertAccount(Account account) {
        boolean inserted = true;

        if(inserted) {
            try (final Connection c = connection()) {
                final PreparedStatement st = c.prepareStatement("INSERT INTO accounts VALUES(?, ?, ?, ?, ?)");

                st.setString(1, account.getId().toString());
                st.setString(2, account.getUsername());
                st.setString(3, account.getPassword());
                st.setDouble(4, account.getBalance());
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                String formattedDate = LocalDateTime.now().format(formatter);
                //Log.d("FormattedDate", "Formatted Date: " + formattedDate);  // Debugging line
                st.setString(5, formattedDate);


                st.executeUpdate();

            } catch (SQLException e) {
                e.printStackTrace();
                inserted = false;
            }
        }
        return inserted;
    }

    /**************************************************
     * Delete the account provided from the database
     *
     * @param id  id of account to be deleted
     * @return    returns true if successful, else false
     **************************************************/
    @Override
    public boolean deleteAccount(UUID id) {
        boolean result = false;

        try (final Connection c = connection()) {
            final PreparedStatement sc = c.prepareStatement("DELETE FROM accounts WHERE id = ?");
            sc.setString(1, id.toString());
            sc.executeUpdate();
            result = true;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
}
