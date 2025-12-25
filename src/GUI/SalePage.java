package GUI;

import DB.DBconniction;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SalePage extends JFrame {

    public SalePage() {

        setTitle("sale Page");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //table
        String[] columns = {"CAR ID", "Brand", "Model", "Category", "Year", "Color", "price", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setPreferredSize(new Dimension(1100, 0));
        add(tableScroll, BorderLayout.EAST);
        try {

            ResultSet rs = DBconniction.executeQuery(
                    "SELECT car_id, brand, model, category, year, color,price, status FROM cars_for_sale"
            );

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("car_id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getString("category"),
                        rs.getInt("year"),
                        rs.getString("color"),
                        rs.getDouble("price"),
                        rs.getString("status")
                });
            }

        } catch (SQLException e) {
        }


        //form
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30,30,30,30));

        JLabel title = new JLabel("sale Page");
        title.setFont(new Font("Arial", Font.BOLD, 38));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField carIdField = createInput();
        JTextField nameField = createInput();
        JTextField phoneField = createInput();
        JTextField saleDateField = createInput();
        JTextField totalCostField = createInput();

        formPanel.add(title);
        formPanel.add(Box.createVerticalStrut(35));

        formPanel.add(new JLabel("Car ID"));
        formPanel.add(carIdField);
        formPanel.add(Box.createVerticalStrut(30));

        formPanel.add(new JLabel("Customer Name"));
        formPanel.add(nameField);
        formPanel.add(Box.createVerticalStrut(30));

        formPanel.add(new JLabel("Customer Phone"));
        formPanel.add(phoneField);
        formPanel.add(Box.createVerticalStrut(30));

        formPanel.add(new JLabel("sale Date format: yyyy-MM-dd"));
        formPanel.add(saleDateField);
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
                String startdate = saleDateField.getText();
                int totalcost = Integer.parseInt(totalCostField.getText());

                int result = DBconniction.executeUpdate(
                        "INSERT INTO sales_history (car_id, customer_name, customer_phone, sale_date, sale_price) VALUES (?, ?, ?, ?, ?)",
                        carid, name, phone, startdate, totalcost
                );
                if (result > 0) {
                    DBconniction.executeUpdate(
                            "UPDATE cars_for_sale SET status='soldout' WHERE car_id=?",
                            carid
                    );
                    carIdField.setText("");
                    nameField.setText("");
                    phoneField.setText("");
                    saleDateField.setText("");
                    totalCostField.setText("");
                    carIdField.requestFocus();

                    JOptionPane.showMessageDialog(this, "Car sold successfully ");

                } else {
                    JOptionPane.showMessageDialog(this, "Failed to record sale ");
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
