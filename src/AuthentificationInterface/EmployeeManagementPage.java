package AuthentificationInterface;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class EmployeeManagementPage {
    private static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/SOCOMPANY";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    public EmployeeManagementPage() {
        JFrame frame = new JFrame("Gestion des Employés");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 700);
        frame.setLocationRelativeTo(null);

        // Ajouter une barre de menu
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");
        JMenuItem homeMenuItem = new JMenuItem("Home");

        homeMenuItem.addActionListener(e -> {
            frame.dispose(); // Ferme la fenêtre actuelle
            new AdminPage(); // Lance la classe AdminPage
        });

        menu.add(homeMenuItem);
        menuBar.add(menu);
        frame.setJMenuBar(menuBar);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(35, 35, 35));

        JLabel titleLabel = new JLabel("Gestion des Employés");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(350, 20, 400, 30);

        JButton addEmployeeButton = new JButton("Ajouter Employé");
        JButton updateEmployeeButton = new JButton("Modifier Employé");
        JButton deleteEmployeeButton = new JButton("Supprimer Employé");
        JButton refreshButton = new JButton("Rafraîchir Liste");
        JButton salaryFilterButton = new JButton("Filtrer par Salaire");
        JButton backButton = new JButton("Retour"); // Nouveau bouton "Retour"

        addEmployeeButton.setBounds(50, 100, 200, 40);
        updateEmployeeButton.setBounds(50, 160, 200, 40);
        deleteEmployeeButton.setBounds(50, 220, 200, 40);
        refreshButton.setBounds(50, 280, 200, 40);
        salaryFilterButton.setBounds(50, 340, 200, 40);
        backButton.setBounds(50, 400, 200, 40); // Dimensions et position du bouton

        JTable employeeTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(employeeTable);
        scrollPane.setBounds(300, 150, 580, 450);

        for (JButton button : new JButton[]{addEmployeeButton, updateEmployeeButton, deleteEmployeeButton, refreshButton, salaryFilterButton, backButton}) {
            button.setFont(new Font("Arial", Font.BOLD, 14));
            button.setBackground(new Color(50, 150, 250));
            button.setForeground(Color.WHITE);
        }

        addEmployeeButton.addActionListener(e -> addEmployee());
        updateEmployeeButton.addActionListener(e -> updateEmployee(employeeTable));
        deleteEmployeeButton.addActionListener(e -> deleteEmployee(employeeTable));
        refreshButton.addActionListener(e -> displayEmployees(employeeTable));
        salaryFilterButton.addActionListener(e -> openSalaryFilterWindow(employeeTable));
        backButton.addActionListener(e -> {
            frame.dispose(); // Ferme la fenêtre actuelle
            new AdminPage(); // Ouvre la classe PreviousPage (remplacez par la vôtre)
        });

        panel.add(titleLabel);
        panel.add(addEmployeeButton);
        panel.add(updateEmployeeButton);
        panel.add(deleteEmployeeButton);
        panel.add(refreshButton);
        panel.add(salaryFilterButton);
        panel.add(backButton); // Ajout du bouton au panel
        panel.add(scrollPane);

        frame.add(panel);
        frame.setVisible(true);

        displayEmployees(employeeTable); // Charger la liste au démarrage
    }

    private void openSalaryFilterWindow(JTable table) {
        JFrame filterFrame = new JFrame("Filtrer par Salaire");
        filterFrame.setSize(400, 200);
        filterFrame.setLocationRelativeTo(null);
        filterFrame.setLayout(new FlowLayout());

        JLabel conditionLabel = new JLabel("Condition : Salaire");
        JComboBox<String> operators = new JComboBox<>(new String[]{">", "<", "=", ">=", "<="});
        JTextField valueField = new JTextField(10);
        JButton applyButton = new JButton("Appliquer");

        applyButton.addActionListener(e -> {
            String operator = (String) operators.getSelectedItem();
            String value = valueField.getText();
            filterEmployeesBySalary(table, operator, value);
            filterFrame.dispose();
        });

        filterFrame.add(conditionLabel);
        filterFrame.add(operators);
        filterFrame.add(valueField);
        filterFrame.add(applyButton);
        filterFrame.setVisible(true);
    }

    private void filterEmployeesBySalary(JTable table, String operator, String value) {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM employes WHERE Salaire " + operator + " ?")) {

            stmt.setDouble(1, Double.parseDouble(value));
            ResultSet rs = stmt.executeQuery();

            DefaultTableModel model = new DefaultTableModel(new String[]{"ID_Employe", "Prenom", "Nom", "Poste", "Salaire"}, 0);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("ID_Employe"),
                        rs.getString("Prenom"),
                        rs.getString("Nom"),
                        rs.getString("Poste"),
                        rs.getDouble("Salaire")
                });
            }

            table.setModel(model);
        } catch (SQLException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Erreur lors du filtrage : " + ex.getMessage());
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

private void addEmployee() {
    JTextField firstNameField = new JTextField();
    JTextField lastNameField = new JTextField();
    JTextField positionField = new JTextField();
    JTextField salaryField = new JTextField();

    Object[] fields = {
        "Prénom :", firstNameField,
        "Nom :", lastNameField,
        "Poste :", positionField,
        "Salaire :", salaryField
    };

    int option = JOptionPane.showConfirmDialog(null, fields, "Ajouter un Employé", JOptionPane.OK_CANCEL_OPTION);

    if (option == JOptionPane.OK_OPTION) {
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();

        // Check if employee already exists
        if (employeeExists(firstName, lastName)) {
            JOptionPane.showMessageDialog(null, "L'employé existe déjà !");
            return;
        }

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO employes (Nom, Prenom, Poste, Salaire) VALUES (?, ?, ?, ?)")) {

            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, positionField.getText());
            stmt.setDouble(4, Double.parseDouble(salaryField.getText()));

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Employé ajouté avec succès !");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
        }
    }
}


