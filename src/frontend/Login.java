package frontend;

import backend.model.User;
import backend.service.UserServices;

import javax.swing.*;
import java.awt.*;
public class Login extends JFrame {
    private Image background;
    private JButton loginButton;
    private JLabel userText;
    private JLabel passwordText;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public Login() {

        // frame settings
        this.setTitle("Login into account");
        this.setBounds(400, 130,800, 600);
        this.setResizable(false);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        // background settings
        background = new ImageIcon("src/frontend/backgrounds/loginBackground.jpg").getImage();
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        };

        // font
        Font font = new Font("Luckiest Guy", Font.PLAIN, 18);

        // text labels
        userText = new JLabel("Username:");
        userText.setFont(font);
        userText.setForeground(Color.WHITE);

        passwordText = new JLabel("Password:");
        passwordText.setFont(font);
        passwordText.setForeground(Color.WHITE);

        // text fields
        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(150, 20));

        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(150, 20));

        // button designs
        loginButton = new JButton("Login");
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setPreferredSize(new Dimension(150, 30));
        loginButton.setMaximumSize(new Dimension(150, 30));
        loginButton.setFont(font);
        loginButton.setFocusPainted(false);

        // panel which contains the text boxes and login button
        JPanel informationPanel = new JPanel();
        informationPanel.setPreferredSize(new Dimension(200, 150));
        informationPanel.setLayout(new BoxLayout(informationPanel, BoxLayout.Y_AXIS));
        informationPanel.setOpaque(false);

        // information panel setting
        informationPanel.add(Box.createVerticalGlue());
        informationPanel.add(userText);
        informationPanel.add(Box.createVerticalStrut(8));
        informationPanel.add(usernameField);
        informationPanel.add(Box.createVerticalStrut(10));
        informationPanel.add(passwordText);
        informationPanel.add(Box.createVerticalStrut(8));
        informationPanel.add(passwordField);
        informationPanel.add(Box.createVerticalStrut(15));
        informationPanel.add(loginButton);
        informationPanel.add(Box.createVerticalGlue());

        backgroundPanel.setLayout(new GridBagLayout());
        backgroundPanel.add(informationPanel);

        this.add(backgroundPanel);

        this.setVisible(true);

        // button logic
        loginButton.addActionListener(e -> {

            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            User u = UserServices.login(username, password);
            if (u == null){
                JOptionPane.showMessageDialog(
                        Login.this,
                        "Login failed! User not found!",
                        "Login Error",
                        JOptionPane.ERROR_MESSAGE
                );

                usernameField.setText("");
                passwordField.setText("");
            }
            else{
                JOptionPane.showMessageDialog(
                        Login.this,
                        "Login succeeded! Redirect to game menu...",
                        "Login Succes",
                        JOptionPane.INFORMATION_MESSAGE
                );

                switchToGameMenu(u);
            }

        });
    }

    private void switchToGameMenu(User u) {
        setVisible(false);
        GameMenu gm = new GameMenu(u);
        gm.setVisible(true);
        dispose();
    }
}
