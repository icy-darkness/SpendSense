package comp3350.spendsense.persistence.stubs;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.TransactionType;
import comp3350.spendsense.persistence.ITransactionDatabase;

public class TransactionStubDatabase implements ITransactionDatabase {
    private List<Transaction> transactions;

    public TransactionStubDatabase() {
        this.transactions = new ArrayList<>();

        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"), "Salary", 3500.00, TransactionType.INCOME, LocalDateTime.of(2022, 2, 1, 9, 0), "Monthly salary credited"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("9d9714bf-96b5-4371-986d-125f33769670"), "Groceries", 120.75, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 5, 18, 30), "Bought groceries from Walmart"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("00da8a4a-3bab-4591-a5f0-8f644a6b8f7f"), "Dining", 45.60, TransactionType.EXPENSE, LocalDateTime.of(2025, 2, 3, 20, 15), "Dinner at Italian Bistro"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("aace1dbe-6dd1-4b6d-a7d8-28918a4006f2"), "Online Shopping", 89.99, TransactionType.EXPENSE, LocalDateTime.of(2021, 2, 7, 14, 45), "Amazon purchase - headphones"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("1c96a14f-3991-4a31-8717-309f888efee9"), "Rent", 1200.00, TransactionType.EXPENSE, LocalDateTime.of(2020, 2, 1, 12, 0), "Paid monthly rent"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("6d2edab4-2b46-425e-a002-7026b29ee011"), "Utilities", 200.30, TransactionType.EXPENSE, LocalDateTime.of(2021, 2, 10, 10, 0), "Electricity and water bills"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("e31b8a40-b909-4a87-9ea2-d17069046d6e"), "Gym Membership", 50.00, TransactionType.EXPENSE, LocalDateTime.of(2020, 2, 2, 8, 0), "Monthly gym subscription"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("37923b5a-f634-4149-887f-fc02ed7bea28"), "Freelance Payment", 500.00, TransactionType.INCOME, LocalDateTime.of(2024, 2, 6, 17, 0), "Received payment for design project"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("8e016149-39f0-43f9-a2de-4346271ad4af"), "Car Repair", 300.00, TransactionType.EXPENSE, LocalDateTime.of(2024, 2, 4, 11, 0), "Fixed engine issues"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("a515d2ad-10fd-4dce-8e4f-a4444b402f04"), "Stock Investment", 1000.00, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 8, 13, 0), "Purchased tech stocks"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("551f59e0-bfae-450a-b8a3-998086eee033"), "Coffee", 5.50, TransactionType.EXPENSE, LocalDateTime.of(2022, 2, 5, 9, 30), "Morning coffee at Starbucks"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("6141d5cc-0642-4e85-b09c-ef6c3475353e"), "Gift Purchase", 60.00, TransactionType.EXPENSE, LocalDateTime.of(2021, 2, 9, 16, 45), "Bought a birthday gift"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("9cee089f-e7f2-4a46-9a1a-590510d88e94"), "Streaming Subscription", 15.99, TransactionType.EXPENSE, LocalDateTime.of(2022, 2, 1, 22, 0), "Netflix monthly subscription"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("f8c3de3d-1fea-4d7c-a8b0-29f63c4c3454"), "Concert Tickets", 150.00, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 10, 19, 0), "Booked tickets for a rock concert"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("9d9714bf-96b5-4371-986d-125f33769670"), "Gaming Subscription", 9.99, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 3, 20, 0), "Xbox Game Pass monthly fee"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("00da8a4a-3bab-4591-a5f0-8f644a6b8f7f"), "Pet Supplies", 35.45, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 4, 15, 30), "Bought food for my dog"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("aace1dbe-6dd1-4b6d-a7d8-28918a4006f2"), "Grocery Refund", 15.00, TransactionType.INCOME, LocalDateTime.of(2022, 2, 6, 10, 15), "Refund for a returned item"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("1c96a14f-3991-4a31-8717-309f888efee9"), "Phone Bill", 80.25, TransactionType.EXPENSE, LocalDateTime.of(2023, 2, 5, 12, 30), "Paid mobile phone bill"));
        transactions.add(new Transaction(UUID.randomUUID(), UUID.fromString("6d2edab4-2b46-425e-a002-7026b29ee011"), "Movie Night", 25.00, TransactionType.EXPENSE, LocalDateTime.of(2021, 2, 7, 21, 0), "Bought movie tickets"));
    }

        @Override
    public List<Transaction> getAllTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    @Override
    public Transaction insertTransaction(Transaction t) {
        transactions.add(t);
        return t;
    }

    @Override
    public Transaction updateTransaction(Transaction t) {
        int index;

        index = transactions.indexOf(t);
        if (index >= 0)
        {
            transactions.set(index, t);
        }
        return t;
    }

    @Override
    public void deleteTransaction(Transaction t) {
        int index;

        index = transactions.indexOf(t);
        if (index >= 0)
        {
            transactions.remove(index);
        }
    }
}
