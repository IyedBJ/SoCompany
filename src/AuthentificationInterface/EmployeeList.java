package AuthentificationInterface;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class EmployeeList {

    public EmployeeList() {
        JFrame frame = new JFrame("Liste des Employés");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);

        // Création de la barre de menu
        JMenuBar menuBar = new JMenuBar();
        JMenu homeMenu = new JMenu("Menu");
        JMenuItem homeMenuItem = new JMenuItem("Home");

        // Action pour ouvrir la page UserPage
        homeMenuItem.addActionListener(e -> {
            new UserPage();  // Ouvre la page UserPage
            frame.dispose(); // Ferme la page actuelle
        });

        homeMenu.add(homeMenuItem);
        menuBar.add(homeMenu);
        frame.setJMenuBar(menuBar);  // Ajout de la barre de menu au frame

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Top Panel with Search Functionality
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        JLabel searchLabel = new JLabel("Recherche: ");
        JTextField searchField = new JTextField(20);
        JButton searchButton = new JButton("Rechercher");

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        panel.add(searchPanel, BorderLayout.NORTH);

        // Table for displaying employee data
        JTable table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Button for sorting
        JPanel sortPanel = new JPanel();
        sortPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        JButton sortByNameButton = new JButton("Trier par Nom");
        JButton sortByPrenomButton = new JButton("Trier par Prénom");
        JButton sortByPosteButton = new JButton("Trier par Poste");
        JButton sortBySalaireButton = new JButton("Trier par Salaire");

        sortPanel.add(sortByNameButton);
        sortPanel.add(sortByPrenomButton);
        sortPanel.add(sortByPosteButton);
        sortPanel.add(sortBySalaireButton);

        panel.add(sortPanel, BorderLayout.SOUTH);

        // Display employees in the table
        displayEmployees(table);

        // Action listener for search functionality
        searchButton.addActionListener(e -> {
            String searchTerm = searchField.getText();
            searchEmployees(searchTerm, table);
        });

        // Sort buttons actions
        sortByNameButton.addActionListener(e -> sortEmployees("nom", table));
        sortByPrenomButton.addActionListener(e -> sortEmployees("prenom", table));
        sortByPosteButton.addActionListener(e -> sortEmployees("poste", table));
        sortBySalaireButton.addActionListener(e -> sortEmployees("salaire", table));

        frame.add(panel);
        frame.setVisible(true);
    }

    // Method to display employees in the table
    private void displayEmployees(JTable table) {
        String url = "jdbc:mysql://127.0.0.1:3306/socompany";
        String user = "root";
        String password = ""; // Replace with your MySQL password

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            String query = "SELECT * FROM EMPLOYES";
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

            table.setModel(new DefaultTableModel(data, columnNames));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Method to search employees based on the search term
    private void searchEmployees(String searchTerm, JTable table) {
        String url = "jdbc:mysql://127.0.0.1:3306/socompany";
        String user = "root";
        String password = ""; // Replace with your MySQL password

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            String query = "SELECT * FROM EMPLOYES WHERE nom LIKE ? OR prenom LIKE ? OR poste LIKE ? OR salaire LIKE ?";
            PreparedStatement stmt = connection.prepareStatement(query);
            String searchPattern = "%" + searchTerm + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            stmt.setString(3, searchPattern);
            stmt.setString(4, searchPattern);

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

            table.setModel(new DefaultTableModel(data, columnNames));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Method to sort employees based on the selected column
    private void sortEmployees(String column, JTable table) {
        String url = "jdbc:mysql://127.0.0.1:3306/socompany";
        String user = "root";
        String password = ""; // Replace with your MySQL password

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            String query = "SELECT * FROM EMPLOYES ORDER BY " + column;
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

            table.setModel(new DefaultTableModel(data, columnNames));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new EmployeeList(); // Creates and displays the Employee List page
    }
}
