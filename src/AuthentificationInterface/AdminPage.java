package AuthentificationInterface;

import javax.swing.*;
import java.awt.*;

public class AdminPage {
    public AdminPage() {
        JFrame frame = new JFrame("Page Admin");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null); 

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(245, 245, 245));

        JLabel headerLabel = new JLabel("Page d'Administration", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(new Color(50, 50, 50));
        panel.add(headerLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 50)); 
        centerPanel.setBackground(new Color(245, 245, 245));

        JButton usersListButton = createStyledButton("Voir la Liste des Utilisateurs");
        JButton employeeManagementButton = createStyledButton("Gestion des Employés");
        JButton productManagementButton = createStyledButton("Gestion des Produits");
        JButton salesManagementButton = createStyledButton("Gestion des Ventes");
        JButton dashboardButton = createStyledButton("Dashboard"); 

        usersListButton.addActionListener(e -> {
            new UsersList(); 
            frame.dispose(); 
        });

        employeeManagementButton.addActionListener(e -> {
            new EmployeeManagementPage(); 
            frame.dispose(); 
        });

        productManagementButton.addActionListener(e -> {
            new ProductManagementPage(); 
            frame.dispose(); 
        });

        salesManagementButton.addActionListener(e -> {
            new SalesManagementPage(); 
            frame.dispose();
        });

        dashboardButton.addActionListener(e -> {
            new DashboardPageAdmin(); 
            frame.dispose();
        });

        centerPanel.add(usersListButton);
        centerPanel.add(employeeManagementButton);
        centerPanel.add(productManagementButton);
        centerPanel.add(salesManagementButton);
        centerPanel.add(dashboardButton); 

       
        panel.add(centerPanel, BorderLayout.CENTER);

        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(245, 245, 245));
        footerPanel.setLayout(new BorderLayout());
        footerPanel.add(new JLabel("© 2024 Société socompany", SwingConstants.CENTER), BorderLayout.CENTER);
        footerPanel.setPreferredSize(new Dimension(800, 30));

        panel.add(footerPanel, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        button.setBackground(new Color(50, 150, 250));
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(250, 50));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }
}
