package Actions;

import DataModel.GroupModel;
import DataModel.UserModel;
import InMemoryDb.MyDb;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class CreateGroup {
    private static final CreateUser createUser = new CreateUser();
    private static final MyDb dbInstance = new MyDb();

    public GroupModel createGroup(String group_id, String group_name, List<String> user_ids){
        List<UserModel> users = new ArrayList<>();

        user_ids.forEach(id -> {
            Optional<UserModel> user = createUser.getUser(id);
            if(user.isPresent())
                users.add(user.get());
        });

        GroupModel group = new GroupModel(group_id, group_name, users);
        dbInstance.insertGroup(group);
        return group;
    }

    public boolean userExistInGroup(String group_id, String user_id){
        Optional<GroupModel> group = dbInstance.getGroup(group_id);
        if(group.isPresent()){
            return group.get().users.stream().anyMatch(user -> Objects.equals(user.user_id, user_id));
        }
        return false ;
    }
}
