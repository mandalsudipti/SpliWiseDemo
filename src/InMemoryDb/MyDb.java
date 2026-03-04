package InMemoryDb;

import DataModel.ExpenseModel;
import DataModel.GroupModel;
import DataModel.TransactionModel;
import DataModel.UserModel;
import jdk.nashorn.internal.ir.annotations.Immutable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Map;

public class MyDb {

    public List<UserModel> users = new ArrayList<>();
    public List<GroupModel> groups = new ArrayList<>() ;
    public List<ExpenseModel> expenses = new ArrayList<>() ;
    public List<TransactionModel> transactions = new ArrayList<>() ;

    public void insertUser(UserModel user){
        users.add(user) ;
    }

    public Optional<UserModel> getUser(String id){
        return users.stream().filter(user -> Objects.equals(user.user_id, id)).findFirst();
    }

    public void insertGroup(GroupModel group){
        groups.add(group);
    }

    public Optional<GroupModel> getGroup(String id){
        return groups.stream().filter(group -> group.group_id.equals(id)).findFirst();
    }

    public void insertExpense(ExpenseModel expense){
        expenses.add(expense);
    }

    public Optional<ExpenseModel> getExpense(String expense_id){
        System.out.println("*** " + expense_id + " list size " + expenses.size());
        expenses.forEach(x -> System.out.println("*** expense id " + x.expense_id));
        Optional<ExpenseModel> ex = expenses.stream().filter(x -> x.expense_id.equals(expense_id)).findFirst();
        System.out.println("*** " + expense_id + " list size " + expenses.size());
        System.out.println("--------------");
        return ex;
    }

    public void insertTransaction(TransactionModel transaction){
        transactions.add(transaction);

        // update expense --> delete expense if everyone is settled
        Optional<ExpenseModel> expense = getExpense(transaction.expense_id);
        if(expense.isPresent() && expense.get().expense_share.containsKey(transaction.user_id)){
            Map<String,Integer> mp = expense.get().expense_share ;
            mp.replace(transaction.user_id, mp.get(transaction.user_id) - transaction.amount);
            ExpenseModel newExpense = expense.get();
            newExpense.expense_share = mp ;
            this.expenses.remove(expense.get());

            boolean has_balance = mp.entrySet().stream().anyMatch(k -> k.getValue() > 0);
            if(has_balance){
                this.expenses.add(newExpense);
            }
        }
    }
}
