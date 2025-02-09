package comp3350.spendsense.business;
import java.util.UUID;
import  java.time.LocalDateTime;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.TransactionType;

public class TransactionService implements ITransactionService{

    public void createTransaction(UUID accountID, String category, double amount, TransactionType transactionType, LocalDateTime date, String description) {
    Transaction newTrans = new Transaction(accountID, category, amount, transactionType, date, description);
    }
    @Override
    public void addTransaction(Transaction trans)
    {
        //Connects with the StubDatabase to add a transaction object
        //insert a "new" node into the stub database
    }
    @Override
    public void deleteTransaction(UUID transactionID)
    {
        //deletes a transaction from the stub database so possibly calls
        // probably just use a .delete()?
    }

    @Override
    public Account getAccountTrans(UUID accountID)
    {
        //returns an account object from the respective stub
        //.get() ??
        return null;
    }

    //there's no current reason to update a transaction in this iteration
    //since a transaction works as a "history" or "log"
}
