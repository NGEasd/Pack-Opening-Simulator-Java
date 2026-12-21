package backend.service;

import backend.model.User;
import backend.repository.UserRepository;

import java.util.Objects;

public class UserServices {
    private static final UserRepository ur = new UserRepository();
    public static User login(String uname, String passwd){
        User u;
        if ((u = ur.getByUsername(uname)) == null){
            System.out.println("UserService: Username not found!");
            return null;
        }

        // verifying password
        if (!Objects.equals(u.getPassword(), passwd)){
            System.out.println("UserService: Passwords doesnt match!");
            return null;
        }

        return u;
    }

    public static Boolean register(String uname, String passwd){

        // new (not empty) username and not empty password
        if (ur.getByUsername(uname) == null && !uname.isEmpty() && !passwd.isEmpty()){
            ur.addUser(new User(uname, passwd));
            return true;
        }
        else {
            System.out.println("UserService: Registration failed!");
            return false;
        }
    }
}
