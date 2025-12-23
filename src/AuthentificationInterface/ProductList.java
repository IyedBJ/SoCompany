package AuthentificationInterface;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class ProductList {
    public ProductList() {
        JFrame frame = new JFrame("Liste des Produits");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);

        JMenuBar menuBar = new JMenuBar();
        JMenu homeMenu = new JMenu("Menu");
        JMenuItem homeItem = new JMenuItem("Home");

        homeMenu.add(homeItem);
        menuBar.add(homeMenu);
        frame.setJMenuBar(menuBar);

        homeItem.addActionListener(e -> {
            frame.dispose(); 
            new UserPage(); 
        });

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JTable table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());

        JTextField searchField = new JTextField(15);
        JButton searchButton = new JButton("Rechercher");
        JButton sortByNameButton = new JButton("Trier par Nom");
        JButton sortByPriceButton = new JButton("Trier par Prix");

        searchButton.addActionListener(e -> searchProducts(table, searchField.getText()));

        sortByNameButton.addActionListener(e -> sortProducts(table, "Nom"));
        sortByPriceButton.addActionListener(e -> sortProducts(table, "Prix"));

        topPanel.add(new JLabel("Recherche:"));
        topPanel.add(searchField);
        topPanel.add(searchButton);
        topPanel.add(sortByNameButton);
        topPanel.add(sortByPriceButton);

        panel.add(topPanel, BorderLayout.NORTH);

        displayProducts(table);

        frame.add(panel);
        frame.setVisible(true);
    }

    private void displayProducts(JTable table) {
        String url = "jdbc:mysql://127.0.0.1:3306/socompany";
        String user = "root";
        String password = ""; 

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            String query = "SELECT * FROM produits";
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            Vector<String> columnNames = new Vector<>();
            for (int i = 1; i <= columnCount; i++) {
                columnNames.add(metaData.getColumnName(i));
            }

            Vector<Vector<Object>> data = new Vector<>();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.add(rs.getObject(i));
                }
                data.add(row);
            }

            table.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void searchProducts(JTable table, String searchTerm) {
        String url = "jdbc:mysql://127.0.0.1:3306/socompany";
        String user = "root";
        String password = ""; 

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            String query = "SELECT * FROM produits WHERE Nom LIKE ? OR Prix LIKE ?";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, "%" + searchTerm + "%");
            stmt.setString(2, "%" + searchTerm + "%");
            ResultSet rs = stmt.executeQuery();

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            Vector<String> columnNames = new Vector<>();
            for (int i = 1; i <= columnCount; i++) {
                columnNames.add(metaData.getColumnName(i));
            }

            Vector<Vector<Object>> data = new Vector<>();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.add(rs.getObject(i));
                }
                data.add(row);
            }

            table.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void sortProducts(JTable table, String column) {
        String url = "jdbc:mysql://127.0.0.1:3306/socompany";
        String user = "root";
        String password = "";

        String query = "SELECT * FROM produits ORDER BY " + column;

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            Vector<String> columnNames = new Vector<>();
            for (int i = 1; i <= columnCount; i++) {
                columnNames.add(metaData.getColumnName(i));
            }

            Vector<Vector<Object>> data = new Vector<>();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.add(rs.getObject(i));
                }
                data.add(row);
            }

            table.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
