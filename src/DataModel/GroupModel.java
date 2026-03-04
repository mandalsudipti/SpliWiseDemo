package DataModel;

import java.util.List;

public class GroupModel {
    public String group_id ;
    public String group_name ;
    public List<UserModel> users ;

    public GroupModel(String group_id, String group_name, List<UserModel> users){
        this.group_id = group_id ;
        this.group_name = group_name ;
        this.users = users ;
    }
}
