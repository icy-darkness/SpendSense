package comp3350.spendsense.persistence.hsqldb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import comp3350.spendsense.business.configs.TimeConfig;
import comp3350.spendsense.objects.Account;
import comp3350.spendsense.persistence.IAccountDatabase;
import comp3350.spendsense.persistence.hsqldb.config.HSQLDBconfig;
import comp3350.spendsense.persistence.hsqldb.exceptions.PersistenceException;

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
        return DriverManager.getConnection(HSQLDBconfig.URL + dbPath + HSQLDBconfig.SHUTDOWN, HSQLDBconfig.USER, HSQLDBconfig.PASS);
    }

    /**************************************************
     * Converts data from result set into an Account object
     *
     * @param rs  The result set given
     * @return returns an Account object with result set data
     **************************************************/
    private Account fromResultSet(final ResultSet rs) throws SQLException {
        final String username = rs.getString(HSQLDBconfig.USERNAME);
        final String password = rs.getString(HSQLDBconfig.PASSWORD);
        final String createdAt = rs.getString(HSQLDBconfig.CREATED_AT);
        final double balance = rs.getDouble(HSQLDBconfig.BALANCE);
        final int id = rs.getInt(HSQLDBconfig.ID);
        //Change format depending on what we want
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(TimeConfig.DATE_FORMAT);
        LocalDateTime created = LocalDateTime.parse(createdAt, formatter);
        Account acc = new Account(username, password, balance, created);
        acc.setID(id);
        return acc;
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
            }

            rs.close();
            st.close();
        }
        catch (SQLException e) {
            throw new PersistenceException(e);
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
            throw new PersistenceException(e);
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
        boolean inserted = false;

        try (final Connection c = connection()) {
            final PreparedStatement st = c.prepareStatement("INSERT INTO accounts (USERNAME, PASSWORD, BALANCE, CREATEDAT) VALUES(?, ?, ?, ?)");

            st.setString(1, account.getUsername());
            st.setString(2, account.getPassword());
            st.setDouble(3, account.getBalance());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(TimeConfig.DATE_FORMAT);
            String formattedDate = LocalDateTime.now().format(formatter);
            st.setString(4, formattedDate);

            st.executeUpdate();
            inserted = true;
        } catch (SQLException e) {
            throw new PersistenceException(e);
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
    public boolean deleteAccount(int id) {
        boolean result = false;

        try (final Connection c = connection()) {
            final PreparedStatement sc = c.prepareStatement("DELETE FROM accounts WHERE id = ?");
            sc.setInt(1, id);
            sc.executeUpdate();
            result = true;
        } catch (SQLException e) {
            throw new PersistenceException(e);
        }

        return result;
    }
}
