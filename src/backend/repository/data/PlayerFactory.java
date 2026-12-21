package backend.repository.data;

import backend.model.Player;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PlayerFactory {

    private static final String filePath = "src/backend/resources/players.csv";
    public static List<Player> getPlayers() {

        List<Player> players = new ArrayList<>();

        // read players from resource file
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))){
            String line;
            while ((line = br.readLine()) != null){
                String[] elements = line.split(",");

                // build players
                Player player = new Player.PlayerBuilder()
                        .setName(elements[0].trim())
                        .setOVR(Integer.parseInt(elements[1].trim()))
                        .setNation(elements[2].trim())
                        .setLeague(elements[3].trim())
                        .setClub(elements[4].trim())
                        .setSpeciality(elements[5].trim())
                        .setImagePath(elements[6].trim())
                        .setPrice(Integer.parseInt(elements[7].trim()))
                        .build();
                players.add(player);
            }
        }
        catch (IOException e){
            throw new RuntimeException("Error in the Player Loading System...");
        }

        return players;
    }
}
