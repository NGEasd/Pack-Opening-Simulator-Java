package frontend;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class SoundManager {

    public void playBackgroundMusic() {
        try {
            String musicPath = "src/frontend/sounds/backgroundMusic.WAV";
            File musicFile = new File(musicPath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);

            Clip backgroundMusicClip = AudioSystem.getClip();
            backgroundMusicClip.open(audioStream);

            backgroundMusicClip.loop(Clip.LOOP_CONTINUOUSLY);
            backgroundMusicClip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Error in playing background music: " + e.getMessage());
        }
    }

    public void playButtonSound() {
        try {
            String musicPath = "src/frontend/sounds/buttonSound.wav";
            File musicFile = new File(musicPath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);

            Clip buttonSoundClip = AudioSystem.getClip();
            buttonSoundClip.open(audioStream);

            buttonSoundClip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Error in playing background music: " + e.getMessage());
        }
    }

    public void playPurchaseSound() {
        try {
            String musicPath = "src/frontend/sounds/purchase.wav";
            File musicFile = new File(musicPath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);

            Clip purchaseClip = AudioSystem.getClip();
            purchaseClip.open(audioStream);

            purchaseClip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Error in playing background music: " + e.getMessage());
        }
    }

    public void playOpenPackSound() {
        try {
            String musicPath = "src/frontend/sounds/openPack.wav";
            File musicFile = new File(musicPath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);

            Clip openClip = AudioSystem.getClip();
            openClip.open(audioStream);

            openClip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Error in playing background music: " + e.getMessage());
        }
    }
}
