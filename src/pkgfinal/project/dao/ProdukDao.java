package pkgfinal.project.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import pkgfinal.project.Koneksi;
import pkgfinal.project.Util;
import pkgfinal.project.model.Produk;

/**
 * Akses data tabel produk (beserta nama kategori dan supplier).
 */
public class ProdukDao {

    private static final String BASE_SELECT
            = "SELECT p.id_produk, p.id_kategori, k.nama_kategori, p.id_supplier, s.nama_supplier, "
            + "p.nama_produk, p.merek, p.harga, p.stok, p.deskripsi "
            + "FROM produk p "
            + "JOIN kategori k ON p.id_kategori = k.id_kategori "
            + "JOIN supplier s ON p.id_supplier = s.id_supplier ";

    public List<Produk> findAll() throws SQLException {
        return search("");
    }

    public List<Produk> search(String keyword) throws SQLException {
        List<Produk> results = new ArrayList<>();
        String term = keyword == null ? "" : keyword.trim();
        String sql = BASE_SELECT
                + "WHERE p.nama_produk LIKE ? OR p.merek LIKE ? OR k.nama_kategori LIKE ? "
                + "ORDER BY p.nama_produk";
        String pattern = "%" + term + "%";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setString(3, pattern);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    results.add(mapRow(rs));
                }
            }
        }
        return results;
    }

    public Produk findById(int id) throws SQLException {
        String sql = BASE_SELECT + "WHERE p.id_produk = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    public int insert(Produk product) throws SQLException {
        validate(product);
        String sql = "INSERT INTO produk (id_kategori, id_supplier, nama_produk, merek, harga, stok, deskripsi) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, product.getIdKategori());
            ps.setInt(2, product.getIdSupplier());
            ps.setString(3, product.getNamaProduk());
            ps.setString(4, product.getMerek());
            ps.setBigDecimal(5, product.getHarga());
            ps.setInt(6, product.getStok());
            ps.setString(7, product.getDeskripsi());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    product.setIdProduk(keys.getInt(1));
                }
            }
            return product.getIdProduk();
        } catch (SQLException e) {
            if (DaoUtil.isForeignKeyViolation(e)) {
                throw new SQLException("Kategori atau supplier yang dipilih tidak ditemukan.");
            }
            throw e;
        }
    }

    public void update(Produk product) throws SQLException {
        validate(product);
        DaoUtil.require(product.getIdProduk() > 0, "Pilih data produk yang ingin diubah terlebih dahulu.");
        String sql = "UPDATE produk SET id_kategori = ?, id_supplier = ?, nama_produk = ?, merek = ?, "
                + "harga = ?, stok = ?, deskripsi = ? WHERE id_produk = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, product.getIdKategori());
            ps.setInt(2, product.getIdSupplier());
            ps.setString(3, product.getNamaProduk());
            ps.setString(4, product.getMerek());
            ps.setBigDecimal(5, product.getHarga());
            ps.setInt(6, product.getStok());
            ps.setString(7, product.getDeskripsi());
            ps.setInt(8, product.getIdProduk());
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data produk tidak ditemukan.");
            }
        } catch (SQLException e) {
            if (DaoUtil.isForeignKeyViolation(e)) {
                throw new SQLException("Kategori atau supplier yang dipilih tidak ditemukan.");
            }
            throw e;
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM produk WHERE id_produk = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data produk tidak ditemukan.");
            }
        } catch (SQLException e) {
            if (DaoUtil.isForeignKeyViolation(e)) {
                throw new SQLException(
                        "Produk tidak dapat dihapus karena sudah tercatat pada transaksi penjualan.");
            }
            throw e;
        }
    }

    private Produk mapRow(ResultSet rs) throws SQLException {
        Produk product = new Produk();
        product.setIdProduk(rs.getInt("id_produk"));
        product.setIdKategori(rs.getInt("id_kategori"));
        product.setNamaKategori(rs.getString("nama_kategori"));
        product.setIdSupplier(rs.getInt("id_supplier"));
        product.setNamaSupplier(rs.getString("nama_supplier"));
        product.setNamaProduk(rs.getString("nama_produk"));
        product.setMerek(rs.getString("merek"));
        product.setHarga(rs.getBigDecimal("harga"));
        product.setStok(rs.getInt("stok"));
        product.setDeskripsi(rs.getString("deskripsi"));
        return product;
    }

    private void validate(Produk product) {
        DaoUtil.require(product != null, "Data produk tidak boleh kosong.");
        String name = Util.trimText(product.getNamaProduk());
        DaoUtil.require(!name.isEmpty(), "Nama produk wajib diisi.");
        DaoUtil.require(name.length() <= 150, "Nama produk maksimal 150 karakter.");
        String brand = Util.nullIfBlank(product.getMerek());
        DaoUtil.require(brand == null || brand.length() <= 100, "Merek maksimal 100 karakter.");
        DaoUtil.require(product.getIdKategori() > 0, "Kategori wajib dipilih.");
        DaoUtil.require(product.getIdSupplier() > 0, "Supplier wajib dipilih.");
        BigDecimal price = product.getHarga();
        DaoUtil.require(price != null && price.compareTo(BigDecimal.ZERO) > 0,
                "Harga harus lebih dari 0.");
        DaoUtil.require(product.getStok() >= 0, "Stok tidak boleh negatif.");
        product.setNamaProduk(name);
        product.setMerek(brand);
        product.setDeskripsi(Util.nullIfBlank(product.getDeskripsi()));
    }
}
