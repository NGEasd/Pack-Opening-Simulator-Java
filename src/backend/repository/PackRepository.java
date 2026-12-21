package backend.repository;

import backend.model.Pack;
import backend.repository.data.PackFactory;

import java.util.HashMap;

public class PackRepository {
    private HashMap<String, Pack> packs;

    public PackRepository(){
        packs = PackFactory.getPacks();
    }

    public Pack getPack(String type){
        return packs.get(type);
    }
}
