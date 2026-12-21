package frontend;

import backend.model.Player;
import backend.model.User;
import backend.repository.PackRepository;
import backend.service.PackOpenerService;

import javax.swing.*;
import java.awt.*;

public class PackSelector extends JFrame {
    private final Image background;
    private final User actualUser;
    private final SoundManager soundManager;

    public PackSelector(User u) {
        soundManager = new SoundManager();
        actualUser = u;

        // set frame
        setTitle("Pack Selector");
        this.setBounds(400, 130, 800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);

        // background image
        background = new ImageIcon("src/frontend/backgrounds/selectorBackground.jpg").getImage();
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this); // Draw the background image
            }
        };
        backgroundPanel.setLayout(null); // No layout manager, will use setBounds for positioning

        // pack panel
        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(1, 5, 30, 30));
        gridPanel.setOpaque(false);

        // set packs to the panel
        gridPanel.add(createPackComponent("Base Pack"));
        gridPanel.add(createPackComponent("Standard Pack"));
        gridPanel.add(createPackComponent("Premium Pack"));
        gridPanel.add(createPackComponent("Ultra Pack"));
        gridPanel.add(createPackComponent("Mega Pack"));

        // set bounds for the gridPanel (center of the background)
        gridPanel.setBounds(50, 230, 700, 180);
        backgroundPanel.add(gridPanel);

        // font
        Font font = new Font("Luckiest Guy", Font.PLAIN, 25);

        // coin and balance panel
        JPanel coinBalancePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(50, 50, 50, 200));
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g.setColor(Color.YELLOW);
                g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            }
        };
        coinBalancePanel.setBounds(50, 130, 175, 45);
        coinBalancePanel.setLayout(null);
        coinBalancePanel.setOpaque(false);

        // coin image
        Image coin = new ImageIcon("src/frontend/packs/coin.png").getImage()
                .getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        JLabel coinLabel = new JLabel(new ImageIcon(coin));
        coinLabel.setBounds(0, 0, 40, 40);

        // balance label - amount
        JLabel balanceLabel = new JLabel(String.valueOf(actualUser.getBalance()));
        balanceLabel.setBounds(40, 3, 130, 40);
        balanceLabel.setFont(font);
        balanceLabel.setForeground(Color.YELLOW);

        coinBalancePanel.add(coinLabel);
        coinBalancePanel.add(balanceLabel);

        backgroundPanel.add(coinBalancePanel);

        // username label (bottom-right corner)
        JLabel userNameLabel = new JLabel(actualUser.getUsername());
        userNameLabel.setFont(new Font("Luckiest Guy", Font.PLAIN, 18));
        userNameLabel.setForeground(Color.WHITE);
        userNameLabel.setOpaque(true);
        userNameLabel.setBackground(new Color(50, 50, 50, 200));
        userNameLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        userNameLabel.setBounds(500, 500, 200, 40);
        userNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        backgroundPanel.add(userNameLabel);

        // create the back button in the top-right corner
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Luckiest Guy", Font.PLAIN, 25));
        backButton.setBounds(570, 127, 150, 50);
        backButton.setForeground(Color.DARK_GRAY);
        backButton.setFocusPainted(false);

        // back button logics
        backButton.addActionListener(e -> {
            soundManager.playButtonSound();
            backToMenu();
        });

        backgroundPanel.add(backButton);

        add(backgroundPanel);

        this.setVisible(true);
    }

    private JPanel createPackComponent(String packName) {
        PackRepository pr = new PackRepository();
        int price = pr.getPack(packName).getPrice();

        // full panel with price
        JPanel packInformationPanel = new JPanel();
        packInformationPanel.setPreferredSize(new Dimension(240, 370));
        packInformationPanel.setOpaque(false);
        packInformationPanel.setLayout(new BorderLayout());

        JPanel packPanel = new JPanel();
        packPanel.setLayout(new BorderLayout());

        Font font = new Font("Luckiest Guy", Font.PLAIN, 10);
        Font pricefont = new Font("Luckiest Guy", Font.PLAIN, 12);

        // image panel
        JLabel imageLabel = new JLabel();
        ImageIcon packImage = new ImageIcon("src/frontend/packs/main_pack.jpg");
        Image scaledImage = packImage.getImage().getScaledInstance(120, 150, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(scaledImage));
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // pack name
        JLabel nameLabel = new JLabel(packName, SwingConstants.CENTER);
        nameLabel.setFont(font);

        // button
        JButton openButton = new JButton("Open!");
        openButton.setFont(font);

        // add components to the pack panel
        packPanel.add(imageLabel, BorderLayout.CENTER);
        packPanel.add(nameLabel, BorderLayout.NORTH);
        packPanel.add(openButton, BorderLayout.SOUTH);

        // set preferred size and border
        packPanel.setPreferredSize(new Dimension(220, 340));
        packPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        // price label
        JLabel priceLabel = new JLabel("Price: " + price + " coins", SwingConstants.CENTER);
        priceLabel.setFont(pricefont);
        priceLabel.setForeground(Color.BLACK);

        // construct
        packInformationPanel.add(packPanel, BorderLayout.CENTER);
        packInformationPanel.add(priceLabel, BorderLayout.SOUTH);

        // opening logics
        openButton.addActionListener(e -> {

            // if the user have enough money
            if (actualUser.getBalance() >= price) {
                soundManager.playPurchaseSound();

                Player animatedPlayer = PackOpenerService.openPack(packName, actualUser);
                if (animatedPlayer != null) {
                    switchToOpen(animatedPlayer);
                } else {
                    System.out.println("PackSelector: something went wrong with the opening system!");
                }
            }
            // show error message if balance is insufficient
            else {
                displayError();
            }
        });

        return packInformationPanel;
    }


    private void switchToOpen(Player player) {
        setVisible(false);
        PackOpeningAnimation pa = new PackOpeningAnimation(player, actualUser);
        pa.setVisible(true);
        dispose();
    }

    private void backToMenu(){
        setVisible(false);
        GameMenu gameMenu = new GameMenu(actualUser);
        gameMenu.setVisible(true);
        dispose();
    }

    private void displayError() {
        JOptionPane.showMessageDialog(
                PackSelector.this,
                "You don't have enough coins to buy this pack!",
                "Not enough money",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
