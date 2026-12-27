package pkgfinal.project;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Pengelola koneksi database MySQL. Konfigurasi dibaca dari system property,
 * environment variable, lalu file .env (jika ada).
 */
public final class Koneksi {

    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/projek_oop";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "aDRIANTE20.";

    private static final Map<String, String> DOT_ENV_VALUES = loadDotEnv();

    private Koneksi() {
    }

    public static Connection getConnection() throws SQLException {
        String url = getConfig("DB_URL", DEFAULT_URL);
        String user = getConfig("DB_USER", DEFAULT_USER);
        String password = getConfig("DB_PASSWORD", DEFAULT_PASSWORD);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver tidak ditemukan!", e);
        }

        return DriverManager.getConnection(url, user, password);
    }

    private static String getConfig(String key, String defaultValue) {
        String value = System.getProperty(key);
        if (isBlank(value)) {
            value = System.getenv(key);
        }
        if (isBlank(value)) {
            value = DOT_ENV_VALUES.get(key);
        }
        return isBlank(value) ? defaultValue : value.trim();
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    /**
     * Membaca file .env sederhana (format KEY=VALUE) dari direktori kerja.
     * Baris kosong dan baris berawalan # diabaikan.
     */
    private static Map<String, String> loadDotEnv() {
        Map<String, String> values = new HashMap<>();
        Path path = Paths.get(".env");
        if (!Files.isRegularFile(path)) {
            return values;
        }
        try {
            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
            for (String rawLine : lines) {
                String line = rawLine.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                int separator = line.indexOf('=');
                if (separator <= 0) {
                    continue;
                }
                String key = line.substring(0, separator).trim();
                String value = line.substring(separator + 1).trim();
                if (value.length() >= 2
                        && ((value.startsWith("\"") && value.endsWith("\""))
                        || (value.startsWith("'") && value.endsWith("'")))) {
                    value = value.substring(1, value.length() - 1);
                }
                values.put(key, value);
            }
        } catch (IOException e) {
            // .env opsional; jika gagal dibaca, gunakan nilai default/system property.
        }
        return values;
    }
}
