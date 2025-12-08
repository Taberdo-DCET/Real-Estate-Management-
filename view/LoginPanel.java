package view;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;

public class LoginPanel extends JPanel implements ActionListener {
    private JLabel title, userLabel, passLabel, noteLabel;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginPanel() {
        setLayout(null);

        title = new JLabel("Login Panel");
        title.setBounds(532, 220, 100, 20);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title);

        userLabel = new JLabel("Username:");
        userLabel.setBounds(432, 260, 100, 20);
        add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(532, 260, 200, 20);
        add(usernameField);

        passLabel = new JLabel("Password:");
        passLabel.setBounds(432, 300, 100, 20);
        add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(532, 300, 200, 20);
        add(passwordField);

        loginButton = new JButton("Login");
        loginButton.setBounds(532, 350, 100, 40);
        loginButton.addActionListener(this);
        add(loginButton);

        noteLabel = new JLabel("Note: Username: Admin, Password: 123");
        noteLabel.setBounds(432, 400, 300, 20);
        noteLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(noteLabel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String user = usernameField.getText().trim();
            String pass = new String(passwordField.getPassword()).trim();

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter username and password", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (user.equals("Admin") && pass.equals("123")) {
                JOptionPane.showMessageDialog(this, "Login Successful!", "Notification", JOptionPane.INFORMATION_MESSAGE);
                usernameField.setText("");
                passwordField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}