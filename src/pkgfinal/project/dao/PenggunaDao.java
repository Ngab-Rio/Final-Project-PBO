package pkgfinal.project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import pkgfinal.project.Koneksi;
import pkgfinal.project.PasswordUtil;
import pkgfinal.project.Util;
import pkgfinal.project.model.Pengguna;

/**
 * Akses data tabel pengguna (akun login Admin / Kasir).
 * Password selalu di-hash dengan SHA-256 sebelum disimpan.
 */
public class PenggunaDao {

    private static final int MIN_PASSWORD = 6;

    public Pengguna findByUsername(String username) throws SQLException {
        String sql = "SELECT id_pengguna, nama_pengguna, username, `PASSWORD`, ROLE, no_telepon, STATUS "
                + "FROM pengguna WHERE username = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    public Pengguna findById(int id) throws SQLException {
        try (Connection c = Koneksi.getConnection()) {
            return findById(c, id);
        }
    }

    public List<Pengguna> findAll() throws SQLException {
        List<Pengguna> results = new ArrayList<>();
        String sql = "SELECT id_pengguna, nama_pengguna, username, `PASSWORD`, ROLE, no_telepon, STATUS "
                + "FROM pengguna ORDER BY id_pengguna";
        try (Connection c = Koneksi.getConnection();
                Statement st = c.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                results.add(mapRow(rs));
            }
        }
        return results;
    }

    public int insert(Pengguna user, String rawPassword) throws SQLException {
        validateUser(user);
        DaoUtil.require(rawPassword != null && !rawPassword.isEmpty(), "Password wajib diisi.");
        validatePassword(rawPassword);
        user.setPassword(PasswordUtil.hash(rawPassword));

        String sql = "INSERT INTO pengguna (nama_pengguna, username, `PASSWORD`, ROLE, no_telepon, STATUS) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, user.getNama());
            ps.setString(2, user.getUsername());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getRole());
            ps.setString(5, user.getNoTelepon());
            ps.setString(6, user.getStatus());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    user.setIdPengguna(keys.getInt(1));
                }
            }
            return user.getIdPengguna();
        } catch (SQLException e) {
            if (DaoUtil.isDuplicate(e)) {
                throw new SQLException("Username '" + user.getUsername() + "' sudah digunakan.");
            }
            throw e;
        }
    }

    /**
     * Mengubah data pengguna. Jika newPassword kosong/null maka password lama
     * dipertahankan.
     */
    public void update(Pengguna user, String newPassword) throws SQLException {
        validateUser(user);
        DaoUtil.require(user.getIdPengguna() > 0, "Pilih data pengguna yang ingin diubah terlebih dahulu.");
        boolean changePassword = newPassword != null && !newPassword.isEmpty();
        if (changePassword) {
            validatePassword(newPassword);
        }

        try (Connection c = Koneksi.getConnection()) {
            Pengguna existing = findById(c, user.getIdPengguna());
            if (existing == null) {
                throw new SQLException("Data pengguna tidak ditemukan.");
            }
            boolean wasActiveAdmin = "Admin".equals(existing.getRole()) && "Aktif".equals(existing.getStatus());
            boolean willBeActiveAdmin = "Admin".equals(user.getRole()) && "Aktif".equals(user.getStatus());
            if (wasActiveAdmin && !willBeActiveAdmin && countOtherActiveAdmins(c, user.getIdPengguna()) == 0) {
                throw new IllegalArgumentException(
                        "Admin aktif terakhir tidak dapat dinonaktifkan atau diubah role-nya.");
            }

            String sql;
            if (changePassword) {
                user.setPassword(PasswordUtil.hash(newPassword));
                sql = "UPDATE pengguna SET nama_pengguna = ?, username = ?, `PASSWORD` = ?, ROLE = ?, "
                        + "no_telepon = ?, STATUS = ? WHERE id_pengguna = ?";
            } else {
                user.setPassword(existing.getPassword());
                sql = "UPDATE pengguna SET nama_pengguna = ?, username = ?, ROLE = ?, "
                        + "no_telepon = ?, STATUS = ? WHERE id_pengguna = ?";
            }
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                int index = 1;
                ps.setString(index++, user.getNama());
                ps.setString(index++, user.getUsername());
                if (changePassword) {
                    ps.setString(index++, user.getPassword());
                }
                ps.setString(index++, user.getRole());
                ps.setString(index++, user.getNoTelepon());
                ps.setString(index++, user.getStatus());
                ps.setInt(index, user.getIdPengguna());
                ps.executeUpdate();
            } catch (SQLException e) {
                if (DaoUtil.isDuplicate(e)) {
                    throw new SQLException("Username '" + user.getUsername() + "' sudah digunakan.");
                }
                throw e;
            }
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection c = Koneksi.getConnection()) {
            Pengguna existing = findById(c, id);
            if (existing == null) {
                throw new SQLException("Data pengguna tidak ditemukan.");
            }
            if ("Admin".equals(existing.getRole()) && "Aktif".equals(existing.getStatus())
                    && countOtherActiveAdmins(c, id) == 0) {
                throw new IllegalArgumentException("Admin aktif terakhir tidak dapat dihapus.");
            }
            try (PreparedStatement ps = c.prepareStatement("DELETE FROM pengguna WHERE id_pengguna = ?")) {
                ps.setInt(1, id);
                if (ps.executeUpdate() == 0) {
                    throw new SQLException("Data pengguna tidak ditemukan.");
                }
            }
        } catch (SQLException e) {
            if (DaoUtil.isForeignKeyViolation(e)) {
                throw new SQLException("Pengguna tidak dapat dihapus karena memiliki riwayat transaksi. "
                        + "Nonaktifkan akun saja.");
            }
            throw e;
        }
    }

    private Pengguna findById(Connection c, int id) throws SQLException {
        String sql = "SELECT id_pengguna, nama_pengguna, username, `PASSWORD`, ROLE, no_telepon, STATUS "
                + "FROM pengguna WHERE id_pengguna = ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    private int countOtherActiveAdmins(Connection c, int excludedId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM pengguna WHERE ROLE = 'Admin' AND STATUS = 'Aktif' AND id_pengguna <> ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, excludedId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    private Pengguna mapRow(ResultSet rs) throws SQLException {
        return new Pengguna(
                rs.getInt("id_pengguna"),
                rs.getString("nama_pengguna"),
                rs.getString("username"),
                rs.getString("PASSWORD"),
                rs.getString("ROLE"),
                rs.getString("no_telepon"),
                rs.getString("STATUS"));
    }

    private void validateUser(Pengguna user) {
        DaoUtil.require(user != null, "Data pengguna tidak boleh kosong.");
        String name = Util.trimText(user.getNama());
        DaoUtil.require(!name.isEmpty(), "Nama pengguna wajib diisi.");
        DaoUtil.require(name.length() <= 100, "Nama pengguna maksimal 100 karakter.");
        String username = Util.trimText(user.getUsername()).toLowerCase();
        DaoUtil.require(!username.isEmpty(), "Username wajib diisi.");
        DaoUtil.require(username.length() >= 3 && username.length() <= 50,
                "Username harus 3-50 karakter.");
        DaoUtil.require(username.matches("^[a-z0-9._-]+$"),
                "Username hanya boleh berisi huruf, angka, titik, garis bawah, dan tanda minus.");
        DaoUtil.require("Admin".equals(user.getRole()) || "Kasir".equals(user.getRole()),
                "Role pengguna tidak valid.");
        DaoUtil.require("Aktif".equals(user.getStatus()) || "Nonaktif".equals(user.getStatus()),
                "Status pengguna tidak valid.");
        String phone = Util.nullIfBlank(user.getNoTelepon());
        DaoUtil.require(Util.isValidPhoneNumber(phone), "Format nomor telepon tidak valid.");
        user.setNama(name);
        user.setUsername(username);
        user.setRole(user.getRole());
        user.setStatus(user.getStatus());
        user.setNoTelepon(phone);
    }

    private void validatePassword(String password) {
        DaoUtil.require(password.length() >= MIN_PASSWORD,
                "Password minimal " + MIN_PASSWORD + " karakter.");
        DaoUtil.require(password.length() <= 100, "Password maksimal 100 karakter.");
    }
}
