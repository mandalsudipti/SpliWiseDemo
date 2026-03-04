package DataModel;

public class UserModel {
    public String user_name ;
    public String user_id ;
    public String email ;
    public String phone_no ;

    public UserModel(String user_name , String user_id, String email, String phone_no){
        this.user_name = user_name ;
        this.user_id = user_id ;
        this.email = email ;
        this.phone_no = phone_no ;
    }
}
