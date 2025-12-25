package GUI;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import DB.DBconniction;

public class LoginPage extends JFrame {

    JTextField userField;
    JPasswordField passField;

    public LoginPage() {

        setTitle("Login");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel with vertical layout
        JPanel panel = new JPanel();
        panel.setBackground(new Color(248, 248, 231));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50)); // padding

        // Title
        JLabel title = new JLabel("SYSTEM Authentication", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 50));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(title);
        panel.add(Box.createRigidArea(new Dimension(0, 50))); // spacing

        // Username label
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Arial", Font.BOLD, 28));
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(userLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        // Username  field
        userField = new JTextField(20);
        userField.setMaximumSize(new Dimension(400, 40));
        userField.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(userField);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Password label
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Arial", Font.BOLD, 28));
        passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(passLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        // Password  field
        passField = new JPasswordField(20);
        passField.setMaximumSize(new Dimension(400, 40));
        passField.setFont(new Font("Arial", Font.PLAIN, 20));
        panel.add(passField);
        panel.add(Box.createRigidArea(new Dimension(0, 50)));

        // Login button
        JButton loginBtn = new JButton("Login");
        loginBtn.setPreferredSize(new Dimension(300, 60));
        loginBtn.setMaximumSize(new Dimension(300, 60)); // important for BoxLayout
        loginBtn.setFont(new Font("Arial", Font.BOLD, 24)); // bigger text
        loginBtn.setBackground(new Color(40, 167, 69));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(loginBtn);

        // Authentication
        loginBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = new String(passField.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields");
                return;
            }

            try (ResultSet rs = DBconniction.executeQuery(
                    "SELECT * FROM user WHERE username=? AND password=?",
                    user, pass)) {

                if (rs != null && rs.next()) {
                    JOptionPane.showMessageDialog(this, "Allowed User :)");
                    new HomePage().setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid username or password :(");
                    userField.setText("");
                    passField.setText("");
                    userField.requestFocus();
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database error");
                userField.setText("");
                passField.setText("");
                userField.requestFocus();
            }


        });

        add(panel);
    }

}
