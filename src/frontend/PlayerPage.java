package frontend;

import backend.model.Player;
import backend.model.User;
import backend.repository.UserRepository;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class PlayerPage extends JFrame {
    private Image background;
    private Player player;
    private User actualUser;

    public PlayerPage(Player pl, User u) {

        // set player attributes
        actualUser = u;
        this.player = pl;

        // set frame
        setTitle("Player Page: " + player.getName());
        this.setBounds(400, 130, 800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);

        // background
        background = new ImageIcon("src/frontend/backgrounds/playerPageBackground.jpg").getImage();
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(null);

        // title: player’s name
        JLabel title = new JLabel(player.getName());
        title.setFont(new Font("Luckiest Guy", Font.PLAIN, 50));
        title.setForeground(Color.WHITE);
        title.setBounds(50, 30, 600, 150);
        backgroundPanel.add(title);

        // photo: player’s photo
        try {
            BufferedImage playerImage = ImageIO.read(new File("src/backend/repository/cards/" + player.getImagePath()));
            JPanel playerImagePanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    g.drawImage(playerImage, 0, 0, 260, 260, this);
                }
            };
            playerImagePanel.setBounds(50, 200, 260, 260);
            playerImagePanel.setBackground(new Color(0, 0, 0, 0));

            backgroundPanel.add(playerImagePanel);

        } catch (IOException e) {
            throw new RuntimeException("Error loading player image", e);
        }

        // player information on the left side
        JPanel informationPanel = new JPanel();
        informationPanel.setLayout(new BoxLayout(informationPanel, BoxLayout.Y_AXIS));
        informationPanel.setBounds(250, 200, 400, 300);
        informationPanel.setBackground(new Color(0, 0, 0, 0));

        // OVR
        JLabel ovrLabel = new JLabel("-> OVR: " + player.getOVR());
        ovrLabel.setFont(new Font("Luckiest Guy", Font.PLAIN, 30));
        ovrLabel.setForeground(Color.GRAY);

        // league
        JLabel leagueLabel = new JLabel("-> League: " + player.getLeague());
        leagueLabel.setFont(new Font("Luckiest Guy", Font.PLAIN, 30));
        leagueLabel.setForeground(Color.GRAY);

        // nation
        JLabel nationLabel = new JLabel("-> Nation: " + player.getNation());
        nationLabel.setFont(new Font("Luckiest Guy", Font.PLAIN, 30));
        nationLabel.setForeground(Color.GRAY);

        // card speciality
        JLabel specialityLabel = new JLabel("-> Speciality: " + player.getSpeciality());
        specialityLabel.setFont(new Font("Luckiest Guy", Font.PLAIN, 30));
        specialityLabel.setForeground(Color.GRAY);

        // price
        JLabel priceLabel = new JLabel("-> Price: " + player.getPrice());
        priceLabel.setFont(new Font("Luckiest Guy", Font.PLAIN, 30));
        priceLabel.setForeground(Color.YELLOW);

        // Add all labels to the information panel
        informationPanel.add(ovrLabel);
        informationPanel.add(Box.createVerticalStrut(7));
        informationPanel.add(leagueLabel);
        informationPanel.add(Box.createVerticalStrut(7));
        informationPanel.add(nationLabel);
        informationPanel.add(Box.createVerticalStrut(7));
        informationPanel.add(specialityLabel);
        informationPanel.add(Box.createVerticalStrut(7));
        informationPanel.add(priceLabel);

        // button containers
        JPanel buttonPanels = new JPanel();
        buttonPanels.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        buttonPanels.setBackground(new Color(0, 0, 0, 0));
        buttonPanels.setBounds(50, 480, 700, 50); // Adjust button panel position

        // sell
        JButton sell = new JButton("SELL");
        sell.setFont(new Font("Luckiest Guy", Font.PLAIN, 20));

        // back
        JButton back = new JButton("BACK");
        back.setFont(new Font("Luckiest Guy", Font.PLAIN, 20));

        buttonPanels.add(sell);
        buttonPanels.add(back);

        informationPanel.add(buttonPanels);

        backgroundPanel.add(informationPanel);

        this.add(backgroundPanel);

        this.setVisible(true);

        // sell button`s logic
        sell.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int response = JOptionPane.showConfirmDialog(
                        null,
                        "Are you sure you want to sell this card?",
                        "Confirm Sell",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

                if (response == JOptionPane.YES_OPTION) {
                    UserRepository ur = new UserRepository();
                    actualUser.setBalance(actualUser.getBalance() + player.getPrice());
                    actualUser.deletePlayer(player);
                    ur.update(actualUser);
                    switchToInventory();
                    System.out.println("Item sold!");
                } else if (response == JOptionPane.NO_OPTION) {
                    System.out.println("Sell action cancelled.");
                }
            }
        });

        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                switchToInventory();
            }
        });
    }
    private void switchToInventory(){
        setVisible(false);
        Inventory i = new Inventory(actualUser);
        i.setVisible(true);
        dispose();
    }
}
