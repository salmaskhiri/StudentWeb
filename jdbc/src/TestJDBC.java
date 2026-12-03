import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * TP2 - Partie 2 : acces a la base isimm_lab2 avec JDBC.
 *
 * Compilation / execution (depuis le dossier jdbc/) :
 *   javac -d out src/TestJDBC.java
 *   java -cp "out;lib/mysql-connector-j-9.7.0.jar" TestJDBC
 */
public class TestJDBC {

    private static final String URL = "jdbc:mysql://localhost:3306/isimm_lab2";
    private static final String USER = "root";
    private static final String PASSWORD = "";   // WAMP : root sans mot de passe

    public static void main(String[] args) {
        Connection con = null;
        try {
            // 1. Chargement du driver (facultatif depuis JDBC 4, le driver s'enregistre seul via ServiceLoader)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 1. Ouverture de la connexion
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexion etablie : " + con.getMetaData().getDatabaseProductName()
                    + " " + con.getMetaData().getDatabaseProductVersion());

            // 2. Statement + SELECT * FROM students
            System.out.println("\n=== 2. Tous les etudiants (Statement) ===");
            afficherTous(con);

            // 3. PreparedStatement avec parametre : section = 'GL'
            System.out.println("\n=== 3. Etudiants de la section GL (PreparedStatement) ===");
            afficherParSection(con, "GL");

            // 4. INSERT / UPDATE / DELETE avec PreparedStatement
            System.out.println("\n=== 4. Mises a jour (executeUpdate) ===");
            int n;

            n = inserer(con, "Amine", "GL", 13.5);
            System.out.println("INSERT (Amine, GL, 13.5)       -> " + n + " ligne(s) affectee(s)");

            n = modifierNote(con, "Sarra", 16.0);
            System.out.println("UPDATE note de Sarra -> 16.0   -> " + n + " ligne(s) affectee(s)");

            n = supprimer(con, "Youssef");
            System.out.println("DELETE Youssef                 -> " + n + " ligne(s) affectee(s)");

            // 5. Verification finale du contenu de la table
            System.out.println("\n=== 5. Contenu final de la table ===");
            afficherTous(con);

        } catch (ClassNotFoundException e) {
            System.err.println("Driver MySQL introuvable dans le classpath : " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Erreur SQL : " + e.getMessage());
            System.err.println("SQLState = " + e.getSQLState() + ", code = " + e.getErrorCode());
            e.printStackTrace();
        } finally {
            // Fermeture de la connexion dans tous les cas
            if (con != null) {
                try {
                    con.close();
                    System.out.println("\nConnexion fermee.");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /** SELECT * avec un Statement simple ; le ResultSet et le Statement sont fermes explicitement. */
    private static void afficherTous(Connection con) throws SQLException {
        Statement st = null;
        ResultSet rs = null;
        try {
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM students");
            afficherResultSet(rs);
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
        }
    }

    /** SELECT filtre par section ; try-with-resources ferme ps puis rs automatiquement. */
    private static void afficherParSection(Connection con, String section) throws SQLException {
        String sql = "SELECT * FROM students WHERE section = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, section);
            try (ResultSet rs = ps.executeQuery()) {
                afficherResultSet(rs);
            }
        }
    }

    private static int inserer(Connection con, String name, String section, double grade) throws SQLException {
        String sql = "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, section);
            ps.setDouble(3, grade);
            return ps.executeUpdate();
        }
    }

    private static int modifierNote(Connection con, String name, double grade) throws SQLException {
        String sql = "UPDATE students SET grade = ? WHERE name = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, grade);
            ps.setString(2, name);
            return ps.executeUpdate();
        }
    }

    private static int supprimer(Connection con, String name) throws SQLException {
        String sql = "DELETE FROM students WHERE name = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            return ps.executeUpdate();
        }
    }

    /** Parcours du ResultSet avec next() et lecture typee des colonnes. */
    private static void afficherResultSet(ResultSet rs) throws SQLException {
        System.out.printf("%-4s %-10s %-8s %s%n", "ID", "NAME", "SECTION", "GRADE");
        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            String section = rs.getString("section");
            double grade = rs.getDouble("grade");
            System.out.printf("%-4d %-10s %-8s %.1f%n", id, name, section, grade);
        }
    }
}
