package frontend;

import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {
    private Image background;
    private JButton playButton;
    private JButton exitButton;
    private SoundManager soundManager;

    public MainMenu() {

        soundManager = new SoundManager();

        // frame properties
        this.setTitle("Pack Opening Simulator");
        this.setBounds(400, 130, 800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);

        // background
        background = new ImageIcon("src/frontend/backgrounds/mainBackground.jpg").getImage();
        JPanel backgroundPanel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        };

        // play button properties
        playButton = new JButton("PLAY");
        playButton.setPreferredSize(new Dimension(300, 100));
        playButton.setFont(new Font("Luckiest Guy", Font.BOLD, 40));
        playButton.setForeground(Color.GRAY);
        playButton.setBorder(BorderFactory.createLineBorder(Color.BLACK, 4));
        playButton.setFocusPainted(false);

        // exit button properties
        exitButton = new JButton("EXIT");
        exitButton.setPreferredSize(new Dimension(300, 100));
        exitButton.setFont(new Font("Luckiest Guy", Font.BOLD, 40));
        exitButton.setForeground(Color.RED);
        exitButton.setBorder(BorderFactory.createLineBorder(Color.BLACK, 4));
        exitButton.setFocusPainted(false);

        // set buttons position
        playButton.setBounds(250, 230, 300, 100);
        exitButton.setBounds(250, 350, 300, 100);

        // add buttons to the background
        backgroundPanel.add(playButton);
        backgroundPanel.add(exitButton);

        // add the background panel to the frame
        this.add(backgroundPanel);

        this.setVisible(true);

        // button functions
        playButton.addActionListener(e -> {
            soundManager.playButtonSound();
            switchToUserView();
        });

        exitButton.addActionListener(e -> {
            soundManager.playButtonSound();
            System.exit(0);
        });

    }

    // switching views
    private void switchToUserView() {
        setVisible(false);
        UserView userView = new UserView();
        userView.setVisible(true);
        dispose();
    }
}
