package frontend;

import backend.model.Player;
import backend.model.User;

import javax.swing.*;
import java.awt.*;

public class PackOpeningAnimation extends JFrame {
    private User actualUser;
    private Image background;
    private JPanel animationPanel;
    private JLabel packLabel;
    private JLabel playerLabel;
    private Timer animationTimer;
    private int animationStep = 0;
    private JButton openPackButton;
    private JButton continueButton;
    private JPanel buttonPanel;
    private SoundManager soundManager;

    public PackOpeningAnimation(Player p, User u) {
        soundManager = new SoundManager();
        actualUser = u;

        // frame settings
        this.setTitle("Pack Opening");
        this.setBounds(400, 130, 800, 600);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        // background
        background = new ImageIcon("src/frontend/backgrounds/openingBackground.jpg").getImage();
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(new BorderLayout());

        // animation panel settings
        animationPanel = new JPanel();
        animationPanel.setLayout(null);
        animationPanel.setBackground(new Color(0, 0, 0, 0)); // transparent

        // pack image
        ImageIcon packIcon = new ImageIcon("src/frontend/packs/main_pack.jpg");
        int scaleWidth = 1080 / 5;
        int scaleHeight = 1474 / 5;
        Image img = packIcon.getImage();
        Image scaledImg = img.getScaledInstance(scaleWidth, scaleHeight, Image.SCALE_SMOOTH);
        packIcon = new ImageIcon(scaledImg);

        // add pack image to the animation panel
        packLabel = new JLabel(packIcon);
        packLabel.setBounds((this.getWidth() - scaleWidth) / 2, (this.getHeight() - scaleHeight) / 2, scaleWidth, scaleHeight);
        animationPanel.add(packLabel);

        // set the opened player image
        playerLabel = new JLabel(new ImageIcon("src/backend/repository/cards/" + p.getImagePath()));
        playerLabel.setBounds(270, 150, 260, 260);
        playerLabel.setVisible(false);
        animationPanel.add(playerLabel);

        // set the button panel
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

        // open button
        openPackButton = new JButton("Open Pack");
        openPackButton.setFont(new Font("Luckiest Guy", Font.BOLD, 16));
        buttonPanel.add(openPackButton);

        // continue button
        continueButton = new JButton("Continue");
        continueButton.setFont(new Font("Luckiest Guy", Font.BOLD, 16));
        continueButton.setVisible(false);  // initially hidden
        buttonPanel.add(continueButton);

        // add the panels to the background panel
        backgroundPanel.add(animationPanel, BorderLayout.CENTER);
        backgroundPanel.add(buttonPanel, BorderLayout.SOUTH);

        this.setContentPane(backgroundPanel);

        this.setVisible(true);

        // button logics
        openPackButton.addActionListener(e -> {
            soundManager.playOpenPackSound();
            startAnimation();

        });
        continueButton.addActionListener(e -> {
            soundManager.playButtonSound();
            continueGame();
        });
    }

    private void startAnimation() {
        animationStep = 0;

        // hide the Open Pack button
        openPackButton.setVisible(false);

        // animation management with timer
        animationTimer = new Timer(30, e -> {
            animationStep++;

            // shake animation
            if (animationStep <= 30) {
                int scaleWidth = 270 + animationStep * 5;
                int scaleHeight = 360 + animationStep * 6;
                packLabel.setBounds((getWidth() - scaleWidth) / 2, (getHeight() - scaleHeight) / 2, scaleWidth, scaleHeight);
                animationPanel.repaint();
            }

            // hide the pack image
            else if (animationStep == 50) {
                packLabel.setVisible(false);
                animationPanel.repaint();
            }
            // show the player image
            else if (animationStep == 55) {
                playerLabel.setVisible(true);
                animationPanel.repaint();
            }

            // show the Continue button
            else if (animationStep > 55) {
                continueButton.setVisible(true);
                animationTimer.stop();
            }
        });
        animationTimer.start();
    }

    private void continueGame() {
        setVisible(false);
        PackSelector ps = new PackSelector(actualUser);
        ps.setVisible(true);
        dispose();
    }
}
