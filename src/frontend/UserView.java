package frontend;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserView extends JFrame {

    private Image background;
    private JButton registerButton;
    private JButton loginButton;
    private SoundManager soundManager;

    public UserView() {
        soundManager = new SoundManager();

        // frame settings
        this.setTitle("Pack Opening Simulator - select user");
        this.setBounds(400, 130,800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLayout(new BorderLayout());

        // set the background image
        background = new ImageIcon("src/frontend/backgrounds/userViewBackground.jpg").getImage();
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(new BorderLayout());

        // create buttons
        registerButton = createStyledButton("ADD NEW ACCOUNT!");
        loginButton = createStyledButton("PLAY WITH AN EXISTING ACCOUNT!");

        // set the button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(100, 50, 100, 50));

        // add buttons to the button panel
        buttonPanel.add(Box.createVerticalGlue());
        buttonPanel.add(registerButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        buttonPanel.add(loginButton);
        buttonPanel.add(Box.createVerticalGlue());

        // set the button panel to the background
        backgroundPanel.add(buttonPanel, BorderLayout.WEST);

        // set background to the frame
        this.add(backgroundPanel);

        this.setVisible(true);

        // buttons logic
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                soundManager.playButtonSound();
                switchToLogin();
            }
        });

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                soundManager.playButtonSound();
                switchToRegister();
            }
        });

    }

    // buttons style
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(350, 80));
        button.setMaximumSize(new Dimension(350, 80));
        button.setFont(new Font("Luckiest Guy", Font.BOLD, 17));
        button.setForeground(Color.DARK_GRAY);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        button.setFocusPainted(false);
        return button;
    }

    private void switchToLogin() {
        setVisible(false);
        Login login = new Login();
        login.setVisible(true);
        dispose();
    }

    private void switchToRegister(){
        setVisible(false);
        RegisterMenu rm = new RegisterMenu();
        rm.setVisible(true);
        dispose();
    }
}
