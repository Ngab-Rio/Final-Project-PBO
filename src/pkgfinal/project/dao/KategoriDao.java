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
import pkgfinal.project.model.Kategori;

/**
 * Akses data tabel kategori.
 */
public class KategoriDao {

    public List<Kategori> findAll() throws SQLException {
        List<Kategori> results = new ArrayList<>();
        String sql = "SELECT id_kategori, nama_kategori, deskripsi FROM kategori ORDER BY nama_kategori";
        try (Connection c = Koneksi.getConnection();
                Statement st = c.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                results.add(mapRow(rs));
            }
        }
        return results;
    }

    public Kategori findById(int id) throws SQLException {
        String sql = "SELECT id_kategori, nama_kategori, deskripsi FROM kategori WHERE id_kategori = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    public int insert(Kategori category) throws SQLException {
        validate(category);
        String sql = "INSERT INTO kategori (nama_kategori, deskripsi) VALUES (?, ?)";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, category.getNamaKategori());
            ps.setString(2, category.getDeskripsi());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    category.setIdKategori(keys.getInt(1));
                }
            }
            return category.getIdKategori();
        }
    }

    public void update(Kategori category) throws SQLException {
        validate(category);
        DaoUtil.require(category.getIdKategori() > 0, "Pilih data kategori yang ingin diubah terlebih dahulu.");
        String sql = "UPDATE kategori SET nama_kategori = ?, deskripsi = ? WHERE id_kategori = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, category.getNamaKategori());
            ps.setString(2, category.getDeskripsi());
            ps.setInt(3, category.getIdKategori());
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data kategori tidak ditemukan.");
            }
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM kategori WHERE id_kategori = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data kategori tidak ditemukan.");
            }
        } catch (SQLException e) {
            if (DaoUtil.isForeignKeyViolation(e)) {
                throw new SQLException("Kategori tidak dapat dihapus karena masih digunakan oleh produk.");
            }
            throw e;
        }
    }

    private Kategori mapRow(ResultSet rs) throws SQLException {
        return new Kategori(
                rs.getInt("id_kategori"),
                rs.getString("nama_kategori"),
                rs.getString("deskripsi"));
    }

    private void validate(Kategori category) {
        DaoUtil.require(category != null, "Data kategori tidak boleh kosong.");
        String name = Util.trimText(category.getNamaKategori());
        DaoUtil.require(!name.isEmpty(), "Nama kategori wajib diisi.");
        DaoUtil.require(name.length() <= 100, "Nama kategori maksimal 100 karakter.");
        category.setNamaKategori(name);
        category.setDeskripsi(Util.trimText(category.getDeskripsi()));
    }
}
