package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import DB.DBconniction;

public class ServicesPage extends JFrame {

    public ServicesPage() {

        setTitle("Services");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //table
        String[] columns = {"ID", "Service", "Price"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setPreferredSize(new Dimension(1100, 0));
        add(tableScroll, BorderLayout.EAST);
        try {

            ResultSet rs = DBconniction.executeQuery(
                    "SELECT service_id, service_name,price from service"
            );
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("service_id"),
                        rs.getString("service_name"),
                        rs.getDouble("price"),
                });
            }
        } catch (SQLException e) {
            e.getErrorCode();

        }



        //form
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel title = new JLabel("Services");
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField serviceidField = createInput();
        JTextField customernameField = createInput();
        JTextField customerphoneField = createInput();
        JTextField servicedateField = createInput();
        JTextField totalcostField = createInput();

        formPanel.add(title);
        formPanel.add(Box.createVerticalStrut(35));

        formPanel.add(new JLabel("service id "));
        formPanel.add(serviceidField);
        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(new JLabel("customer name"));
        formPanel.add(customernameField);
        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(new JLabel("customer phone"));
        formPanel.add(customerphoneField);
        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(new JLabel("service date"));
        formPanel.add(servicedateField);
        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(new JLabel("total cost "));
        formPanel.add(totalcostField);
        formPanel.add(Box.createVerticalStrut(35));

        //button
        JButton assignBtn = createButton("Assign", new Color(40, 167, 69));
        JButton homeBtn = createButton("Home", new Color(0, 123, 255));
        JButton logoutBtn = createButton("Logout", new Color(220, 53, 69));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 10));
        btnPanel.add(assignBtn);
        btnPanel.add(homeBtn);
        btnPanel.add(logoutBtn);

        // Assign button → no action
        assignBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(serviceidField.getText());
                String name = customernameField.getText();
                String phone = customerphoneField.getText();
                String date = servicedateField.getText();
                double price = Double.parseDouble(totalcostField.getText());
                int result = DBconniction.executeUpdate(
                        "INSERT INTO service_history (service_id, customer_name, customer_phone,service_date,service_cost) VALUES (?, ?, ?,?,?)",
                        id, name,phone,date,price
                );
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "Service added successfully ");
                    serviceidField.setText("");
                    customernameField.setText("");
                    customerphoneField.setText("");
                    servicedateField.setText("");
                    totalcostField.setText("");
                    serviceidField.requestFocus();

                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add service ");
                }
            } catch (Exception ex) {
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

    //function
    private JTextField createInput() {
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(300, 60));
        field.setFont(new Font("Arial", Font.PLAIN, 20));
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