package backend.model;

import java.util.List;

public class Pack {
    private final String name;
    private final int price;
    private final List<Double> distribution; // contains the changes of OVRs
    public Pack (String name, int price, List<Double> distribution){
        this.name = name;
        this.price = price;
        this.distribution = distribution;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public List<Double> getDistribution() {
        return distribution;
    }

    @Override
    public String toString() {
        return ("Pack: " + name + ", Price: " + price + ", Distributions: " + distribution);
    }
}
