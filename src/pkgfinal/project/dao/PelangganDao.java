package pkgfinal.project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import pkgfinal.project.Koneksi;
import pkgfinal.project.Util;
import pkgfinal.project.model.Pelanggan;

/**
 * Akses data tabel pelanggan.
 */
public class PelangganDao {

    public List<Pelanggan> findAll() throws SQLException {
        List<Pelanggan> results = new ArrayList<>();
        String sql = "SELECT id_pelanggan, nama_pelanggan, no_telepon, email, alamat FROM pelanggan ORDER BY nama_pelanggan";
        try (Connection c = Koneksi.getConnection();
                Statement st = c.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                results.add(mapRow(rs));
            }
        }
        return results;
    }

    public Pelanggan findById(int id) throws SQLException {
        String sql = "SELECT id_pelanggan, nama_pelanggan, no_telepon, email, alamat FROM pelanggan WHERE id_pelanggan = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    public int insert(Pelanggan customer) throws SQLException {
        validate(customer);
        String sql = "INSERT INTO pelanggan (nama_pelanggan, no_telepon, email, alamat) VALUES (?, ?, ?, ?)";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, customer.getNama());
            ps.setString(2, customer.getNoTelepon());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getAlamat());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    customer.setIdPelanggan(keys.getInt(1));
                }
            }
            return customer.getIdPelanggan();
        }
    }

    public void update(Pelanggan customer) throws SQLException {
        validate(customer);
        DaoUtil.require(customer.getIdPelanggan() > 0, "Pilih data pelanggan yang ingin diubah terlebih dahulu.");
        String sql = "UPDATE pelanggan SET nama_pelanggan = ?, no_telepon = ?, email = ?, alamat = ? WHERE id_pelanggan = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, customer.getNama());
            ps.setString(2, customer.getNoTelepon());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getAlamat());
            ps.setInt(5, customer.getIdPelanggan());
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data pelanggan tidak ditemukan.");
            }
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM pelanggan WHERE id_pelanggan = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data pelanggan tidak ditemukan.");
            }
        } catch (SQLException e) {
            if (DaoUtil.isForeignKeyViolation(e)) {
                throw new SQLException("Pelanggan tidak dapat dihapus karena memiliki riwayat transaksi penjualan.");
            }
            throw e;
        }
    }

    private Pelanggan mapRow(ResultSet rs) throws SQLException {
        return new Pelanggan(
                rs.getInt("id_pelanggan"),
                rs.getString("nama_pelanggan"),
                rs.getString("no_telepon"),
                rs.getString("email"),
                rs.getString("alamat"));
    }

    private void validate(Pelanggan customer) {
        DaoUtil.require(customer != null, "Data pelanggan tidak boleh kosong.");
        String name = Util.trimText(customer.getNama());
        DaoUtil.require(!name.isEmpty(), "Nama pelanggan wajib diisi.");
        DaoUtil.require(name.length() <= 100, "Nama pelanggan maksimal 100 karakter.");
        String phone = Util.nullIfBlank(customer.getNoTelepon());
        DaoUtil.require(Util.isValidPhoneNumber(phone), "Format nomor telepon tidak valid.");
        String email = Util.nullIfBlank(customer.getEmail());
        DaoUtil.require(Util.isValidEmail(email), "Format email tidak valid.");
        customer.setNama(name);
        customer.setNoTelepon(phone);
        customer.setEmail(email);
        customer.setAlamat(Util.nullIfBlank(customer.getAlamat()));
    }
}
