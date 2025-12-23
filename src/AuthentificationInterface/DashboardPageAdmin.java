package AuthentificationInterface;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class DashboardPageAdmin {
    // Database connection details
    private static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/SOCOMPANY";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    public DashboardPageAdmin() {
        // Create the main dashboard frame
        JFrame frame = new JFrame("Dashboard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLayout(new BorderLayout());

        // Create a MenuBar
        JMenuBar menuBar = new JMenuBar();

        // Create a Menu
        JMenu homeMenu = new JMenu("Menu");

        // Create a MenuItem for "Home"
        JMenuItem homeMenuItem = new JMenuItem("Home");
        homeMenuItem.addActionListener(e -> {
            // Create a new instance of the AdminPage
            new AdminPage();
            frame.dispose(); // Close the current DashboardPage window
        });

        // Add the MenuItem to the Menu
        homeMenu.add(homeMenuItem);

        // Add the Menu to the MenuBar
        menuBar.add(homeMenu);

        // Assign the MenuBar to the JFrame
        frame.setJMenuBar(menuBar);

        // Create a panel to display graphs side by side
        JPanel graphPanel = new JPanel(new GridLayout(1, 2));
        graphPanel.add(createEmployeeRankingPanel());
        graphPanel.add(createTopProductsPanel());

        // Add the graph panel to the center of the frame
        frame.add(graphPanel, BorderLayout.CENTER);

        // Display total revenue at the bottom of the frame
        double totalRevenue = getTotalRevenue();
        JLabel revenueLabel = new JLabel("Revenus Totaux : " + totalRevenue + " TND", SwingConstants.CENTER);
        revenueLabel.setFont(new Font("Arial", Font.BOLD, 18));
        revenueLabel.setForeground(Color.BLUE);
        frame.add(revenueLabel, BorderLayout.SOUTH);

        // Make the frame visible
        frame.setVisible(true);
    }

    // Method to create the employee ranking bar chart panel
    private JPanel createEmployeeRankingPanel() {
        Map<String, Integer> employeeSales = new HashMap<>();

        // Fetch sales data for employees
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT ID_Employe, SUM(Quantity) AS TotalSales FROM ventes GROUP BY ID_Employe ORDER BY TotalSales DESC")) {

            while (rs.next()) {
                String employeeId = "Employé " + rs.getInt("ID_Employe");
                int totalSales = rs.getInt("TotalSales");
                employeeSales.put(employeeId, totalSales);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la récupération des données des employés: " + e.getMessage());
        }

        // Return a BarChartPanel with employee sales data
        return new BarChartPanel("Classement des Employés", "Employés", "Ventes", employeeSales);
    }

    // Method to create the top products pie chart panel
    private JPanel createTopProductsPanel() {
        Map<String, Integer> productSales = new HashMap<>();

        // Fetch sales data for top products
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT ID_Produit, SUM(Quantity) AS TotalSales FROM ventes GROUP BY ID_Produit ORDER BY TotalSales DESC LIMIT 5")) {

            while (rs.next()) {
                String productId = "Produit " + rs.getInt("ID_Produit");
                int totalSales = rs.getInt("TotalSales");
                productSales.put(productId, totalSales);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la récupération des données des produits: " + e.getMessage());
        }

        // Return a PieChartPanel with product sales data
        return new PieChartPanel("Produits les Plus Vendus", productSales);
    }

    // Method to calculate total revenue
    private double getTotalRevenue() {
        double totalRevenue = 0;

        // Fetch total revenue from the database
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT SUM(ventes.Quantity * produits.Prix) AS TotalRevenue FROM ventes JOIN produits ON ventes.ID_Produit = produits.ID_Produit")) {

            if (rs.next()) {
                totalRevenue = rs.getDouble("TotalRevenue");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erreur lors du calcul des revenus: " + e.getMessage());
        }

        return totalRevenue;
    }
}
