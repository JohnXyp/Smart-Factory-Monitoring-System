package main.java.com.sfms.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConfig {

    private static final Properties props = new Properties();
    private static String dbUrl;
    private static String dbUser;
    private static String dbPassword;

    static {
        InputStream in = null;
        try {
            in = DatabaseConfig.class
                    .getClassLoader()
                    .getResourceAsStream("app.properties");

            if (in == null) {
                // δοκιμάζουμε δύο κλασικά paths
                Path p1 = Paths.get("src", "main", "resources", "app.properties");
                Path p2 = Paths.get("src", "resources", "app.properties");

                if (Files.exists(p1)) {
                    in = new FileInputStream(p1.toFile());
                } else if (Files.exists(p2)) {
                    in = new FileInputStream(p2.toFile());
                }
            }

            if (in == null) {
                throw new IllegalStateException("app.properties not found (classpath or src/main/resources)");
            }

            props.load(in);

            dbUrl = props.getProperty("db.url");
            dbUser = props.getProperty("db.user");
            dbPassword = props.getProperty("db.password");

            if (dbUrl == null || dbUser == null || dbPassword == null) {
                throw new IllegalStateException("DB config missing in app.properties");
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to load app.properties", e);
        } finally {
            if (in != null) {
                try { in.close(); } catch (IOException ignored) {}
            }
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(dbUrl, dbUser, dbPassword);
    }

    public static String getProcName(String key) {
        String value = props.getProperty(key);
        if (value == null) {
            throw new IllegalArgumentException("No procedure mapped for key: " + key);
        }
        return value;
    }
}