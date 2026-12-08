import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PostgreSQLDriverConnection {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/auth_db";
        String username = "postgres";
        String password = "12345"; // Your PostgreSQL password

        try {
            // Load PostgreSQL JDBC Driver
            Class.forName("org.postgresql.Driver");

            System.out.println("PostgreSQL JDBC Driver Loaded.");

            // Create Connection
            Connection con = DriverManager.getConnection(
                    url,
                    username,
                    password);

            System.out.println("Connected to PostgreSQL Successfully!");

            // Close Connection
            con.close();

            System.out.println("Connection Closed.");

        } catch (ClassNotFoundException e) {
            System.out.println("PostgreSQL JDBC Driver Not Found.");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("Database Connection Failed.");
            e.printStackTrace();
        }
    }
}
