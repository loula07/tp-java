package src.main.java;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class LaboConnexion {
   
    private String url;
    private String user = "root";
    private String password = "***";
    private Connection conn;
    private Statement stmt;

    public LaboConnexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("Pilote JDBC non trouvé : " + e.getMessage());
        }
    }

   
    public void open() {
        try {
            conn = DriverManager.getConnection(url, user, password);
            stmt = conn.createStatement();
            System.out.println("Connexion à la base de données db_laboratoire réussie.");
        } catch (SQLException e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
        }
    }

    public void ajouterComposant(int id, String designation, int qte) {
        String sql = "INSERT INTO Table_Stock (ID, designation, quantite) VALUES (" + id + ", '" + designation + "', " + qte + ")";
        try {
            int rows = stmt.executeUpdate(sql);
            if (rows > 0) {
                System.out.println("Composant '" + designation + "' ajouté avec succès (ID: " + id + ").");
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    
    public void afficherStock() {
        String sql = "SELECT * FROM Table_Stock WHERE quantite = 4";
        try (ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("| ID    | DESIGNATION    | QUANTITÉ |");
            System.out.println("|-------|----------------|----------|");
            while (rs.next()) {
                int id = rs.getInt("ID");
                String designation = rs.getString("designation");
                int qte = rs.getInt("quantite");
                System.out.printf("| %-5d | %-14s | %-8d |\n", id, designation, qte);
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }
    }

   
    public void reapprovisionner(int id, int qt_ajout) {
        String sql = "UPDATE Table_Stock SET quantite = quantite + " + qt_ajout + " WHERE ID = " + id;
        try {
            int rows = stmt.executeUpdate(sql);
            if (rows > 0) {
                System.out.println("Mise à jour réussie : " + qt_ajout + " unités ajoutées au composant ID " + id + ".");
            } else {
                System.out.println("Aucun composant trouvé avec l'ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la mise à jour : " + e.getMessage());
        }
    }

    public void close() {
        try {
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
            System.out.println("Fermeture de la connexion.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la fermeture : " + e.getMessage());
        }
    }
}


