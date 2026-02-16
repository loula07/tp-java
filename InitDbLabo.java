package src.main.java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InitDbLabo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/";
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
    
            Connection conn = DriverManager.getConnection(url, "root", "");
            Statement stmt = conn.createStatement();

            
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS db_laboratoire");
            stmt.executeUpdate("USE db_laboratoire");
            
            
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS Table_Stock (" +
                    "ID INT PRIMARY KEY, " +
                    "designation VARCHAR(50), " +
                    "quantite INT)");

            
            stmt.executeUpdate("INSERT IGNORE INTO Table_Stock VALUES (101, 'Écran LED', 5)");
            stmt.executeUpdate("INSERT IGNORE INTO Table_Stock VALUES (102, 'Souris USB', 20)");
            
            System.out.println("Base de données db_laboratoire initialisée avec succès !");
            
            stmt.close();
            conn.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
    

