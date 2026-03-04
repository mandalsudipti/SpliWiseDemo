package DataModel;

import java.util.Map;

public class ExpenseModel {
    public String expense_id ;
    public String group_id ;
    public String owner_id ;
    public Integer total_amount ;
    public Map<String, Integer> expense_share ;
    public ExpenseState state ;

    public ExpenseModel(String expense_id, String group_id, String owner_id, Integer total_amount, Map<String, Integer> expense_share, ExpenseState state){
        this.expense_id = expense_id ;
        this.group_id = group_id ;
        this.owner_id = owner_id;
        this.total_amount = total_amount;
        this.expense_share = expense_share ;
        this.state = state ;
    }
}
