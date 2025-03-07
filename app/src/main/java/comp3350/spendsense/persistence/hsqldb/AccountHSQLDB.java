package comp3350.spendsense.persistence.hsqldb;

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

    public AccountHSQLDB(final String dbPath) {
        this.dbPath = dbPath;
    }

    private Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    private Account fromResultSet(final ResultSet rs) throws SQLException {
        final String id = rs.getString("id");
        final String username = rs.getString("username");
        final String password = rs.getString("password");
        final String createdAt = rs.getString("createdAt");
        final double balance = rs.getDouble("balance");

        //Change format depending on what we want
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime created = LocalDateTime.parse(createdAt, formatter);
        Account acc = new Account(username, password, balance, created);
        acc.setId(UUID.fromString(id));
        return acc;
    }

    @Override
    public Account getAccountById(UUID id) {
        final Account account;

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

            return account;
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Account getAccountByUsername(String username) {
        Account account;

        try (Connection c = connection()) {
            PreparedStatement st = c.prepareStatement("SELECT * FROM accounts WHERE username = ?");
            st.setString(1, username);

            ResultSet rs = st.executeQuery();
            if(rs.next()){
                account =fromResultSet(rs);
            }else{
                //Does not exist
                account = null;
            }

            rs.close();
            st.close();

            return account;
        }
        catch (SQLException e)
        {
           e.printStackTrace();
           return null;
        }
    }

    @Override
    public List<Account> getAllAccounts() {
        final List<Account> accounts = new ArrayList<>();

        try (final Connection c = connection()) {
            final PreparedStatement st = c.prepareStatement("SELECT * FROM accounts");
            final ResultSet rs = st.executeQuery();
            while (rs.next()) {
                final Account account = fromResultSet(rs);
                accounts.add(account);
            }
            rs.close();
            st.close();

            return accounts;
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean insertAccount(Account account) {
        boolean inserted = true;
        final List<Account> accounts = getAllAccounts();

        for(Account acc : accounts){
            if (acc.getId().equals(account.getId())) {
                inserted = false;
                break;
            }
        }

        if(inserted) {
            try (final Connection c = connection()) {
                final PreparedStatement st = c.prepareStatement("INSERT INTO accounts VALUES(?, ?, ?, ?, ?)");
                st.setString(1, account.getId().toString());
                st.setString(2, account.getUsername());
                st.setString(3, account.getPassword());
                st.setDouble(4, account.getBalance());
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                String formattedDate = LocalDateTime.now().format(formatter);
                st.setString(5, formattedDate);


                st.executeUpdate();

            } catch (SQLException e) {
                e.printStackTrace();
                inserted = false;
            }
        }
        return inserted;
    }

    @Override
    public boolean deleteAccount(UUID id) {
        try (final Connection c = connection()) {
            final PreparedStatement sc = c.prepareStatement("DELETE FROM accounts WHERE id = ?");
            sc.setString(1, id.toString());
            sc.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
