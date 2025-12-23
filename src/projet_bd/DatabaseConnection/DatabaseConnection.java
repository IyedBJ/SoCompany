package projet_bd.DatabaseConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseConnection {
    public static void main(String[] args) 
    {
        // URL de connexion à la base de données
        String url = "jdbc:mysql://127.0.0.1:3306/socompany";
        String user = "root";
        String password = "";
        
        // Bloc try-with-resources pour gérer automatiquement les ressources
        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM employes")) {
            
            // Vérification de la connexion
            if (connection != null) {
                System.out.println("Connexion reussie a la base de donnees.");
            }
            
            // Parcours des résultats
            while (rs.next()) {
                int id = rs.getInt("ID_Employe");
                String nom = rs.getString("Nom");
                String prenom = rs.getString("Prenom");
                String poste = rs.getString("Poste");
                Double salaire = rs.getDouble("Salaire");
                System.out.println(id + ": " + nom + " " + prenom + " " + poste + " " + salaire);
            }
        } catch (SQLException e) {
            // Gestion des exceptions SQL
            System.err.println("Une erreur SQL s'est produite : " + e.getMessage());
            e.printStackTrace();
        }
    }
}

