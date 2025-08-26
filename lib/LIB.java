import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/?serverTimezone=UTC";
        String user = "PORGO BINTA";       
        String password = "BINTA2003"; 

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connexion réussie à MySQL !");

            Statement stmt = con.createStatement();

            // Création de la base
            stmt.execute("CREATE DATABASE IF NOT EXISTS gestion_contraventions");
            stmt.execute("USE gestion_contraventions");

            // Table Contrevenant
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS Contrevenant (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nom VARCHAR(100),
                    adresse VARCHAR(200),
                    numero_permis VARCHAR(50) UNIQUE
                )
            """);

            // Table AgentDePolice
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS AgentDePolice (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nom VARCHAR(100),
                    matricule VARCHAR(50) UNIQUE,
                    poste VARCHAR(100)
                )
            """);

            // Table Infraction
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS Infraction (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    description VARCHAR(200),
                    montant DECIMAL(10,2)
                )
            """);

            // Table Contravention
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS Contravention (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    date_contravention DATE,
                    heure TIME,
                    lieu VARCHAR(150),
                    id_agent INT,
                    id_infraction INT,
                    id_contrevenant INT,
                    FOREIGN KEY (id_agent) REFERENCES AgentDePolice(id),
                    FOREIGN KEY (id_infraction) REFERENCES Infraction(id),
                    FOREIGN KEY (id_contrevenant) REFERENCES Contrevenant(id)
                )
            """);

            // Table Paiement
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS Paiement (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    date_paiement DATE,
                    montant DECIMAL(10,2),
                    id_contravention INT,
                    etat VARCHAR(20),
                    FOREIGN KEY (id_contravention) REFERENCES Contravention(id)
                )
            """);

            System.out.println("📂 Base et tables créées avec succès !");
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("❌ Driver JDBC introuvable !");
        } catch (SQLException e) {
            System.out.println("❌ Erreur SQL : " + e.getMessage());
        }
    }
}

