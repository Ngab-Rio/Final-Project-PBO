package pkgfinal.project.dao;

import java.sql.SQLException;

/**
 * Fungsi bantu internal untuk menerjemahkan error MySQL menjadi pesan yang
 * mudah dipahami pengguna.
 */
final class DaoUtil {

    private DaoUtil() {
    }

    /** MySQL error 1451 (row induk masih direferensikan) / 1452 (foreign key gagal). */
    static boolean isForeignKeyViolation(SQLException e) {
        return e.getErrorCode() == 1451 || e.getErrorCode() == 1452;
    }

    /** MySQL error 1062 (duplicate entry untuk kolom UNIQUE). */
    static boolean isDuplicate(SQLException e) {
        return e.getErrorCode() == 1062;
    }

    static void require(boolean condition, String message) {
        if (!condition) {
            throw new IllegalArgumentException(message);
        }
    }
}
