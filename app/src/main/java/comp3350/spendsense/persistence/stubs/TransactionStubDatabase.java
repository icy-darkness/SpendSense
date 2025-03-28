package comp3350.spendsense.persistence.stubs;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.enums.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;
import comp3350.spendsense.presentation.configs.StringLiteralsPresentation;

public class TransactionStubDatabase implements ITransactionDatabase {
    private static TransactionStubDatabase instance;
    private List<Transaction> transactions;
    private int count = 19;

    public TransactionStubDatabase() {
        this.transactions = new ArrayList<>();

        addSampleTransaction(1,1, "Salary", 3500.00, TransactionType.INCOME, LocalDateTime.of(2022, 2, 1, 9, 0), "Monthly salary credited");
        addSampleTransaction(2,2, "Groceries", 120.75, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 5, 18, 30), "Bought groceries from Walmart");
        addSampleTransaction(3,3, "Dining", 45.60, TransactionType.EXPENSE, LocalDateTime.of(2025, 2, 3, 20, 15), "Dinner at Italian Bistro");
        addSampleTransaction(4,4, "Online Shopping", 89.99, TransactionType.EXPENSE, LocalDateTime.of(2021, 2, 7, 14, 45), "Amazon purchase - headphones");
        addSampleTransaction(5,5, "Rent", 1200.00, TransactionType.EXPENSE, LocalDateTime.of(2020, 2, 1, 12, 0), "Paid monthly rent");
        addSampleTransaction(6,6, "Utilities", 200.30, TransactionType.EXPENSE, LocalDateTime.of(2021, 2, 10, 10, 0), "Electricity and water bills");
        addSampleTransaction(7,7, "Gym Membership", 50.00, TransactionType.EXPENSE, LocalDateTime.of(2020, 2, 2, 8, 0), "Monthly gym subscription");
        addSampleTransaction(8,8, "Freelance Payment", 500.00, TransactionType.INCOME, LocalDateTime.of(2024, 2, 6, 17, 0), "Received payment for design project");
        addSampleTransaction(9,9, "Car Repair", 300.00, TransactionType.EXPENSE, LocalDateTime.of(2024, 2, 4, 11, 0), "Fixed engine issues");
        addSampleTransaction(10,10, "Stock Investment", 1000.00, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 8, 13, 0), "Purchased tech stocks");
        addSampleTransaction(11,11, "Coffee", 5.50, TransactionType.EXPENSE, LocalDateTime.of(2022, 2, 5, 9, 30), "Morning coffee at Starbucks");
        addSampleTransaction(12,12, "Gift Purchase", 60.00, TransactionType.EXPENSE, LocalDateTime.of(2021, 2, 9, 16, 45), "Bought a birthday gift");
        addSampleTransaction(13,1, "Streaming Subscription", 15.99, TransactionType.EXPENSE, LocalDateTime.of(2022, 2, 1, 22, 0), "Netflix monthly subscription");
        addSampleTransaction(14,2, "Concert Tickets", 150.00, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 10, 19, 0), "Booked tickets for a rock concert");
        addSampleTransaction(15,3, "Gaming Subscription", 9.99, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 3, 20, 0), "Xbox Game Pass monthly fee");
        addSampleTransaction(16,4, "Pet Supplies", 35.45, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 4, 15, 30), "Bought food for my dog");
        addSampleTransaction(17, 5,"Grocery Refund", 15.00, TransactionType.INCOME, LocalDateTime.of(2022, 2, 6, 10, 15), "Refund for a returned item");
        addSampleTransaction(18,6, "Phone Bill", 80.25, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 5, 12, 30), "Paid mobile phone bill");
        addSampleTransaction(19,7, "Movie Night", 25.00, TransactionType.EXPENSE, LocalDateTime.of(2021, 2, 7, 21, 0), "Bought movie tickets");
    }

    public static TransactionStubDatabase getInstance() {
        if (instance == null)
            instance = new TransactionStubDatabase();

        return instance;
    }

    private void addSampleTransaction(int id, int accountID, String category, double amount, TransactionType transactionType, LocalDateTime date, String description) {
        Transaction transaction = new Transaction(accountID, category, amount, transactionType, date, description);
        transaction.setId(id);
        transactions.add(transaction);
    }

    /************************************************************
     * Get a list of transactions associated with the given account
     *
     * @param accountId The account to find associated transactions
     * @return          A list of the transactions for the account
     ************************************************************/
    @Override
    public List<Transaction> getTransactionsByAccount(int accountId) {
        List<Transaction> accTrans = new ArrayList<>();

        // Iterate through all transactions to find ones for this account
        for (Transaction transaction : transactions) {
            if (transaction.getAccountID() == accountId) {
                accTrans.add(transaction);
            }
        }

        // Return the list of transactions
        return accTrans;
    }

    /************************************************************
     * Get the transactions for a certain transaction type
     *
     * @param accountId    The id of the transaction to look for
     * @param type          The type of transaction, income or expense
     * @return      The transaction if found, null otherwise
     ************************************************************/
    public List<Transaction> getTransactionsByType(int accountId, String type) {
        List<Transaction> accTrans = new ArrayList<>();

        TransactionType filter = null;
        if(type.equalsIgnoreCase(StringLiteralsPresentation.INC))
        {
            filter = TransactionType.INCOME;
        }
        else if(type.equalsIgnoreCase(StringLiteralsPresentation.EXP))
        {
            filter = TransactionType.EXPENSE;
        }
        // Iterate through all transactions to find the ones with the category and account
        for (Transaction transaction : transactions)
            if(transaction.getAccountID() == accountId && transaction.getTransactionType() == filter)
                accTrans.add(transaction);

        // Returns the list of transactions
        return accTrans;
    }


    /************************************************************
     * Inserts a new transaction into list of transactions
     *
     * @param transaction   The transaction to be added
     * @return              True if the transaction is successfully added, false if the transaction is null or if it already exists
     ************************************************************/
    @Override
    public boolean insertTransaction(Transaction transaction) {
        // Check if the given transaction is not null and that the transaction doesn't already exist.
        boolean result = false;

        if (transaction != null) {
            count++;
            transaction.setId(count);
            transactions.add(transaction);

            result = true;
        }

        return result;
    }

    /************************************************************
     * Find the given transaction and delete it
     *
     * @param id    The transaction to be deleted
     * @return      True if the transaction is deleted, false if the transaction does not exist
     ************************************************************/
    @Override
    public boolean deleteTransaction(int id) {
        // Iterate through all transactions until the specified transaction if found
        boolean result = false;

        for (int i = 0; i < transactions.size(); i++) {
            if (transactions.get(i).getTransactionId() == id) {
                transactions.remove(i);
                result = true;
            }
        }

        return result;
    }
}
