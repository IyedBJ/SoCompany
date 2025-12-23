package AuthentificationInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginFrame {
    public static void main(String[] args) {
        // Initialize and display the login frame
        createLoginFrame();
    }

    // Method to create the login frame
    public static void createLoginFrame() {
        JFrame frame = new JFrame("Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 450);
        frame.setLocationRelativeTo(null); // Center the frame

        // Set up a modern background gradient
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

        // Title label - large and elegant font
        JLabel titleLabel = new JLabel("Authentification");
        titleLabel.setFont(new Font("Roboto", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(80, 50, 250, 40);

        // Username label and text field
        JLabel usernameLabel = new JLabel("Nom d'utilisateur");
        usernameLabel.setFont(new Font("Roboto", Font.PLAIN, 16));
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setBounds(50, 120, 150, 30);

        JTextField usernameField = new JTextField();
        usernameField.setFont(new Font("Roboto", Font.PLAIN, 14));
        usernameField.setBounds(50, 150, 300, 40);
        usernameField.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255), 1));
        usernameField.setBackground(new Color(255, 255, 255, 200)); // Semi-transparent white background

        // Password label and password field
        JLabel passwordLabel = new JLabel("Mot de passe");
        passwordLabel.setFont(new Font("Roboto", Font.PLAIN, 16));
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setBounds(50, 200, 150, 30);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(new Font("Roboto", Font.PLAIN, 14));
        passwordField.setBounds(50, 230, 300, 40);
        passwordField.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255), 1));
        passwordField.setBackground(new Color(255, 255, 255, 200)); // Semi-transparent white background

        // Login button with a gradient background
        JButton loginButton = new JButton("Se connecter");
        loginButton.setFont(new Font("Roboto", Font.BOLD, 16));
        loginButton.setBackground(new Color(30, 144, 255));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBounds(50, 290, 300, 45);
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createEmptyBorder());
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Add hand cursor for a modern feel
        loginButton.setOpaque(true);

        // Registration link styled elegantly
        JLabel registerLink = new JLabel("<html><u>S'inscrire ici</u></html>");
        registerLink.setFont(new Font("Roboto", Font.PLAIN, 14));
        registerLink.setForeground(new Color(224, 224, 224));
        registerLink.setBounds(150, 340, 120, 30); // Place it near the bottom

        // Register link action to open the register frame
        registerLink.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new RegisterFrame(); // Open the register frame
                frame.setVisible(false); // Close the login frame
            }
        });

        // Add components to the panel
        panel.add(titleLabel);
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(registerLink);

        // Add the panel to the frame
        frame.add(panel);
        frame.setVisible(true);

        // Add action listener for login button
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Veuillez entrer un nom d'utilisateur et un mot de passe.");
                    return;
                }

                // Verify login credentials against the database
                if (authenticateUser(username, password)) {
                    String role = getUserRole(username);
                    if ("Admin".equals(role)) {
                        // Redirect to the admin page
                        new AdminPage();
                        frame.setVisible(false);
                    } else {
                        // Redirect to the user page
                        new UserPage();
                        frame.setVisible(false);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Nom d'utilisateur ou mot de passe incorrect.");
                }
            }
        });
    }

    // Method to authenticate the user with the database
    private static boolean authenticateUser(String username, String password) {
        String url = "jdbc:mysql://127.0.0.1:3306/socompany";
        String dbUser = "root";
        String dbPassword = ""; // Replace with your MySQL password

        try (Connection connection = DriverManager.getConnection(url, dbUser, dbPassword)) {
            String query = "SELECT * FROM UTILISATEURS WHERE Nom_Utilisateur = ? AND Mot_de_Passe = ?";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            return rs.next(); // Return true if user is found
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    private static String getUserRole(String username) {
        String url = "jdbc:mysql://127.0.0.1:3306/socompany";
        String dbUser = "root";
        String dbPassword = ""; 

        try (Connection connection = DriverManager.getConnection(url, dbUser, dbPassword)) {
            String query = "SELECT Role_Utilisateur FROM UTILISATEURS WHERE Nom_Utilisateur = ?";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getString("Role_Utilisateur");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null; 
    }
}
