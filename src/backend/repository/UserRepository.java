package backend.repository;

import backend.model.Player;
import backend.model.User;
import backend.repository.save.UserDataManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class UserRepository {
    private final HashMap<Long, User> users;
    private static Long idGen;

    // load users
    public UserRepository(){
        users = UserDataManager.loadUsers();
        idGen = UserDataManager.loadGeneratorID();
    }

    public User getById(Long id){
        return users.get(id);
    }
    public void addUser(User u){
        u.setId(idGen);
        users.put(idGen++, u);
        UserDataManager.saveUsers(idGen, users);
    }

    public User update(User u){
        User us = users.put(u.getId(), u);
        UserDataManager.saveUsers(idGen, users);
        return us;
    }

    public void delete(User u){
        users.remove(u.getId(), u);
        UserDataManager.saveUsers(idGen, users);
    }

    public List<User> getAll(){
        return new ArrayList<>(users.values());
    }

    public void addPlayerToUser(User u, Player p){
        u.addPlayer(p);
        users.put(u.getId(), u);
        UserDataManager.saveUsers(idGen, users);
    }

    public User getByUsername(String username){
        return users.values().stream().filter(u -> u.getUsername().equals(username)).findAny().orElse(null);
    }
}
