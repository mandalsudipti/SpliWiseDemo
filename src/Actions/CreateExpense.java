package Actions;

import DataModel.ExpenseModel;
import DataModel.ExpenseState;
import DataModel.SplitStrategy;
import InMemoryDb.MyDb;

import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

public class CreateExpense {
    private static final MyDb dbInstance = new MyDb();

    public ExpenseModel createExpense(String expense_id, String group_id, String owner_id, Integer total_amount, Map<String,Integer> expense_share,
                                      SplitStrategy strategy){
        /* TODO: compute expense according to strategy */
        /* TODO: check whether group id is valid or not*/
        ExpenseModel expense =  new ExpenseModel(expense_id, group_id, owner_id, total_amount, expense_share, ExpenseState.UNSETTLED);
        dbInstance.insertExpense(expense);
        return expense;
    }

    public Integer getExpenseShare(String user_id, String expense_id){
        Optional<ExpenseModel> expense = dbInstance.getExpense(expense_id);
        if(expense.isPresent()){
            return expense.get().expense_share.get(user_id);
        }
        else
            throw new NoSuchElementException("expense share not correct");
    }
}
