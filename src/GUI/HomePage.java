package GUI;

import javax.swing.*;
import java.awt.*;

public class HomePage extends JFrame {

    public HomePage() {
        setTitle("Home");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(20, 20));

        //title
        JLabel title = new JLabel("CAR SHOEROOM SYSTEM ");
        title.setFont(new Font("Arial", Font.BOLD, 38));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        add(title, BorderLayout.NORTH);

        //button sittengs
        JPanel btnPanel = new JPanel(new GridLayout(5, 2, 25, 25));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(40,40,40,40));

        //PROGRAM FUNCTIONS
        btnPanel.add(createButtonWithDescription("User", "Authorized Users ", new Color(1, 128, 15, 255), e -> {
            new UsersPage().setVisible(true);
            this.dispose();
        }));
        btnPanel.add(createButtonWithDescription("Buy", "Cars For Sale ", new Color(75, 99, 239, 255), e -> {
            SalePage sale =new SalePage();
            sale.setVisible(true);
            this.dispose();
        }));

        btnPanel.add(createButtonWithDescription("Employees", "Employees of Showroom", new Color(1, 128, 15, 255), e -> {
            new EmployeesPage().setVisible(true);
            this.dispose();
        }));
        btnPanel.add(createButtonWithDescription("Rent", "Cars For Rent ", new Color(75, 99, 239, 255), e -> {
            new RentPage().setVisible(true);
            this.dispose();
        }));

        btnPanel.add(createButtonWithDescription("Services", "Available Services ", new Color(75, 99, 239, 255), e ->{
            new ServicesPage().setVisible(true);
            this.dispose();
        }));
        btnPanel.add(createButtonWithDescription("Service History", "Service Records", new Color(255, 141, 7, 255), e ->{
            new ServiceHistoryPage().setVisible(true);
            this.dispose();
        }));

        btnPanel.add(createButtonWithDescription("Rental History", "Rental Records", new Color(255, 141, 7, 255), e -> {
            new RentalHistoryPage().setVisible(true);
            this.dispose();
        }));
        btnPanel.add(createButtonWithDescription("Sales History", "Sales Records", new Color(255, 141, 7, 255), e -> {
            new SalesHistoryPage().setVisible(true);
            this.dispose();
        }));

        btnPanel.add(createButtonWithDescription("Logout", "Logout from the system", new Color(255, 0, 0, 255), e ->{
            new LoginPage().setVisible(true);
            this.dispose();
        }));

        add(btnPanel, BorderLayout.CENTER);
    }

    //function
    private JPanel createButtonWithDescription(String buttonText, String description, Color color, java.awt.event.ActionListener action) {
        JPanel panel = new JPanel(new BorderLayout(10,0));

        JButton btn = new JButton("<html><center>" + buttonText + "</center></html>");
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 22));
        btn.setPreferredSize(new Dimension(220, 80));
        btn.setFocusPainted(false);
        btn.addActionListener(action);

        JLabel desc = new JLabel(description);
        desc.setFont(new Font("Arial", Font.PLAIN, 16));

        panel.add(btn, BorderLayout.WEST);
        panel.add(desc, BorderLayout.CENTER);

        return panel;
    }


}
