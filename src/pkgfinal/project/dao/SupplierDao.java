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
import pkgfinal.project.model.Supplier;

/**
 * Akses data tabel supplier.
 */
public class SupplierDao {

    public List<Supplier> findAll() throws SQLException {
        List<Supplier> results = new ArrayList<>();
        String sql = "SELECT id_supplier, nama_supplier, no_telepon, email, alamat FROM supplier ORDER BY nama_supplier";
        try (Connection c = Koneksi.getConnection();
                Statement st = c.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                results.add(mapRow(rs));
            }
        }
        return results;
    }

    public Supplier findById(int id) throws SQLException {
        String sql = "SELECT id_supplier, nama_supplier, no_telepon, email, alamat FROM supplier WHERE id_supplier = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    public int insert(Supplier supplier) throws SQLException {
        validate(supplier);
        String sql = "INSERT INTO supplier (nama_supplier, no_telepon, email, alamat) VALUES (?, ?, ?, ?)";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, supplier.getNama());
            ps.setString(2, supplier.getNoTelepon());
            ps.setString(3, supplier.getEmail());
            ps.setString(4, supplier.getAlamat());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    supplier.setIdSupplier(keys.getInt(1));
                }
            }
            return supplier.getIdSupplier();
        }
    }

    public void update(Supplier supplier) throws SQLException {
        validate(supplier);
        DaoUtil.require(supplier.getIdSupplier() > 0, "Pilih data supplier yang ingin diubah terlebih dahulu.");
        String sql = "UPDATE supplier SET nama_supplier = ?, no_telepon = ?, email = ?, alamat = ? WHERE id_supplier = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, supplier.getNama());
            ps.setString(2, supplier.getNoTelepon());
            ps.setString(3, supplier.getEmail());
            ps.setString(4, supplier.getAlamat());
            ps.setInt(5, supplier.getIdSupplier());
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data supplier tidak ditemukan.");
            }
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM supplier WHERE id_supplier = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data supplier tidak ditemukan.");
            }
        } catch (SQLException e) {
            if (DaoUtil.isForeignKeyViolation(e)) {
                throw new SQLException("Supplier tidak dapat dihapus karena masih digunakan oleh produk.");
            }
            throw e;
        }
    }

    private Supplier mapRow(ResultSet rs) throws SQLException {
        return new Supplier(
                rs.getInt("id_supplier"),
                rs.getString("nama_supplier"),
                rs.getString("no_telepon"),
                rs.getString("email"),
                rs.getString("alamat"));
    }

    private void validate(Supplier supplier) {
        DaoUtil.require(supplier != null, "Data supplier tidak boleh kosong.");
        String name = Util.trimText(supplier.getNama());
        DaoUtil.require(!name.isEmpty(), "Nama supplier wajib diisi.");
        DaoUtil.require(name.length() <= 100, "Nama supplier maksimal 100 karakter.");
        String phone = Util.nullIfBlank(supplier.getNoTelepon());
        DaoUtil.require(Util.isValidPhoneNumber(phone), "Format nomor telepon tidak valid.");
        String email = Util.nullIfBlank(supplier.getEmail());
        DaoUtil.require(Util.isValidEmail(email), "Format email tidak valid.");
        supplier.setNama(name);
        supplier.setNoTelepon(phone);
        supplier.setEmail(email);
        supplier.setAlamat(Util.nullIfBlank(supplier.getAlamat()));
    }
}
