package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import DB.DBconniction;

public class SalesHistoryPage extends JFrame {

    public SalesHistoryPage() {

        setTitle("Sales History");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10,10));

        //homebtn
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        JButton homeBtn = createButton("Home", new Color(75, 99, 239, 255));

        homeBtn.addActionListener(e -> {
            HomePage home =new HomePage();
            home.setVisible(true);
            this.dispose();
        });
        topPanel.add(homeBtn);
        add(topPanel, BorderLayout.NORTH);

        //table
        String[] columns = {"ID", "Car", "Customer", "Customer Phone", "Sales Date", "Sales Price"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        JScrollPane tableScroll = new JScrollPane(table);
        add(tableScroll, BorderLayout.CENTER);
        try {

            ResultSet rs = DBconniction.executeQuery(
                    "SELECT sale_id,car_id, customer_name,customer_phone,sale_date,sale_price  from sales_history"
            );
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("sale_id"),
                        rs.getInt("car_id"),
                        rs.getString("customer_name"),
                        rs.getString("customer_phone"),
                        rs.getDate("sale_date"),
                        rs.getDouble("sale_price"),
                });
            }
        } catch (SQLException e) {
            e.getErrorCode();

        }


    }

    //function
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setPreferredSize(new Dimension(150, 50));
        btn.setFocusPainted(false);
        return btn;
    }

}
