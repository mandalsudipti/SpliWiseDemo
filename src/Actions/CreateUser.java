package Actions;

import DataModel.UserModel;
import InMemoryDb.MyDb;

import java.util.Optional;

public class CreateUser {
    private static final MyDb dbInstance = new MyDb();

    public UserModel createUser(String user_name , String user_id, String email, String phone_no){
        UserModel user = new UserModel(user_name , user_id , email, phone_no);
        dbInstance.insertUser(user);
        return user ;
    }

    public Optional<UserModel> getUser(String user_id){
        return dbInstance.getUser(user_id);
    }
}
