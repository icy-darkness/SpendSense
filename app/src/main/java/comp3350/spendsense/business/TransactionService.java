package comp3350.spendsense.business;
import java.util.List;
import java.util.UUID;
import  java.time.LocalDateTime;

import comp3350.spendsense.objects.Account;
import comp3350.spendsense.objects.Transaction;
import comp3350.spendsense.objects.TransactionType;
import comp3350.spendsense.persistence.stubs.TransactionStubDatabase;

public class TransactionService implements ITransactionService{
    private TransactionStubDatabase db = new TransactionStubDatabase();

    public TransactionService()
    {

    }

    //public void createTransaction(UUID accountID, String category, double amount, TransactionType transactionType, LocalDateTime date, String description) {
        // Transaction newTrans = new Transaction(accountID, category, amount, transactionType, date, description);

        //THe following code returns a value
        //boolean insert = db.insertTransaction(newTrans);
//        if(!insert)
//        {
//            //throws error
//        }

    //}
    @Override
    public void addTransaction(Transaction trans)
    {
        //Connects with the StubDatabase to add a transaction object
        //insert a "new" node into the stub database
        boolean insert = db.insertTransaction(trans);

//        if(!insert)
//        {
//            //throws error
//        }
    }
    @Override
    public void deleteTransaction(UUID transactionID)
    {
        //deletes a transaction from the stub database so possibly calls
        // probably just use a .delete()?
        boolean insert = db.deleteTransaction(transactionID);
        //        if(!insert)
//        {
//            //throws error
//        }
    }

    @Override
    public List<Transaction> getAccountTrans(UUID accountID)
    {
        return db.getTransactionsByAccount(accountID);

    }

    //there's no current reason to update a transaction in this iteration

}
