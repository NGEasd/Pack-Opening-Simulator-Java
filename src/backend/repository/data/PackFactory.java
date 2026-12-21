package backend.repository.data;

import backend.model.Pack;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PackFactory {
    private static final String filePath = "src/backend/resources/packs.csv";
    public static HashMap<String, Pack> getPacks() {

        HashMap<String, Pack> packs = new HashMap<>();

        // read from the resource file
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))){
            String line;
            while ((line = br.readLine()) != null){
                String[] elements = line.split(",");

                // construct pack
                String packName = elements[0].trim();
                int packPrice = Integer.parseInt(elements[1].trim());
                List<Double> packDistributions = new ArrayList<>();
                for (int i = 2; i < elements.length; i++){
                    packDistributions.add(Double.parseDouble(elements[i]));
                }

                packs.put(packName, new Pack(packName, packPrice, packDistributions));
            }
        }
        catch (IOException e) {
            throw new RuntimeException("Error in Pack Loading System...");
        }

        return packs;
    }
}
