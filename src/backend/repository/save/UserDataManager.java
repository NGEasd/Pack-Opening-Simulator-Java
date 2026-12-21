package backend.repository.save;

import backend.model.Player;
import backend.model.User;
import backend.repository.PlayerRepository;

import java.io.*;
import java.util.HashMap;

public class UserDataManager {
    private static final String filePath = "src/backend/repository/save/userdata.csv";
    public static HashMap<Long, User> loadUsers() {

        File file = new File(filePath);
        HashMap<Long, User> users = new HashMap<>();

        try {
            if (file.createNewFile()) {
                return users;
            }
            PlayerRepository pr = new PlayerRepository();

            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] userData = line.split(",");
                    if (userData.length >= 4) {

                        User user = new User(Long.parseLong(userData[0].trim()), userData[1].trim(), userData[2].trim(), Integer.parseInt(userData[3].trim()));

                        // check if the user have any players
                        if (userData.length == 5) {
                            String[] playerIds = userData[4].split(";");
                            for (String playerId : playerIds) {
                                Player player = pr.getPlayerByImage(playerId.trim());
                                if (player != null) {
                                    user.addPlayer(player);
                                }
                            }
                        }

                        users.put(user.getId(), user);
                    }
                }

                return users;

            }
        } catch (IOException e) {
            throw new UncheckedIOException("Could not open user save: " + file, e);
        }
    }

    public static long loadGeneratorID() {
        File file = new File("src/backend/repository/save/generator.csv");

        if (!file.exists() || file.length() == 0) {
            return 0L;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine();
            if (line != null && !line.isEmpty()) {
                return Long.parseLong(line.trim());
            }
        } catch (IOException | NumberFormatException e) {
            throw new RuntimeException("Error in loading generator ID: " + e.getMessage(), e);
        }
        return 0L;
    }

    public static void saveUsers(Long id, HashMap<Long, User> users) {

        try(BufferedWriter writer = new BufferedWriter(new FileWriter("src/backend/repository/save/generator.csv"))){
            writer.write(id.toString());
        } catch (IOException e) {
            throw new RuntimeException("Error in loading ID Generator: " + e.getMessage(), e);
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            for (User user : users.values()) {

                // saving user`s attributes
                StringBuilder sb = new StringBuilder();
                sb.append(user.getId()).append(",");
                sb.append(user.getUsername()).append(",");
                sb.append(user.getPassword()).append(",");
                sb.append(user.getBalance()).append(",");

                // saving user`s inventory by imagePaths (unique)
                StringBuilder playerIds = new StringBuilder();
                for (Player player : user.getDescendingInventory()) {
                    playerIds.append(player.getImagePath());
                    playerIds.append(";");
                }
                sb.append(playerIds);

                writer.write(sb.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Error in saving users: " + e.getMessage(), e);
        }
    }
}
