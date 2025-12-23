package AuthentificationInterface;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;

public class SalesManagementPage {
    private static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/SOCOMPANY";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    public SalesManagementPage() {
        JFrame frame = new JFrame("Gestion des Ventes");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 700);
        frame.setLocationRelativeTo(null);

        // Créer un MenuBar
        JMenuBar menuBar = new JMenuBar();

        // Créer un JMenu
        JMenu homeMenu = new JMenu("Accueil");

        // Créer un JMenuItem pour "Home"
        JMenuItem homeMenuItem = new JMenuItem("Home");
        homeMenuItem.addActionListener(e -> {
            // Remplacer par la classe AdminPage pour naviguer vers celle-ci
            new AdminPage();  // Crée une nouvelle instance de AdminPage
            frame.dispose(); // Ferme la fenêtre actuelle de SalesManagementPage
        });

        // Ajouter le JMenuItem au JMenu
        homeMenu.add(homeMenuItem);

        // Ajouter le JMenu au MenuBar
        menuBar.add(homeMenu);

        // Assigner le MenuBar à la JFrame
        frame.setJMenuBar(menuBar);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(35, 35, 35));

        JLabel titleLabel = new JLabel("Gestion des Ventes");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(350, 20, 400, 30);

        JButton addSaleButton = new JButton("Ajouter Vente");
        JButton updateSaleButton = new JButton("Modifier Vente");
        JButton deleteSaleButton = new JButton("Supprimer Vente");
        JButton refreshButton = new JButton("Rafraîchir Liste");
        JButton sortButton = new JButton("Trier");
        JButton filterButton = new JButton("Appliquer Filtre");
        JButton totalSalesButton = new JButton("Total Ventes par Produit");

        addSaleButton.setBounds(50, 100, 200, 40);
        updateSaleButton.setBounds(50, 160, 200, 40);
        deleteSaleButton.setBounds(50, 220, 200, 40);
        refreshButton.setBounds(50, 280, 200, 40);
        totalSalesButton.setBounds(50, 340, 200, 40); // New button for total sales per product

        JComboBox<String> filterOptions = new JComboBox<>(new String[]{"Employé", "Produit", "Date"});
        filterOptions.setBounds(300, 100, 120, 30);

        JTextField searchField = new JTextField();
        searchField.setBounds(450, 100, 200, 30);

        filterButton.setBounds(670, 100, 100, 30);
        sortButton.setBounds(780, 100, 100, 30);

        JTable saleTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(saleTable);
        scrollPane.setBounds(300, 150, 580, 450);

        // Set styles for buttons
        for (JButton button : new JButton[]{addSaleButton, updateSaleButton, deleteSaleButton, refreshButton, filterButton, sortButton, totalSalesButton}) {
            button.setFont(new Font("Arial", Font.BOLD, 14));
            button.setBackground(new Color(50, 150, 250));
            button.setForeground(Color.WHITE);
        }

        addSaleButton.addActionListener(e -> addSale());
        updateSaleButton.addActionListener(e -> updateSale(saleTable));
        deleteSaleButton.addActionListener(e -> deleteSale(saleTable));
        refreshButton.addActionListener(e -> displaySales(saleTable));
        filterButton.addActionListener(e -> filterSales(saleTable, filterOptions.getSelectedItem().toString(), searchField.getText()));
        sortButton.addActionListener(e -> sortSales(saleTable));
        totalSalesButton.addActionListener(e -> showTotalSalesByProduct());

        panel.add(titleLabel);
        panel.add(addSaleButton);
        panel.add(updateSaleButton);
        panel.add(deleteSaleButton);
        panel.add(refreshButton);
        panel.add(filterOptions);
        panel.add(searchField);
        panel.add(filterButton);
        panel.add(sortButton);
        panel.add(totalSalesButton); // Add the new button to the panel
        panel.add(scrollPane);

        frame.add(panel);
        frame.setVisible(true);

        displaySales(saleTable); // Load the sales list at startup
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
    
    private JMenuBar createMenuBar(JFrame frame) {
        // Create Menu bar
        JMenuBar menuBar = new JMenuBar();
        
        // Create "Fichier" menu
        JMenu fileMenu = new JMenu("Fichier");
        JMenuItem logoutItem = new JMenuItem("Déconnexion");
        logoutItem.addActionListener(e -> {
            int option = JOptionPane.showConfirmDialog(frame, "Voulez-vous vraiment vous déconnecter ?");
            if (option == JOptionPane.YES_OPTION) {
                frame.dispose();
                // Add logic for logout action (e.g., redirect to login page)
            }
        });
        fileMenu.add(logoutItem);
        
        // Create "Aide" menu
        JMenu helpMenu = new JMenu("Aide");
        JMenuItem helpItem = new JMenuItem("Aide");
        helpItem.addActionListener(e -> {
            // Add logic for opening help documentation or guide
            JOptionPane.showMessageDialog(frame, "Documentation d'aide :\nComment utiliser la gestion des ventes...");
        });
        helpMenu.add(helpItem);
        
        // Add menus to menu bar
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        
        return menuBar;
    }

    // Helper method to format the date
    private String formatDate(java.util.Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(date);
    }

    private void addSale() {
        JTextField employeeIdField = new JTextField();
        JTextField productIdField = new JTextField();
        JTextField quantityField = new JTextField();
        JTextField dateField = new JTextField();

        Object[] fields = {
            "ID Employé :", employeeIdField,
            "ID Produit :", productIdField,
            "Quantité :", quantityField,
            "Date Vente :", dateField
        };

        int option = JOptionPane.showConfirmDialog(null, fields, "Ajouter une Vente", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = getConnection();
                 PreparedStatement stmt = conn.prepareStatement("INSERT INTO ventes (ID_Employe, ID_Produit, Quantity, Date_Vente) VALUES (?, ?, ?, ?)")) {

                stmt.setInt(1, Integer.parseInt(employeeIdField.getText()));
                stmt.setInt(2, Integer.parseInt(productIdField.getText()));
                stmt.setInt(3, Integer.parseInt(quantityField.getText()));
                stmt.setDate(4, Date.valueOf(dateField.getText())); // Ensure the date is in 'yyyy-MM-dd' format

                stmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Vente ajoutée avec succès !");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
            }
        }
    }

    private void updateSale(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner une vente à modifier.");
            return;
        }

        int saleId = (int) table.getValueAt(selectedRow, 0);
        JTextField employeeIdField = new JTextField(table.getValueAt(selectedRow, 1).toString());
        JTextField productIdField = new JTextField(table.getValueAt(selectedRow, 2).toString());
        JTextField quantityField = new JTextField(table.getValueAt(selectedRow, 3).toString());
        JTextField dateField = new JTextField(table.getValueAt(selectedRow, 4).toString());

        Object[] fields = {
            "ID Employé :", employeeIdField,
            "ID Produit :", productIdField,
            "Quantité :", quantityField,
            "Date Vente :", dateField
        };

        int option = JOptionPane.showConfirmDialog(null, fields, "Modifier une Vente", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = getConnection();
                 PreparedStatement stmt = conn.prepareStatement("UPDATE ventes SET ID_Employe = ?, ID_Produit = ?, Quantity = ?, Date_Vente = ? WHERE ID_Vente = ?")) {

                stmt.setInt(1, Integer.parseInt(employeeIdField.getText()));
                stmt.setInt(2, Integer.parseInt(productIdField.getText()));
                stmt.setInt(3, Integer.parseInt(quantityField.getText()));
                stmt.setDate(4, Date.valueOf(dateField.getText()));
                stmt.setInt(5, saleId);

                stmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Vente modifiée avec succès !");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur lors de la modification : " + ex.getMessage());
            }
        }
    }

    private void deleteSale(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner une vente à supprimer.");
            return;
        }

        int saleId = (int) table.getValueAt(selectedRow, 0);

        int option = JOptionPane.showConfirmDialog(null, "Voulez-vous vraiment supprimer cette vente ?", "Confirmation", JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {
            try (Connection conn = getConnection();
                 PreparedStatement stmt = conn.prepareStatement("DELETE FROM ventes WHERE ID_Vente = ?")) {

                stmt.setInt(1, saleId);
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Vente supprimée avec succès !");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur lors de la suppression : " + ex.getMessage());
            }
        }
    }

    private void filterSales(JTable table, String attribute, String value) {
        String columnName = "";
        switch (attribute) {
            case "Employé":
                columnName = "ID_Employe";
                break;
            case "Produit":
                columnName = "ID_Produit";
                break;
            case "Date":
                columnName = "Date_Vente";
                break;
        }

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM ventes WHERE " + columnName + " LIKE ?")) {

            stmt.setString(1, "%" + value + "%");
            ResultSet rs = stmt.executeQuery();

            DefaultTableModel model = new DefaultTableModel(new String[]{"ID_Vente", "ID_Employe", "ID_Produit", "Quantité", "Date_Vente"}, 0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("ID_Vente"),
                    rs.getInt("ID_Employe"),
                    rs.getInt("ID_Produit"),
                    rs.getInt("Quantity"),
                    rs.getDate("Date_Vente")
                });
            }

            table.setModel(model);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
        }
    }

    private void sortSales(JTable table) {
        Object[] options = {"Date (Croissant)", "Quantité (Croissant)"};
        int choice = JOptionPane.showOptionDialog(null, "Trier par :", "Trier", JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        String query;
        if (choice == 0) {
            query = "SELECT * FROM ventes ORDER BY Date_Vente ASC";
        } else if (choice == 1) {
            query = "SELECT * FROM ventes ORDER BY Quantity ASC";
        } else {
            return;
        }

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            DefaultTableModel model = new DefaultTableModel(new String[]{"ID_Vente", "ID_Employe", "ID_Produit", "Quantité", "Date_Vente"}, 0);

            while (rs.next()) {
                model.addRow(new Object[] {
                    rs.getInt("ID_Vente"),
                    rs.getInt("ID_Employe"),
                    rs.getInt("ID_Produit"),
                    rs.getInt("Quantity"),
                    rs.getDate("Date_Vente")
                });
            }

            table.setModel(model);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
        }
    }

    private void displaySales(JTable table) {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM ventes")) {

            DefaultTableModel model = new DefaultTableModel(new String[]{"ID_Vente", "ID_Employe", "ID_Produit", "Quantité", "Date_Vente"}, 0);

            while (rs.next()) {
                model.addRow(new Object[] {
                    rs.getInt("ID_Vente"),
                    rs.getInt("ID_Employe"),
                    rs.getInt("ID_Produit"),
                    rs.getInt("Quantity"),
                    rs.getDate("Date_Vente")
                });
            }

            table.setModel(model);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
        }
    }

    private void showTotalSalesByProduct() {
        JTextField productIdField = new JTextField();
        Object[] fields = {
            "ID Produit :", productIdField
        };

        int option = JOptionPane.showConfirmDialog(null, fields, "Total des Ventes par Produit", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = getConnection();
                 PreparedStatement stmt = conn.prepareStatement(
                         "SELECT SUM(Quantity) FROM ventes WHERE ID_Produit = ?")) {

                stmt.setInt(1, Integer.parseInt(productIdField.getText()));
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    int totalSales = rs.getInt(1);
                    JOptionPane.showMessageDialog(null, "Total des ventes pour ce produit : " + totalSales);
                } else {
                    JOptionPane.showMessageDialog(null, "Aucune vente trouvée pour ce produit.");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
            }
        }
    }
}
