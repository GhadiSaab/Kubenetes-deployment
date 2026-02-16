package xyz.lange.do3.users.repo;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import xyz.lange.do3.core.model.OpenId;
import xyz.lange.do3.core.model.User;
import xyz.lange.do3.users.model.UserPsql;

import java.util.ArrayList;
import java.util.List;


@ApplicationScoped
public class UserRepo implements PanacheRepositoryBase<UserPsql, String> {

    @ConfigProperty(name = "admin.password")
    String adminPassword;

    public boolean deleteUser(String id) {
        return deleteById(id);
    }

    public OpenId login(String grantType, String username, String password, String refreshToken, String accessToken) {
        if(username.equals("admin")) {
            if(password.equals(adminPassword)) {
                OpenId  openId = new OpenId();
                openId.setAccess_token("OK ADMIN !");
                return  openId;
            }else {
                return  null;
            }
        }
        List<User> users = getUsers();
        for(User user : users) {
            if(user.getEmail().equals(username) && user.getPassword().equals(password)) {
                OpenId  openId = new OpenId();
                openId.setAccess_token("OK !");
                return  openId;
            }
        }
        return null;
    }

    public boolean writeUsers(List<User> users) {
        try {
            List<UserPsql> userPsqls = new ArrayList<>();
            for (User user : users) {
                UserPsql userPsql = new UserPsql();
                userPsql.setId(user.getId());
                userPsql.setFirstName(user.getFirstName());
                userPsql.setLastName(user.getLastName());
                userPsql.setPassword(user.getPassword());
                userPsqls.add(userPsql);
                deleteUser(user.getId());
            }
            persist(userPsqls);
            return true;
        } catch (Exception e) {
            Log.error(e);
            return false;
        }
    }

    public List<User> getUsers() {
        List<UserPsql> list = findAll().list();
        List<User> users = new ArrayList<>();
        for (UserPsql userPsql : list) {
            User user = new User();
            user.setId(userPsql.getId());
            user.setFirstName(userPsql.getFirstName());
            user.setLastName(userPsql.getLastName());
            user.setEmail(userPsql.getEmail());
        }
        return users;
    }
}
