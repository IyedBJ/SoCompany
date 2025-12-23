package AuthentificationInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserPage {
    public UserPage() {
        // Créer la fenêtre principale
        JFrame frame = new JFrame("Page Utilisateur");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null); // Centrer la fenêtre

        // Créer le panneau principal avec un arrière-plan élégant
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(245, 245, 245)); // Couleur de fond légère

        // Ajouter un en-tête avec un titre
        JLabel headerLabel = new JLabel("Bienvenue dans l'espace utilisateur", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(new Color(50, 50, 50)); // Couleur texte foncé
        panel.add(headerLabel, BorderLayout.NORTH);

        // Panneau central avec des boutons stylisés pour la navigation
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 50)); // Espace entre les éléments
        centerPanel.setBackground(new Color(245, 245, 245));

        // Boutons stylisés
        JButton employeeListButton = createStyledButton("Voir la Liste des Employés");
        JButton productListButton = createStyledButton("Voir la Liste des Produits");
        JButton dashboardButton = createStyledButton("Voir le Tableau de Bord");

        // Ajouter des actions aux boutons
        employeeListButton.addActionListener(e -> {
            showEmployeeList();
        });

        productListButton.addActionListener(e -> {
            showProductList();
        });

        dashboardButton.addActionListener(e -> {
            openDashboard();
        });

        // Ajouter les boutons au panneau central
        centerPanel.add(employeeListButton);
        centerPanel.add(productListButton);
        centerPanel.add(dashboardButton);

        // Ajouter le panneau central à la fenêtre principale
        panel.add(centerPanel, BorderLayout.CENTER);

        // Ajouter un pied de page (si nécessaire)
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(245, 245, 245));
        footerPanel.setLayout(new BorderLayout());
        footerPanel.add(new JLabel("© 2024 Société socompany", SwingConstants.CENTER), BorderLayout.CENTER);
        footerPanel.setPreferredSize(new Dimension(800, 30));

        // Ajouter le pied de page à la fenêtre
        panel.add(footerPanel, BorderLayout.SOUTH);

        // Ajouter le panneau à la fenêtre
        frame.add(panel);
        frame.setVisible(true);
    }

    /**
     * Affiche la liste des employés.
     * (À implémenter en fonction des besoins, ici juste une fenêtre de démonstration)
     */private void showEmployeeList() {
    new EmployeeList();  
}


    /**
     * Affiche la liste des produits.
     * (À implémenter en fonction des besoins, ici juste une fenêtre de démonstration)
     */
    private void showProductList() {
        new ProductList(); 
    }

    /**
     * Ouvre la page du tableau de bord.
     * (Cette méthode fait référence à la classe DashboardPage existante)
     */
    private void openDashboard() {
        // Lancer la page du Dashboard
        new DashboardPageUser();
    }

    /**
     * Méthode pour créer des boutons stylisés
     */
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
