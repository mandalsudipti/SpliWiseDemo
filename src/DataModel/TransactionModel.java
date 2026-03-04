package DataModel;

public class TransactionModel {
    public String transaction_id ;
    public String expense_id ;
    public String user_id ;
    public int amount ;

    public TransactionModel(String transaction_id, String expense_id, String user_id, int amount){
        this.amount = amount ;
        this.transaction_id = transaction_id;
        this.expense_id = expense_id ;
        this.user_id = user_id ;
    }
}
