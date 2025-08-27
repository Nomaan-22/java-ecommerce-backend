import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {

    private static Properties getProperties() {
        Properties props = new Properties();
        try {
            // Load the properties file from the root of the project
            props.load(new FileInputStream("config.properties"));
        } catch (IOException e) {
            e.printStackTrace();
            // Handle the exception properly in a real application
        }
        return props;
    }

    public static Connection getConnection() {
        Properties props = getProperties();
        String url = props.getProperty("db.url");
        String user = props.getProperty("db.user");
        String password = props.getProperty("db.password");

        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to connect to the database");
        }
    }
}