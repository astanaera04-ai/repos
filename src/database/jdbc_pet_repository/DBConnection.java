package database.jdbc_pet_repository;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    // Connection settings come from environment variables, so no password is stored in the code.
    // Example (bash):  export DB_URL=jdbc:postgresql://localhost:5432/mar DB_USER=postgres DB_PASSWORD=...
    private static final String URL = env("DB_URL", "jdbc:postgresql://localhost:5432/mar");
    private static final String USER = env("DB_USER", "postgres");
    private static final String PASSWORD = env("DB_PASSWORD", "");

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? fallback : value;
    }

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
