package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import DB.DBconniction;

public class UsersPage extends JFrame {

    public UsersPage() {

        setTitle("Users");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //table
        String[] columns = {"ID", "Username", "Password"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setPreferredSize(new Dimension(1100, 0));
        add(tableScroll, BorderLayout.EAST);



        //form
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel title = new JLabel("Users");
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField idField = createInput();
        JTextField userField = createInput();
        JPasswordField passField = createPasswordInput();

        formPanel.add(title);
        formPanel.add(Box.createVerticalStrut(35));


        formPanel.add(new JLabel("Username"));
        formPanel.add(userField);
        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(new JLabel("Password"));
        formPanel.add(passField);
        formPanel.add(Box.createVerticalStrut(35));

        //button
        JButton confirmBtn = createButton("Confirm", new Color(40, 167, 69));
        JButton homeBtn = createButton("Home", new Color(0, 123, 255));
        JButton logoutBtn = createButton("Logout", new Color(220, 53, 69));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 10));
        btnPanel.add(confirmBtn);
        btnPanel.add(homeBtn);
        btnPanel.add(logoutBtn);


        // Confirm
        confirmBtn.addActionListener(e -> {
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

                } else {
                    JOptionPane.showMessageDialog(this, "Invalid username or password :(");
                    userField.setText("");
                    passField.setText("");
                    userField.requestFocus();
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database error");

            }


            try {

                ResultSet rs = DBconniction.executeQuery(
                        "SELECT id,username, password from user"
                );
                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password"),
                    });
                }
            } catch (SQLException ex) {
                ex.printStackTrace();

            }
        });

        homeBtn.addActionListener(e -> {
            new HomePage().setVisible(true);
            dispose();
        });

        logoutBtn.addActionListener(e -> {
            new LoginPage().setVisible(true);
            dispose();
        });

        formPanel.add(btnPanel);
        add(formPanel, BorderLayout.CENTER);
    }

    //functions
    private JTextField createInput() {
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(420, 60));
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        return field;
    }

    private JPasswordField createPasswordInput() {
        JPasswordField field = new JPasswordField();
        field.setMaximumSize(new Dimension(420, 60));
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        return field;
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setPreferredSize(new Dimension(170, 55));
        btn.setFocusPainted(false);
        return btn;
}
}
