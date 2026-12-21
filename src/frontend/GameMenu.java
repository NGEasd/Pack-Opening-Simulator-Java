package frontend;

import backend.model.User;

import javax.swing.*;
import java.awt.*;

public class GameMenu extends JFrame {
    private final Image background;
    private final User actualUser;
    private final SoundManager soundManager;

    public GameMenu(User u) {
        this.actualUser = u;
        soundManager = new SoundManager();

        // frame settings
        this.setTitle("Pack Opening Simulator - Game Menu");
        this.setBounds(400, 130, 800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);

        // background image
        background = new ImageIcon("src/frontend/backgrounds/gameMenu.jpg").getImage();
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(null);

        // font settings
        Font font = new Font("Luckiest Guy", Font.PLAIN, 22);

        // balance label - text
        JLabel balanceTextLabel = new JLabel("BALANCE: ");
        balanceTextLabel.setBounds(490, 105, 100, 30); // Position above the coinBalancePanel
        balanceTextLabel.setFont(font);
        balanceTextLabel.setForeground(Color.DARK_GRAY);
        balanceTextLabel.setHorizontalAlignment(SwingConstants.CENTER);
        backgroundPanel.add(balanceTextLabel);

        // coin and balance panel
        JPanel coinBalancePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(50, 50, 50, 200)); // Semi-transparent dark background
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15); // Rounded corners
                g.setColor(Color.YELLOW);
                g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15); // Rounded border
            }
        };
        coinBalancePanel.setBounds(600, 100, 155, 35);
        coinBalancePanel.setLayout(null);
        coinBalancePanel.setOpaque(false);

        // coin image
        Image coin = new ImageIcon("src/frontend/packs/coin.png").getImage()
                .getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        JLabel coinLabel = new JLabel(new ImageIcon(coin));
        coinLabel.setBounds(0, 0, 40, 40);

        // balance label - amount
        JLabel balanceLabel = new JLabel(String.valueOf(actualUser.getBalance()));
        balanceLabel.setBounds(40, 0, 130, 40);
        balanceLabel.setFont(font);
        balanceLabel.setForeground(Color.YELLOW);

        coinBalancePanel.add(coinLabel);
        coinBalancePanel.add(balanceLabel);

        backgroundPanel.add(coinBalancePanel);

        // username label at the bottom - right
        JLabel userNameLabel = new JLabel(actualUser.getUsername());
        userNameLabel.setFont(new Font("Luckiest Guy", Font.PLAIN, 18));
        userNameLabel.setForeground(Color.WHITE);
        userNameLabel.setBounds(500, 520, 200, 30); // Bottom-right corner positioning
        userNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        userNameLabel.setOpaque(true);
        userNameLabel.setBackground(new Color(50, 50, 50, 200)); // Semi-transparent background
        userNameLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10)); // Padding for better appearance
        backgroundPanel.add(userNameLabel);

        // menu buttons
        JButton openPacks = new JButton("OPEN PACKS");
        openPacks.setBounds(400, 160, 350, 80);
        openPacks.setFont(font);
        openPacks.setForeground(Color.RED);
        openPacks.setFocusPainted(false);

        JButton inventory = new JButton("INVENTORY");
        inventory.setBounds(400, 280, 350, 80);
        inventory.setFont(font);
        inventory.setForeground(Color.GRAY);
        inventory.setFocusPainted(false);

        JButton back = new JButton("Back");
        back.setBounds(400, 400, 350, 80);
        back.setFont(font);
        back.setForeground(Color.GRAY);
        back.setFocusPainted(false);

        // add buttons to the background
        backgroundPanel.add(openPacks);
        backgroundPanel.add(inventory);
        backgroundPanel.add(back);

        // background to the frame
        this.add(backgroundPanel);
        this.setVisible(true);

        // buttons logics
        openPacks.addActionListener(e -> {
            soundManager.playButtonSound();
            switchToPacks();
        });

        inventory.addActionListener(e -> {
            soundManager.playButtonSound();
            switchToInventory();
        });

        back.addActionListener(e -> {
            soundManager.playButtonSound();
            backToMain();
        });
    }

    private void switchToPacks(){
        setVisible(false);
        PackSelector ps = new PackSelector(actualUser);
        ps.setVisible(true);
        dispose();
    }

    private void switchToInventory(){
        setVisible(false);
        Inventory i = new Inventory(actualUser);
        i.setVisible(true);
        dispose();
    }

    private void backToMain(){
        setVisible(false);
        MainMenu m = new MainMenu();
        m.setVisible(true);
        dispose();
    }
}
