import java.sql.*;

public class App {
    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:1805/testdb";
        String user = "postgres";
        String password = "sandyharintsoa";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connexion réussie !");

            String sql = "SELECT id, nom, email FROM personnes";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " - " +
                    rs.getString("nom") + " - " +
                    rs.getString("email")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
