package AuthentificationInterface;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ProductManagementPage {
    private static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/SOCOMPANY";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    public ProductManagementPage() {
        JFrame frame = new JFrame("Gestion des Produits");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 700);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(35, 35, 35));

        JLabel titleLabel = new JLabel("Gestion des Produits");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(350, 20, 400, 30);

        // Other buttons
        JButton addProductButton = new JButton("Ajouter Produit");
        JButton updateProductButton = new JButton("Modifier Produit");
        JButton deleteProductButton = new JButton("Supprimer Produit");
        JButton refreshButton = new JButton("Rafraîchir Liste");
        JButton sortButton = new JButton("Trier");
        JButton filterButton = new JButton("Appliquer Filtre");
        JButton outOfStockButton = new JButton("Produits Hors Stock");

        addProductButton.setBounds(50, 100, 200, 40);
        updateProductButton.setBounds(50, 160, 200, 40);
        deleteProductButton.setBounds(50, 220, 200, 40);
        refreshButton.setBounds(50, 280, 200, 40);
        outOfStockButton.setBounds(50, 340, 200, 40);

        JComboBox<String> filterOptions = new JComboBox<>(new String[]{"Nom", "Prix", "Quantity"});
        filterOptions.setBounds(300, 100, 120, 30);

        JTextField searchField = new JTextField();
        searchField.setBounds(450, 100, 200, 30);

        filterButton.setBounds(670, 100, 100, 30);
        sortButton.setBounds(780, 100, 100, 30);

        JTable productTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(productTable);
        scrollPane.setBounds(300, 150, 580, 450);

        for (JButton button : new JButton[]{addProductButton, updateProductButton, deleteProductButton, refreshButton, filterButton, sortButton, outOfStockButton}) {
            button.setFont(new Font("Arial", Font.BOLD, 14));
            button.setBackground(new Color(50, 150, 250));
            button.setForeground(Color.WHITE);
        }

        // Action listeners for buttons
        addProductButton.addActionListener(e -> addProduct());
        updateProductButton.addActionListener(e -> updateProduct(productTable));
        deleteProductButton.addActionListener(e -> deleteProduct(productTable));
        refreshButton.addActionListener(e -> displayProducts(productTable));
        filterButton.addActionListener(e -> {
            String selectedAttribute = filterOptions.getSelectedItem().toString();
            String searchValue = searchField.getText();
            String quantityCondition = "";
            if (selectedAttribute.equals("Quantity")) { quantityCondition = searchValue; }
            filterProducts(productTable, selectedAttribute, searchValue, quantityCondition);
        });
        sortButton.addActionListener(e -> sortProducts(productTable));
        outOfStockButton.addActionListener(e -> displayOutOfStockProducts(productTable));

        // Menu bar with Home button
        JMenuBar menuBar = new JMenuBar();
        JMenu navigationMenu = new JMenu("Menu");
        JMenuItem homeMenuItem = new JMenuItem("Home");

        // Home button action listener
        homeMenuItem.addActionListener(e -> {
            // Close the current window
            frame.dispose();
            // Navigate to the AdminPage (replace AdminPage() with the correct class name)
            new AdminPage(); // Assuming AdminPage is the main class for the admin interface
        });

        // Add Home item to menu and menu to the menu bar
        navigationMenu.add(homeMenuItem);
        menuBar.add(navigationMenu);

        // Set the menu bar to the frame
        frame.setJMenuBar(menuBar);

        // Add components to the panel
        panel.add(titleLabel);
        panel.add(addProductButton);
        panel.add(updateProductButton);
        panel.add(deleteProductButton);
        panel.add(refreshButton);
        panel.add(filterOptions);
        panel.add(searchField);
        panel.add(filterButton);
        panel.add(sortButton);
        panel.add(outOfStockButton);
        panel.add(scrollPane);

        frame.add(panel);
        frame.setVisible(true);

        displayProducts(productTable); // Charger la liste au démarrage
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    private boolean productExists(String name) {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM produits WHERE Nom = ?")) {
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
        }
        return false;
    }

    private void addProduct() {
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField quantityField = new JTextField();

        Object[] fields = {
            "Nom :", nameField,
            "Prix :", priceField,
            "Quantity :", quantityField
        };

        int option = JOptionPane.showConfirmDialog(null, fields, "Ajouter un Produit", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            String name = nameField.getText();

            if (productExists(name)) {
                JOptionPane.showMessageDialog(null, "Le produit existe déjà !");
                return;
            }

            try (Connection conn = getConnection();
                 PreparedStatement stmt = conn.prepareStatement("INSERT INTO produits (Nom, Prix, Quantity) VALUES (?, ?, ?)")) {

                stmt.setString(1, name);
                stmt.setDouble(2, Double.parseDouble(priceField.getText()));  // Prix is now a double
                stmt.setInt(3, Integer.parseInt(quantityField.getText()));

                stmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Produit ajouté avec succès !");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
            }
        }
    }

    private void filterProducts(JTable table, String attribute, String value, String quantityCondition) {
        try (Connection conn = getConnection()) {
            String query = "SELECT * FROM produits WHERE " + attribute + " LIKE ?";

            if (attribute.equals("Quantity") && quantityCondition != null && !quantityCondition.isEmpty()) {
                query = "SELECT * FROM produits WHERE Quantity = ?";
            }

            PreparedStatement stmt = conn.prepareStatement(query);
            
            if (!attribute.equals("Quantity") && value != null) {
                stmt.setString(1, "%" + value + "%");
            } else if (attribute.equals("Quantity") && quantityCondition != null) {
                stmt.setInt(1, Integer.parseInt(quantityCondition));
            }

            ResultSet rs = stmt.executeQuery();

            DefaultTableModel model = new DefaultTableModel(new String[]{"ID_Produit", "Nom", "Prix", "Quantity"}, 0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("ID_Produit"),
                    rs.getString("Nom"),
                    rs.getDouble("Prix"),
                    rs.getInt("Quantity")
                });
            }

            table.setModel(model);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
        }
    }

    private void updateProduct(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner un produit à modifier.");
            return;
        }

        int productId;
        try {
            productId = (int) table.getValueAt(selectedRow, 0);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erreur de sélection de l'ID du produit : " + ex.getMessage());
            return;
        }

        JTextField nameField = new JTextField(table.getValueAt(selectedRow, 1).toString());
        JTextField priceField = new JTextField(table.getValueAt(selectedRow, 2).toString());
        JTextField quantityField = new JTextField(table.getValueAt(selectedRow, 3).toString());

        Object[] fields = {
            "Nom :", nameField,
            "Prix :", priceField,
            "Quantity :", quantityField
        };

        int option = JOptionPane.showConfirmDialog(null, fields, "Modifier un Produit", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                double price = Double.parseDouble(priceField.getText());
                int quantity = Integer.parseInt(quantityField.getText());

                try (Connection conn = getConnection();
                     PreparedStatement stmt = conn.prepareStatement("UPDATE produits SET Nom = ?, Prix = ?, Quantity = ? WHERE ID_Produit = ?")) {

                    stmt.setString(1, nameField.getText());
                    stmt.setDouble(2, price);
                    stmt.setInt(3, quantity);
                    stmt.setInt(4, productId);

                    int rowsAffected = stmt.executeUpdate();
                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(null, "Produit modifié avec succès !");
                    } else {
                        JOptionPane.showMessageDialog(null, "Aucune modification effectuée. Vérifiez l'ID du produit.");
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "La Quantity et le prix doivent être des nombres valides !");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur lors de la modification : " + ex.getMessage());
            }
        }
    }

    private void sortProducts(JTable table) {
        Object[] options = {"Nom (A-Z)", "Quantity (Petit à Grand)", "Prix (Bas à Haut)"};
        int choice = JOptionPane.showOptionDialog(null, "Trier par :", "Trier", JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        String query;
        if (choice == 0) {
            query = "SELECT * FROM produits ORDER BY Nom ASC";
        } else if (choice == 1) {
            query = "SELECT * FROM produits ORDER BY Quantity ASC";
        } else {
            query = "SELECT * FROM produits ORDER BY Prix ASC";
        }

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            DefaultTableModel model = new DefaultTableModel(new String[]{"ID_Produit", "Nom", "Prix", "Quantity"}, 0);

            while (rs.next()) {
                model.addRow(new Object[] {
                    rs.getInt("ID_Produit"),
                    rs.getString("Nom"),
                    rs.getDouble("Prix"),
                    rs.getInt("Quantity")
                });
            }

            table.setModel(model);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
        }
    }

    private void deleteProduct(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner un produit à supprimer.");
            return;
        }

        int productId;
        try {
            productId = (int) table.getValueAt(selectedRow, 0);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erreur de sélection de l'ID du produit : " + ex.getMessage());
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(null, "Êtes-vous sûr de vouloir supprimer ce produit ?", "Supprimer Produit", JOptionPane.YES_NO_OPTION);

        if (confirmation == JOptionPane.YES_OPTION) {
            try (Connection conn = getConnection();
                 PreparedStatement stmt = conn.prepareStatement("DELETE FROM produits WHERE ID_Produit = ?")) {

                stmt.setInt(1, productId);
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Produit supprimé avec succès !");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
            }
        }
    }

    private void displayOutOfStockProducts(JTable table) {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM produits WHERE Quantity = 0");
             ResultSet rs = stmt.executeQuery()) {

            DefaultTableModel model = new DefaultTableModel(new String[]{"ID_Produit", "Nom", "Prix", "Quantity"}, 0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("ID_Produit"),
                    rs.getString("Nom"),
                    rs.getDouble("Prix"),
                    rs.getInt("Quantity")
                });
            }

            table.setModel(model);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
        }
    }

    private void displayProducts(JTable table) {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM produits");
             ResultSet rs = stmt.executeQuery()) {

            DefaultTableModel model = new DefaultTableModel(new String[]{"ID_Produit", "Nom", "Prix", "Quantity"}, 0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("ID_Produit"),
                    rs.getString("Nom"),
                    rs.getDouble("Prix"),
                    rs.getInt("Quantity")
                });
            }

            table.setModel(model);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
        }
    }


}
