import Actions.CreateExpense;
import Actions.CreateGroup;
import Actions.CreateTransaction;
import Actions.CreateUser;
import DataModel.*;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");

        CreateUser obj = new CreateUser();
        UserModel user1 = obj.createUser("username1" , "userid1" , "email1", "phonenum1");
        UserModel user2 = obj.createUser("username2", "userid2" , "email2", "phonenum2");
        UserModel user3 = obj.createUser("username3", "userid3", "email3", "phonenum3");
//        System.out.println(user1.user_id);
//        System.out.println(user2.user_id);
//        System.out.println(user3.user_id);

        CreateGroup groupObj = new CreateGroup();
        List<String> user_id_list = Arrays.asList("userid1" , "userid2", "userid3");
        GroupModel group = groupObj.createGroup("group_id1", "first group", user_id_list );
       // System.out.println("new group created "+group.group_id);

        CreateExpense expenseObj = new CreateExpense();
        Map<String, Integer> expense_share = new HashMap<>() ;
        expense_share.put("userid2", 100);
        expense_share.put("userid3", 200);
        ExpenseModel expense = expenseObj.createExpense("expense_id1" , group.group_id,
                "userid1",300, expense_share, SplitStrategy.RAW_AMOUNT);
        //System.out.println("new expense created " + expense.expense_id);


        CreateTransaction transactionObj = new CreateTransaction();
        TransactionModel transaction1 =  transactionObj.createTransaction("transaction_id1" ,
                expense.expense_id, "userid2", group.group_id, 100);
        System.out.println("transaction created " + transaction1.transaction_id);
        System.out.println(expense.expense_share.get("userid2"));
    }
}