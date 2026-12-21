package backend.model;

import java.util.Objects;

public class Player implements Comparable<Player>{
    private String name;
    private int OVR;
    private String nation;
    private String league;
    private String club;
    private String speciality;
    private String imagePath;
    private int price;

    private Player(PlayerBuilder builder) {
        this.name = builder.name;
        this.OVR = builder.OVR;
        this.imagePath = builder.imagePath;
        this.nation = builder.nation;
        this.league = builder.league;
        this.club = builder.club;
        this.speciality = builder.speciality;
        this.price = builder.price;
    }

    // getter methods
    public String getName() { return name; }
    public int getOVR() { return OVR; }
    public String getImagePath() { return imagePath; }
    public String getNation() { return nation; }
    public String getLeague() { return league; }
    public String getClub() { return club; }
    public String getSpeciality() { return speciality;}
    public int getPrice() {return price;}

    @Override
    public int compareTo(Player player) {
        return Integer.compare(this.OVR, player.getOVR());
    }

    @Override
    public String toString() {
        return name + " (OVR: " + OVR + ")\n" +
                "Image path: " + imagePath + "\n" +
                "Nation: " + nation + "; League: " + league + "; Club: "+ club + "\n" +
                "Speciality: " + speciality + "\n";
    }


    // player builder
    public static class PlayerBuilder {
        private String name;
        private int OVR;
        private String imagePath;
        private String nation;
        private String league;
        private String club;
        private String speciality;
        private int price;

        public PlayerBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public PlayerBuilder setOVR(int OVR) {
            this.OVR = OVR;
            return this;
        }

        public PlayerBuilder setImagePath(String imagePath) {
            this.imagePath = imagePath;
            return this;
        }

        public PlayerBuilder setNation(String nation) {
            this.nation = nation;
            return this;
        }

        public PlayerBuilder setLeague(String league) {
            this.league = league;
            return this;
        }

        public PlayerBuilder setClub(String club) {
            this.club = club;
            return this;
        }

        public PlayerBuilder setSpeciality(String speciality) {
            this.speciality = speciality;
            return this;
        }

        public PlayerBuilder setPrice(int price){
            this.price = price;
            return this;
        }

        public Player build() {
            return new Player(this);
        }
    }


}
