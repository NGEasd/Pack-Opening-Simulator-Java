package backend.repository;

import backend.repository.data.PlayerFactory;
import backend.model.Player;

import java.util.List;
import java.util.stream.Collectors;

public class PlayerRepository {
        private List<Player> players;

        public PlayerRepository() {
            this.players = PlayerFactory.getPlayers();
        }

        // CRUD - methods
        public Player getPlayerByName(String name) {
            for (Player player : players) {
                if (player.getName().equals(name)) {
                    return player;
                }
            }
            return null;
        }

        public void addPlayer(Player player) {
            players.add(player);
        }

        public void removePlayer(Player player) {
            players.remove(player);
        }

        public List<Player> getAllPlayers() {
            return players;
        }

        // for packs, we need an OVR selector method
        public List<Player>getPlayersByOVR(int ovr) {
            return players.stream()
                    .filter(player -> (player.getOVR() == ovr))
                    .collect(Collectors.toList());
        }

        // for save
        public Player getPlayerByImage(String s){
            return players.stream().filter(u -> u.getImagePath().equals(s)).findAny().orElse(null);
        }


}
