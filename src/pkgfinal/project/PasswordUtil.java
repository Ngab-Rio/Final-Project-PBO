package pkgfinal.project;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Utilitas hashing password (SHA-256) agar password tidak disimpan sebagai
 * teks biasa di database.
 */
public final class PasswordUtil {

    private PasswordUtil() {
    }

    public static String hash(String password) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] digest = messageDigest.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexBuilder = new StringBuilder(digest.length * 2);
            for (byte value : digest) {
                hexBuilder.append(String.format("%02x", value));
            }
            return hexBuilder.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Algoritma SHA-256 tidak tersedia", e);
        }
    }

    public static boolean matches(String password, String storedHash) {
        if (password == null || storedHash == null) {
            return false;
        }
        return hash(password).equalsIgnoreCase(storedHash);
    }
}
