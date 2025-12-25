package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import DB.DBconniction;


public class EmployeesPage extends JFrame {

    public EmployeesPage() {

        setTitle("Employees");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        //table

        String[] columns = {"ID", "Name", "Phone", "Salary"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setPreferredSize(new Dimension(1100, 0));
        add(tableScroll, BorderLayout.EAST);
        try {

            ResultSet rs = DBconniction.executeQuery(
                    "SELECT id,name,phone,salary FROM employees"
            );

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getDouble("salary")
                });
            }

        } catch (SQLException e) {
            e.getErrorCode();
        }

        //form
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel title = new JLabel("Employees");
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField idField = createInput();
        JTextField nameField = createInput();
        JTextField phoneField = createInput();
        JTextField salaryField = createInput();
        formPanel.add(title);
        formPanel.add(Box.createVerticalStrut(35));

        formPanel.add(new JLabel("ID"));
        formPanel.add(idField);
        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(new JLabel("Name"));
        formPanel.add(nameField);
        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(new JLabel("Phone"));
        formPanel.add(phoneField);
        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(new JLabel("Salary"));
        formPanel.add(salaryField);
        formPanel.add(Box.createVerticalStrut(35));

        //buttons
        JButton confirmBtn = createButton("Confirm", new Color(40, 167, 69));
        JButton homeBtn = createButton("Home", new Color(0, 123, 255));
        JButton logoutBtn = createButton("Logout", new Color(220, 53, 69));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 10));
        btnPanel.add(confirmBtn);
        btnPanel.add(homeBtn);
        btnPanel.add(logoutBtn);
        confirmBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                String phone = phoneField.getText();
                double salary = Double.parseDouble(salaryField.getText());
                int result = DBconniction.executeUpdate(
                        "INSERT INTO employees (id, name, phone,salary) VALUES (?, ?, ?,?)",
                        id, name,phone,salary
                );
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "employee added successfully ");
                    idField.setText("");
                    nameField.setText("");
                    phoneField.setText("");
                    salaryField.setText("");
                    idField.requestFocus();

                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add employee ");
                }
            } catch (Exception ex) {
            }
        });

        homeBtn.addActionListener(e -> {
            HomePage home =new HomePage();
            home.setVisible(true);
            this.dispose();
        });

        logoutBtn.addActionListener(e -> {
            LoginPage login =new LoginPage();
            this.dispose();
        });

        formPanel.add(btnPanel);
        add(formPanel, BorderLayout.CENTER);

    }

    //functions
    private JTextField createInput() {
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(300, 60));
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        return field;
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setPreferredSize(new Dimension(160, 50));
        btn.setFocusPainted(false);
        return btn;
}
}
