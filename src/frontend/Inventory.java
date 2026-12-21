package frontend;

import backend.model.Player;
import backend.model.User;

import javax.swing.*;
import java.awt.*;

public class Inventory extends JFrame {

    private Image background;
    private User actualUser;
    private SoundManager soundManager;

    public Inventory(User u) {
        soundManager = new SoundManager();
        actualUser = u;

        // frame settings
        setTitle("Inventory: " + actualUser.getUsername());
        this.setBounds(400, 130, 800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);

        // background image
        background = new ImageIcon("src/frontend/backgrounds/inventoryBackground.jpg").getImage();
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(new BorderLayout()); // Keep BorderLayout

        // headerPanel for layout consistency
        JPanel headerPanel = new JPanel();
        headerPanel.setPreferredSize(new Dimension(800, 130));
        headerPanel.setOpaque(false);
        headerPanel.setLayout(null);

        // back button
        JButton backButton = new JButton("Back");
        backButton.setBounds(600, 50, 140, 60);
        backButton.setFont(new Font("Luckiest Guy", Font.PLAIN, 25));
        backButton.setForeground(Color.DARK_GRAY);
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        headerPanel.add(backButton);

        // inventoryPanel
        JPanel inventoryPanel = new JPanel();
        inventoryPanel.setLayout(new BoxLayout(inventoryPanel, BoxLayout.Y_AXIS));
        inventoryPanel.setOpaque(false);

        // empty inventory
        if (u.getDescendingInventory().isEmpty()) {

            JLabel emptyLabel = new JLabel("Inventory is empty!");
            emptyLabel.setFont(new Font("Luckiest Guy", Font.PLAIN, 30));
            emptyLabel.setForeground(Color.WHITE);
            emptyLabel.setHorizontalAlignment(SwingConstants.CENTER);
            emptyLabel.setOpaque(true);
            emptyLabel.setBackground(new Color(200, 200, 200, 150));
            emptyLabel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.DARK_GRAY, 2),
                    BorderFactory.createEmptyBorder(10, 20, 10, 20)
            ));
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            inventoryPanel.add(Box.createVerticalGlue());
            inventoryPanel.add(emptyLabel);
            inventoryPanel.add(Box.createVerticalGlue());
        }

        // show the players
        else {
            for (Player p : u.getDescendingInventory()) {
                inventoryPanel.add(createPlayerButton(p));
                inventoryPanel.add(Box.createVerticalStrut(5));
            }
        }

        // set inventory to the scroll pane
        JScrollPane scrollPane = new JScrollPane(inventoryPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        // set the background
        backgroundPanel.add(headerPanel, BorderLayout.NORTH);
        backgroundPanel.add(scrollPane, BorderLayout.CENTER);

        // set the frame
        this.add(backgroundPanel);

        this.setVisible(true);

        // back button`s logic
        backButton.addActionListener(e -> {
            soundManager.playButtonSound();
            switchToGameMenu();
        });
    }

    private JButton createPlayerButton(Player p) {

        // set the player button
        JButton playerButton = new JButton();
        playerButton.setPreferredSize(new Dimension(800, 100));
        playerButton.setMaximumSize(new Dimension(800, 100));
        playerButton.setBorder(BorderFactory.createEmptyBorder());
        playerButton.setLayout(null);

        // player image
        JLabel playerImageLabel = new JLabel();
        ImageIcon playerImageIcon = new ImageIcon(new ImageIcon("src/backend/repository/cards/" + p.getImagePath())
                .getImage().getScaledInstance(75, 75, Image.SCALE_SMOOTH)); // Adjust to new size
        playerImageLabel.setIcon(playerImageIcon);
        playerImageLabel.setBounds(25, 15, 75, 75);
        playerButton.add(playerImageLabel);

        // name
        JLabel nameLabel = new JLabel(p.getName());
        nameLabel.setFont(new Font("Luckiest Guy", Font.PLAIN, 25)); // Larger font for readability
        nameLabel.setForeground(Color.BLACK);
        nameLabel.setBounds(170, 20, 300, 30); // Adjusted position
        playerButton.add(nameLabel);

        // OVR
        JLabel ovrLabel = new JLabel(p.getOVR() + " OVR");
        ovrLabel.setFont(new Font("Luckiest Guy", Font.PLAIN, 30)); // Larger font
        ovrLabel.setForeground(Color.RED);
        ovrLabel.setBounds(170, 50, 300, 30);
        playerButton.add(ovrLabel);

        // club
        JLabel clubLabel = new JLabel("CLUB: " + p.getClub());
        clubLabel.setFont(new Font("Luckiest Guy", Font.PLAIN, 25)); // Larger font
        clubLabel.setForeground(Color.DARK_GRAY);
        clubLabel.setBounds(440, 20, 300, 30);
        playerButton.add(clubLabel);

        // nation
        JLabel nationLabel = new JLabel("Nation: " + p.getNation());
        nationLabel.setFont(new Font("Luckiest Guy", Font.PLAIN, 25)); // Larger font
        nationLabel.setForeground(Color.GRAY);
        nationLabel.setBounds(440, 50, 300, 30);
        playerButton.add(nationLabel);

        // logic
        playerButton.addActionListener(e -> {
            soundManager.playButtonSound();
            switchToPlayerPage(p);
        });

        return playerButton;
    }

    private void switchToGameMenu(){
        this.setVisible(false);
        GameMenu gameMenu = new GameMenu(actualUser);
        gameMenu.setVisible(true);
        dispose();
    }

    private void switchToPlayerPage(Player displayablePlayer){
        this.setVisible(false);
        PlayerPage pp = new PlayerPage(displayablePlayer, actualUser);
        pp.setVisible(true);
        dispose();
    }
}
