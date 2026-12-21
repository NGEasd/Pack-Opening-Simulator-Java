package frontend;

import backend.service.UserServices;

import javax.swing.*;
import java.awt.*;

public class RegisterMenu extends JFrame {
    private Image background;
    private JButton registerButton;
    private JLabel userText;
    private JLabel passwordText;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public RegisterMenu() {

        // frame settings
        this.setTitle("Create a new account");
        this.setBounds(400, 130,800, 600);
        this.setResizable(false);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        // background settings
        background = new ImageIcon("src/frontend/backgrounds/registerMenu.jpg").getImage();
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        };

        // font
        Font font = new Font("Luckiest Guy", Font.PLAIN, 22);

        // text labels
        userText = new JLabel("Username:");
        userText.setFont(font);
        userText.setForeground(Color.WHITE);

        passwordText = new JLabel("Password:");
        passwordText.setFont(font);
        passwordText.setForeground(Color.WHITE);

        // text fields
        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(130, 25));

        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(130, 25));

        // button design
        registerButton = new JButton("Register");
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerButton.setPreferredSize(new Dimension(150, 30));
        registerButton.setMaximumSize(new Dimension(150, 30));
        registerButton.setFont(font);
        registerButton.setFocusPainted(false);

        // panel which contains the text boxes and login button
        JPanel informationPanel = new JPanel();
        informationPanel.setPreferredSize(new Dimension(300, 200));
        informationPanel.setLayout(new BoxLayout(informationPanel, BoxLayout.Y_AXIS));
        informationPanel.setOpaque(false);

        // panel setting
        informationPanel.add(Box.createVerticalGlue());
        informationPanel.add(userText);
        informationPanel.add(Box.createVerticalStrut(8));
        informationPanel.add(usernameField);
        informationPanel.add(Box.createVerticalStrut(10));
        informationPanel.add(passwordText);
        informationPanel.add(Box.createVerticalStrut(8));
        informationPanel.add(passwordField);
        informationPanel.add(Box.createVerticalStrut(15));
        informationPanel.add(registerButton);
        informationPanel.add(Box.createVerticalGlue());

        backgroundPanel.setLayout(new GridBagLayout());
        backgroundPanel.add(informationPanel);

        // frame settings
        this.add(backgroundPanel);

        this.setVisible(true);

        // button logic
        registerButton.addActionListener(e -> {

            String username = usernameField.getText();
            String password = new String(passwordField.getPassword()); // convert char[] to String

            // register error
            if (!UserServices.register(username, password)) {
                JOptionPane.showMessageDialog(
                        RegisterMenu.this,
                        "Registration failed! Username is already taken.",
                        "Registration Error",
                        JOptionPane.ERROR_MESSAGE
                );

                // clear the input fields
                usernameField.setText("");
                passwordField.setText("");
            }
            // registration success
            else {

                JOptionPane.showMessageDialog(
                        RegisterMenu.this,
                        "Registration successful! Redirecting to login screen.",
                        "Registration Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );
                switchToLogin();
            }
        });
    }

    private void switchToLogin() {
        setVisible(false);
        Login login = new Login();
        login.setVisible(true);
        dispose();
    }
}
