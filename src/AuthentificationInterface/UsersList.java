package AuthentificationInterface;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class UsersList {
    public UsersList() {
        JFrame frame = new JFrame("Liste des Utilisateurs");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null); // Centrer la fenêtre

        // Ajouter une barre de menu
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");
        JMenuItem homeMenuItem = new JMenuItem("Home");
        menu.add(homeMenuItem);
        menuBar.add(menu);
        frame.setJMenuBar(menuBar);

        // Action pour le bouton Home
        homeMenuItem.addActionListener(e -> {
            new AdminPage(); // Ouvrir la page Admin
            frame.dispose(); // Fermer la fenêtre actuelle
        });

        // Créer le panneau principal
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Ajouter une JTable pour afficher les utilisateurs
        JTable table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Afficher les utilisateurs dans la JTable
        displayUsers(table);

        frame.add(panel);
        frame.setVisible(true);
    }

    // Méthode pour récupérer et afficher les utilisateurs
    private void displayUsers(JTable table) {
        String url = "jdbc:mysql://127.0.0.1:3306/socompany";
        String user = "root";
        String password = ""; // Remplacez par votre mot de passe MySQL

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            String query = "SELECT * FROM UTILISATEURS";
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
