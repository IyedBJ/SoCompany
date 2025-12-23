package AuthentificationInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RegisterFrame {
    public RegisterFrame() {
        JFrame frame = new JFrame("Enregistrement");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 500);
        frame.setLocationRelativeTo(null); // Centre la fenêtre

        // Définir un fond dégradé moderne
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(0, 0, new Color(42, 87, 141), 0, getHeight(), new Color(58, 108, 162));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setLayout(null);

        // Titre
        JLabel titleLabel = new JLabel("Créer un compte");
        titleLabel.setFont(new Font("Roboto", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(80, 30, 250, 40);

        // Champs pour le nom d'utilisateur
        JLabel usernameLabel = new JLabel("Nom d'utilisateur");
        usernameLabel.setFont(new Font("Roboto", Font.PLAIN, 16));
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setBounds(50, 100, 150, 30);

        JTextField usernameField = new JTextField();
        usernameField.setFont(new Font("Roboto", Font.PLAIN, 14));
        usernameField.setBounds(50, 130, 300, 40);
        usernameField.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        usernameField.setBackground(new Color(255, 255, 255, 200));

        // Champs pour le mot de passe
        JLabel passwordLabel = new JLabel("Mot de passe");
        passwordLabel.setFont(new Font("Roboto", Font.PLAIN, 16));
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setBounds(50, 180, 150, 30);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(new Font("Roboto", Font.PLAIN, 14));
        passwordField.setBounds(50, 210, 300, 40);
        passwordField.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        passwordField.setBackground(new Color(255, 255, 255, 200));

        // Champs pour le rôle
        JLabel roleLabel = new JLabel("Rôle");
        roleLabel.setFont(new Font("Roboto", Font.PLAIN, 16));
        roleLabel.setForeground(Color.WHITE);
        roleLabel.setBounds(50, 260, 150, 30);

        JComboBox<String> roleComboBox = new JComboBox<>(new String[]{"Admin", "Utilisateur"});
        roleComboBox.setFont(new Font("Roboto", Font.PLAIN, 14));
        roleComboBox.setBounds(50, 290, 300, 40);
        roleComboBox.setBackground(new Color(255, 255, 255, 200));

        // Bouton d'enregistrement
        JButton registerButton = new JButton("S'enregistrer");
        registerButton.setFont(new Font("Roboto", Font.BOLD, 16));
        registerButton.setBackground(new Color(30, 144, 255));
        registerButton.setForeground(Color.WHITE);
        registerButton.setBounds(50, 350, 300, 45);
        registerButton.setFocusPainted(false);
        registerButton.setBorder(BorderFactory.createEmptyBorder());
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Lien pour retourner à la connexion
        JLabel loginLink = new JLabel("<html><u>Retour à la connexion</u></html>");
        loginLink.setFont(new Font("Roboto", Font.PLAIN, 14));
        loginLink.setForeground(new Color(224, 224, 224));
        loginLink.setBounds(140, 410, 200, 30);

        loginLink.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new LoginFrame(); // Ouvrir la fenêtre de connexion
                frame.setVisible(false);
            }
        });

        // Ajouter les composants au panel
        panel.add(titleLabel);
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(roleLabel);
        panel.add(roleComboBox);
        panel.add(registerButton);
        panel.add(loginLink);

        // Appliquer le panel au frame
        frame.add(panel);
        frame.setVisible(true);

        // Action pour le bouton d'enregistrement
        registerButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            String role = (String) roleComboBox.getSelectedItem();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.");
                return;
            }

            if (registerUser(username, password, role)) {
                JOptionPane.showMessageDialog(frame, "Enregistrement réussi!");
                frame.setVisible(false);
                new LoginFrame();
            } else {
                JOptionPane.showMessageDialog(frame, "Erreur lors de l'enregistrement.");
            }
        });
    }

    // Méthode pour enregistrer un utilisateur
    private static boolean registerUser(String username, String password, String role) {
        String url = "jdbc:mysql://127.0.0.1:3306/socompany";
        String dbUser = "root";
        String dbPassword = "";

        try (Connection connection = DriverManager.getConnection(url, dbUser, dbPassword)) {
            String query = "INSERT INTO UTILISATEURS (Nom_Utilisateur, Mot_de_Passe, Role_Utilisateur) VALUES (?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, role);
            return stmt.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
}