private void updateEmployee(JTable table) {
    int selectedRow = table.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(null, "Veuillez sélectionner un employé à modifier.");
        return;
    }

    int employeeId;
    try {
        employeeId = (int) table.getValueAt(selectedRow, 0);
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(null, "Erreur de sélection de l'ID de l'employé : " + ex.getMessage());
        return;
    }

    JTextField firstNameField = new JTextField(table.getValueAt(selectedRow, 1).toString());
    JTextField lastNameField = new JTextField(table.getValueAt(selectedRow, 2).toString());
    JTextField positionField = new JTextField(table.getValueAt(selectedRow, 3).toString());
    JTextField salaryField = new JTextField(table.getValueAt(selectedRow, 4).toString());

    Object[] fields = {
        "Prénom :", firstNameField,
        "Nom :", lastNameField,
        "Poste :", positionField,
        "Salaire :", salaryField
    };

    int option = JOptionPane.showConfirmDialog(null, fields, "Modifier un Employé", JOptionPane.OK_CANCEL_OPTION);

    if (option == JOptionPane.OK_OPTION) {
        try {
            double salary = Double.parseDouble(salaryField.getText());

            try (Connection conn = getConnection();
                 PreparedStatement stmt = conn.prepareStatement("UPDATE employes SET Prenom = ?, Nom = ?, Poste = ?, Salaire = ? WHERE ID_Employe = ?")) {

                stmt.setString(1, firstNameField.getText());
                stmt.setString(2, lastNameField.getText());
                stmt.setString(3, positionField.getText());
                stmt.setDouble(4, salary);
                stmt.setInt(5, employeeId);

                int rowsAffected = stmt.executeUpdate();
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(null, "Employé modifié avec succès !");
                } else {
                    JOptionPane.showMessageDialog(null, "Aucune modification effectuée. Vérifiez l'ID de l'employé.");
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Le salaire doit être un nombre valide !");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la modification : " + ex.getMessage());
        }
    }
}


private void deleteEmployee(JTable table) {
    int selectedRow = table.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(null, "Veuillez sélectionner un employé à supprimer.");
        return;
    }

    int employeeId;
    try {
        employeeId = (int) table.getValueAt(selectedRow, 0);
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(null, "Erreur de sélection de l'ID de l'employé : " + ex.getMessage());
        return;
    }

    int option = JOptionPane.showConfirmDialog(null, "Voulez-vous vraiment supprimer cet employé ?", "Confirmation", JOptionPane.YES_NO_OPTION);

    if (option == JOptionPane.YES_OPTION) {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM employes WHERE ID_Employe = ?")) {

            stmt.setInt(1, employeeId);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Employé supprimé avec succès !");
            } else {
                JOptionPane.showMessageDialog(null, "Aucun employé trouvé avec cet ID.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la suppression : " + ex.getMessage());
        }
    }
}

private void displayEmployees(JTable table) {
    try (Connection conn = getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM employes")) {

        DefaultTableModel model = new DefaultTableModel(new String[]{"ID_Employe", "Prenom", "Nom", "Poste", "Salaire"}, 0);

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("ID_Employe"),
                rs.getString("Prenom"),
                rs.getString("Nom"),
                rs.getString("Poste"),
                rs.getDouble("Salaire")
            });
        }

        table.setModel(model);
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
    }
}

private boolean employeeExists(String firstName, String lastName) {
    String query = "SELECT COUNT(*) FROM employes WHERE Prenom = ? AND Nom = ?";
    
    try (Connection conn = getConnection();
         PreparedStatement stmt = conn.prepareStatement(query)) {

        stmt.setString(1, firstName);
        stmt.setString(2, lastName);

        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1) > 0; // If count > 0, employee exists
            }
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
    }
    return false; // Return false if there's an error or no matching employee
}

}
