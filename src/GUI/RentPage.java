package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import DB.DBconniction;

public class RentPage extends JFrame {

    public RentPage() {

        setTitle("Rent Page");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //table
        String[] columns = {"ID", "Brand", "Model", "Category", "Year", "Color", "Price/Day", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        try {

            ResultSet rs = DBconniction.executeQuery(
                    "SELECT rent_id, brand, model, category, year, color, price_per_day, availability FROM cars_for_rent"
            );

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("rent_id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getString("category"),
                        rs.getInt("year"),
                        rs.getString("color"),
                        rs.getDouble("price_per_day"),
                        rs.getString("availability")
                });
            }

        } catch (SQLException e) {
        }
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setPreferredSize(new Dimension(1100, 0));
        add(tableScroll, BorderLayout.EAST);


        //form
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30,30,30,30));

        JLabel title = new JLabel("Rent Page");
        title.setFont(new Font("Arial", Font.BOLD, 38));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField carIdField = createInput();
        JTextField nameField = createInput();
        JTextField phoneField = createInput();
        JTextField startDateField = createInput();
        JTextField endDateField = createInput();
        JTextField totalCostField = createInput();

        formPanel.add(title);
        formPanel.add(Box.createVerticalStrut(25));

        formPanel.add(new JLabel("Car ID"));
        formPanel.add(carIdField);
        formPanel.add(Box.createVerticalStrut(30));

        formPanel.add(new JLabel("Name"));
        formPanel.add(nameField);
        formPanel.add(Box.createVerticalStrut(30));

        formPanel.add(new JLabel("Phone"));
        formPanel.add(phoneField);
        formPanel.add(Box.createVerticalStrut(30));

        formPanel.add(new JLabel("Start Date format: yyyy-MM-dd"));
        formPanel.add(startDateField);
        formPanel.add(Box.createVerticalStrut(30));

        formPanel.add(new JLabel("End Date format: yyyy-MM-dd"));
        formPanel.add(endDateField);
        formPanel.add(Box.createVerticalStrut(30));

        formPanel.add(new JLabel("Total Cost"));
        formPanel.add(totalCostField);
        formPanel.add(Box.createVerticalStrut(30));

        //button
        JButton assignBtn = createButton("Assign", new Color(40, 167, 69));
        JButton homeBtn = createButton("Home", new Color(0,123,255));
        JButton logoutBtn = createButton("Logout", new Color(220, 53, 69));

        assignBtn.addActionListener(e -> {
            try {
                int carid = Integer.parseInt(carIdField.getText());
                String name = nameField.getText();
                String phone = phoneField.getText();
                String startdate = startDateField.getText();
                String enddate = endDateField.getText();     // format: yyyy-MM-dd
                int totalcost = Integer.parseInt(totalCostField.getText());

                    int result = DBconniction.executeUpdate(
                            "INSERT INTO rental_history (car_id, customer_name, customer_phone, rent_date, return_date, total_cost) VALUES (?, ?, ?, ?, ?, ?)",
                            carid, name, phone, startdate, enddate, totalcost
                    );
                    if (result > 0) {
                        DBconniction.executeUpdate(
                                "UPDATE cars_for_rent SET availability='rented' WHERE rent_id=?",
                                carid
                        );
                        carIdField.setText("");
                        nameField.setText("");
                        phoneField.setText("");
                        startDateField.setText("");
                        endDateField.setText("");
                        totalCostField.setText("");
                        carIdField.requestFocus();

                        JOptionPane.showMessageDialog(this, "Car rented successfully ");

                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to record rental ");
                    }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Car ID and Total Cost must be valid numbers!");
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

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.add(assignBtn);
        btnPanel.add(homeBtn);

        formPanel.add(btnPanel);
        btnPanel.add(logoutBtn);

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
