import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/hospi_db";

    private static final String USER = "postgres";

    private static final String PASSWORD = "flash";

    public static Connection connect() {

        Connection conn = null;

        try {

            conn = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println("Database Connected");

        } catch (Exception e) {

            System.out.println(e);
        }

        return conn;
    }
}