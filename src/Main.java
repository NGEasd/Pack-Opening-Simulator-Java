import backend.repository.save.UserDataManager;
import frontend.MainMenu;
import frontend.SoundManager;

public class Main {
    public static void main(String[] args) {

        // background music
        SoundManager sm = new SoundManager();

        // start game
        UserDataManager.loadUsers();
        new MainMenu();
        sm.playBackgroundMusic();

    }
}