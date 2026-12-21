package backend.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

public class User{
    private Long id;
    private String username;
    private String password;
    private int balance;
    private List<Player> inventory;

    // constructor with balance
    public User(Long id, String username, String password, int balance){
        this.id = id;
        this.username = username;
        this.password = password;
        this.balance = balance;
        inventory = new ArrayList<>();
    }

    // without balance
    public User(String username, String password){
        this.username = username;
        this.password = password;
        balance = 0;
        inventory = new ArrayList<>();
    }

    public Long getId(){ return id; }
    public void setId(Long id) {
        this.id = id;
    }
    public String getUsername(){
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int coin){
        if (coin >= 0) {
            balance = coin;
        }
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void addPlayer(Player player){
        inventory.add(player);
    }

    public Player deletePlayer(Player p) {
        for (Iterator<Player> iterator = inventory.iterator(); iterator.hasNext(); ) {
            Player player = iterator.next();
            if (player.equals(p)) {
                iterator.remove();
                return player;
            }
        }
        return null;
    }

    public List<Player> getAscendingInventory() {
        return inventory.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    public List<Player> getDescendingInventory() {
        return inventory.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
    }

    public void setInventory(List<Player> players){
        this.inventory = players;
    }

    @Override
    public String toString() {
        return username + " " + password + " " + balance;
    }
}