package backend.service;

import backend.model.Player;
import backend.model.User;
import backend.model.Pack;
import backend.repository.PackRepository;
import backend.repository.PlayerRepository;
import backend.repository.UserRepository;

import java.util.List;
import java.util.Random;

public class PackOpenerService {
    private static final PackRepository packData = new PackRepository();
    private static final PlayerRepository playerData = new PlayerRepository();
    private static final UserRepository userRepository = new UserRepository();
    private static Random generator = new Random();

    // generate OVR By distribution
    private static int generateOVR(String type){

        List<Double> distribution = packData.getPack(type).getDistribution();

        if (distribution.isEmpty()) {
            throw new IllegalArgumentException("Error in OVR Generator: Distribution array cannot be empty.");
        }

        // calculation total chance
        double total = 0.0;
        for (double chance : distribution) {
            total += chance;
        }

        // normalize the chances
        for (int i = 0; i < distribution.size(); i++){
            double factor = distribution.get(i) / total;
            distribution.set(i, factor);
        }

        // calculate cumulative weights
        double[] cumulativeWeights = new double[distribution.size()];
        cumulativeWeights[0] = distribution.get(0);
        for (int i = 1; i < distribution.size(); i++) {
            cumulativeWeights[i] = cumulativeWeights[i - 1] + distribution.get(i);
        }

        // generate the number
        double randomValue = generator.nextDouble();  //[0.0, 1.0)
        System.out.println("OVR generator: " + randomValue);

        // determine the index
        for (int i = 0; i < cumulativeWeights.length; i++) {
            if (randomValue < cumulativeWeights[i]) {
                return i;
            }
        }

        return -1;
    }

    private static Player generateFromPack(String type){
        int OVR = 70 + generateOVR(type);
        List<Player> availablePlayers = playerData.getPlayersByOVR(OVR);
        return availablePlayers.get(generator.nextInt(availablePlayers.size()));
    }

    public static Player openPack(String type, User u){
        Pack selectedPack = packData.getPack(type);
        if (selectedPack != null){
            if (u.getBalance() >= selectedPack.getPrice()){

                // get player
                Player openedPlayer = generateFromPack(type);

                // refresh inventory
                u.addPlayer(openedPlayer);

                // refresh balance and update user
                System.out.println("Calculation: " + u.getBalance() + " AND PRICE: " + selectedPack.getPrice() + " RESULTS: " + (u.getBalance() - selectedPack.getPrice()));
                u.setBalance((u.getBalance() - selectedPack.getPrice()));
                System.out.println("Refresh balance: " + u.getBalance());
                userRepository.update(u);

                return openedPlayer;
            }
        }
        return null;
    }
}
