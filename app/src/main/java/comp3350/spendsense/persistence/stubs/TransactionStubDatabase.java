package comp3350.spendsense.persistence.stubs;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;

public class TransactionStubDatabase implements ITransactionDatabase {
    private static TransactionStubDatabase instance;
    private List<Transaction> transactions;

    public TransactionStubDatabase() {
        this.transactions = new ArrayList<>();

        addSampleTransaction("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454", "Salary", 3500.00, TransactionType.INCOME, LocalDateTime.of(2022, 2, 1, 9, 0), "Monthly salary credited");
        addSampleTransaction("9d9714bf-96b5-4371-986d-125f33769670", "Groceries", 120.75, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 5, 18, 30), "Bought groceries from Walmart");
        addSampleTransaction("00da8a4-3bab-4591-a5f0-8f644a6b8f7f", "Dining", 45.60, TransactionType.EXPENSE, LocalDateTime.of(2025, 2, 3, 20, 15), "Dinner at Italian Bistro");
        addSampleTransaction("aace1dbe-6dd1-4b6d-a7d8-28918a4006f2", "Online Shopping", 89.99, TransactionType.EXPENSE, LocalDateTime.of(2021, 2, 7, 14, 45), "Amazon purchase - headphones");
        addSampleTransaction("1c96a14f-3991-4a31-8717-309f888efee9", "Rent", 1200.00, TransactionType.EXPENSE, LocalDateTime.of(2020, 2, 1, 12, 0), "Paid monthly rent");
        addSampleTransaction("6d2edab4-2b46-425e-a002-7026b29ee011", "Utilities", 200.30, TransactionType.EXPENSE, LocalDateTime.of(2021, 2, 10, 10, 0), "Electricity and water bills");
        addSampleTransaction("e31b8a40-b909-4a87-9ea2-d17069046d6e", "Gym Membership", 50.00, TransactionType.EXPENSE, LocalDateTime.of(2020, 2, 2, 8, 0), "Monthly gym subscription");
        addSampleTransaction("37923b5a-f634-4149-887f-fc02ed7bea28", "Freelance Payment", 500.00, TransactionType.INCOME, LocalDateTime.of(2024, 2, 6, 17, 0), "Received payment for design project");
        addSampleTransaction("8e016149-39f0-43f9-a2de-4346271ad4af", "Car Repair", 300.00, TransactionType.EXPENSE, LocalDateTime.of(2024, 2, 4, 11, 0), "Fixed engine issues");
        addSampleTransaction("a515d2ad-10fd-4dce-8e4f-a4444b402f04", "Stock Investment", 1000.00, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 8, 13, 0), "Purchased tech stocks");
        addSampleTransaction("551f59e0-bfae-450a-b8a3-998086eee033", "Coffee", 5.50, TransactionType.EXPENSE, LocalDateTime.of(2022, 2, 5, 9, 30), "Morning coffee at Starbucks");
        addSampleTransaction("6141d5cc-0642-4e85-b09c-ef6c3475353e", "Gift Purchase", 60.00, TransactionType.EXPENSE, LocalDateTime.of(2021, 2, 9, 16, 45), "Bought a birthday gift");
        addSampleTransaction("9cee089f-e7f2-4a46-9a1a-590510d88e94", "Streaming Subscription", 15.99, TransactionType.EXPENSE, LocalDateTime.of(2022, 2, 1, 22, 0), "Netflix monthly subscription");
        addSampleTransaction("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454", "Concert Tickets", 150.00, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 10, 19, 0), "Booked tickets for a rock concert");
        addSampleTransaction("9d9714bf-96b5-4371-986d-125f33769670", "Gaming Subscription", 9.99, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 3, 20, 0), "Xbox Game Pass monthly fee");
        addSampleTransaction("00da8a4a-3bab-4591-a5f0-8f644a6b8f7f", "Pet Supplies", 35.45, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 4, 15, 30), "Bought food for my dog");
        addSampleTransaction("aace1dbe-6dd1-4b6d-a7d8-28918a4006f2", "Grocery Refund", 15.00, TransactionType.INCOME, LocalDateTime.of(2022, 2, 6, 10, 15), "Refund for a returned item");
        addSampleTransaction("1c96a14f-3991-4a31-8717-309f888efee9", "Phone Bill", 80.25, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 5, 12, 30), "Paid mobile phone bill");
        addSampleTransaction("6d2edab4-2b46-425e-a002-7026b29ee011", "Movie Night", 25.00, TransactionType.EXPENSE, LocalDateTime.of(2021, 2, 7, 21, 0), "Bought movie tickets");
    }

    public static TransactionStubDatabase getInstance() {
        if (instance == null)
            instance = new TransactionStubDatabase();

        return instance;
    }

    private void addSampleTransaction(String accountID, String category, double amount, TransactionType transactionType, LocalDateTime date, String description) {
        Transaction transaction = new Transaction(UUID.fromString(accountID), category, amount, transactionType, date, description);
        transaction.setId(UUID.randomUUID());
        transactions.add(transaction);
    }

    /************************************************************
     * Get a list of transactions associated with the given account
     *
     * @param accountId The account to find associated transactions
     * @return          A list of the transactions for the account
     ************************************************************/
    @Override
    public List<Transaction> getTransactionsByAccount(UUID accountId) {
        List<Transaction> accTrans = new ArrayList<>();

        // Iterate through all transactions to find ones for this account
        for (Transaction transaction : transactions)
            if (transaction.getAccountID().equals(accountId))
                accTrans.add(transaction);

        // Return the list of transactions
        return accTrans;
    }

    /************************************************************
     * Gets a list of transactions of a certain type associated with the account
     *
     * @param accountId Account the transactions are associated with
     * @param category  Category of the transactions to look for
     * @return          A list of the transactions of that category for the account
     ************************************************************/
    @Override
    public List<Transaction> getTransactionsByCategory(UUID accountId, String category) {
        List<Transaction> accTrans = new ArrayList<>();

        // Iterate through all transactions to find the ones with the category and account
        for (Transaction transaction : transactions)
            if(transaction.getAccountID().equals(accountId) && transaction.getCategory().equalsIgnoreCase(category))
                accTrans.add(transaction);

        // Returns the list of transactions
        return accTrans;
    }

    /************************************************************
     * Get the transactions for a certain transaction type
     *
     * @param accountId    The id of the transaction to look for
     * @param type          The type of transaction, income or expense
     * @return      The transaction if found, null otherwise
     ************************************************************/
    public List<Transaction> getTransactionsByType(UUID accountId, String type) {
        List<Transaction> accTrans = new ArrayList<>();

        TransactionType filter = null;
        if(type.equalsIgnoreCase("INCOME"))
        {
            filter = TransactionType.INCOME;
        }
        else if(type.equalsIgnoreCase("EXPENSE"))
        {
            filter = TransactionType.EXPENSE;
        }
        // Iterate through all transactions to find the ones with the category and account
        for (Transaction transaction : transactions)
            if(transaction.getAccountID().equals(accountId) && transaction.getTransactionType() == filter)
                accTrans.add(transaction);

        // Returns the list of transactions
        return accTrans;
    }

    /************************************************************
     * Get the transaction as specified by its id
     *
     * @param id    The id of the transaction to look for
     * @return      The transaction if found, null otherwise
     ************************************************************/
    @Override
    public Transaction getTransactionById(UUID id) {
        // Iterate through all transactions until the specified transaction is found
        for (Transaction transaction : transactions)
            if (transaction.getTransactionId().equals(id))
                return transaction;

        // Return null if transaction is not found
        return null;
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
        if (transaction == null)
            return false;

        if (transaction.getTransactionId() == null)
            transaction.setId(UUID.randomUUID());

        // Add transaction to list of transactions
        transactions.add(transaction);
        return true;
    }

    /************************************************************
     * Find the given transaction and delete it
     *
     * @param id    The transaction to be deleted
     * @return      True if the transaction is deleted, false if the transaction does not exist
     ************************************************************/
    @Override
    public boolean deleteTransaction(UUID id) {
        // Iterate through all transactions until the specified transaction if found
        for (int i = 0; i < transactions.size(); i++)
            if (transactions.get(i).getTransactionId().equals(id)) {
                transactions.remove(i);
                return true;
            }

        // If the transaction is not found
        return false;
    }
}
