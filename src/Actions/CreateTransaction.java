package Actions;

import DataModel.ExpenseModel;
import DataModel.TransactionModel;
import InMemoryDb.MyDb;

import java.util.InputMismatchException;
import java.util.Optional;

public class CreateTransaction {
    private static final MyDb dbInstance = new MyDb();
    private static final CreateGroup group = new CreateGroup();
    private static final CreateExpense expense = new CreateExpense();

    public TransactionModel createTransaction(String transaction_id, String expense_id, String user_id, String group_id, int amount){
        if(group.userExistInGroup(group_id, user_id))
        {
            // TODO: check expense_id is valid
            if(expense.getExpenseShare(user_id, expense_id).equals(amount)) {
                TransactionModel transaction = new TransactionModel(transaction_id, expense_id, user_id, amount);
                dbInstance.insertTransaction(transaction);
                return transaction;
            }
            else
                throw new InputMismatchException();
        }
        // TODO: proper exception handling
        else
            throw new InputMismatchException();
    }
}
