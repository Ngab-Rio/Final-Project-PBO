package pkgfinal.project.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import pkgfinal.project.Koneksi;
import pkgfinal.project.Util;
import pkgfinal.project.model.DetailPenjualan;
import pkgfinal.project.model.ItemKeranjang;
import pkgfinal.project.model.Penjualan;

/**
 * Akses data transaksi penjualan dan detailnya.
 *
 * Perubahan status transaksi dan stok produk selalu dibungkus dalam satu
 * transaksi database agar konsisten.
 */
public class PenjualanDao {

    private static final String BASE_SELECT
            = "SELECT pj.id_penjualan, pj.id_pelanggan, pl.nama_pelanggan, pj.tanggal_penjualan, "
            + "pj.jenis_transaksi, pj.total_harga, pj.metode_pembayaran, pj.status_penjualan, "
            + "pj.id_pengguna, pg.nama_pengguna "
            + "FROM penjualan pj "
            + "LEFT JOIN pelanggan pl ON pj.id_pelanggan = pl.id_pelanggan "
            + "JOIN pengguna pg ON pj.id_pengguna = pg.id_pengguna ";

    /**
     * Menyimpan transaksi baru berstatus 'Diproses' beserta detail produknya.
     * Stok produk dikurangi melalui stored procedure tambah_produk_penjualan.
     *
     * @return id_penjualan yang baru dibuat
     */
    public int createSale(Integer customerId, int userId, String transactionType, String paymentMethod,
            List<ItemKeranjang> items) throws SQLException {
        DaoUtil.require(items != null && !items.isEmpty(), "Keranjang masih kosong.");
        DaoUtil.require("Eceran".equals(transactionType) || "Grosir".equals(transactionType),
                "Jenis transaksi harus Eceran atau Grosir.");
        DaoUtil.require(!Util.isBlank(paymentMethod), "Metode pembayaran wajib dipilih.");
        DaoUtil.require(userId > 0, "Sesi pengguna tidak valid, silakan login ulang.");
        for (ItemKeranjang item : items) {
            DaoUtil.require(item.getJumlah() > 0, "Jumlah produk harus lebih dari 0.");
            if ("Grosir".equals(transactionType)) {
                DaoUtil.require(item.getJumlah() >= Util.MIN_WHOLESALE_QUANTITY,
                        "Minimal pembelian grosir adalah " + Util.MIN_WHOLESALE_QUANTITY + " pcs per produk.");
            }
        }

        try (Connection c = Koneksi.getConnection()) {
            c.setAutoCommit(false);
            try {
                int saleId;
                String insertSql = "INSERT INTO penjualan "
                        + "(id_pelanggan, id_pengguna, tanggal_penjualan, jenis_transaksi, total_harga, metode_pembayaran, status_penjualan) "
                        + "VALUES (?, ?, NOW(), ?, 0, ?, 'Diproses')";
                try (PreparedStatement ps = c.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
                    if (customerId == null) {
                        ps.setNull(1, Types.INTEGER);
                    } else {
                        ps.setInt(1, customerId);
                    }
                    ps.setInt(2, userId);
                    ps.setString(3, transactionType);
                    ps.setString(4, paymentMethod.trim());
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("Gagal mendapatkan nomor transaksi.");
                        }
                        saleId = keys.getInt(1);
                    }
                }

                try (CallableStatement cs = c.prepareCall("{CALL tambah_produk_penjualan(?, ?, ?)}")) {
                    for (ItemKeranjang item : items) {
                        cs.setInt(1, saleId);
                        cs.setInt(2, item.getIdProduk());
                        cs.setInt(3, item.getJumlah());
                        cs.execute();
                    }
                }

                c.commit();
                return saleId;
            } catch (SQLException | RuntimeException e) {
                try {
                    c.rollback();
                } catch (SQLException ex) {
                    // abaikan kegagalan rollback, error asli tetap dilempar
                }
                throw e;
            }
        }
    }

    /**
     * Mengubah status transaksi 'Diproses' menjadi 'Selesai'.
     * Stok sudah dikurangi saat transaksi dibuat, jadi tidak ada perubahan stok.
     */
    public void completeSale(int saleId) throws SQLException {
        String sql = "UPDATE penjualan SET status_penjualan = 'Selesai' "
                + "WHERE id_penjualan = ? AND status_penjualan = 'Diproses'";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, saleId);
            if (ps.executeUpdate() == 0) {
                throw new IllegalStateException(
                        "Hanya transaksi berstatus Diproses yang dapat diselesaikan.");
            }
        }
    }

    /**
     * Membatalkan transaksi 'Diproses' dan mengembalikan stok seluruh produk
     * yang ada di detail transaksi tersebut.
     */
    public void cancelSale(int saleId) throws SQLException {
        try (Connection c = Koneksi.getConnection()) {
            c.setAutoCommit(false);
            try {
                String status;
                try (PreparedStatement ps = c.prepareStatement(
                        "SELECT status_penjualan FROM penjualan WHERE id_penjualan = ? FOR UPDATE")) {
                    ps.setInt(1, saleId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new IllegalStateException("Transaksi tidak ditemukan.");
                        }
                        status = rs.getString(1);
                    }
                }
                if (!"Diproses".equals(status)) {
                    throw new IllegalStateException(
                            "Hanya transaksi berstatus Diproses yang dapat dibatalkan.");
                }

                String stockSql = "UPDATE produk p "
                        + "JOIN detail_penjualan d ON d.id_produk = p.id_produk "
                        + "SET p.stok = p.stok + d.jumlah WHERE d.id_penjualan = ?";
                try (PreparedStatement ps = c.prepareStatement(stockSql)) {
                    ps.setInt(1, saleId);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = c.prepareStatement(
                        "UPDATE penjualan SET status_penjualan = 'Dibatalkan' WHERE id_penjualan = ?")) {
                    ps.setInt(1, saleId);
                    ps.executeUpdate();
                }

                c.commit();
            } catch (SQLException | RuntimeException e) {
                try {
                    c.rollback();
                } catch (SQLException ex) {
                    // abaikan
                }
                throw e;
            }
        }
    }

    public Penjualan findById(int saleId) throws SQLException {
        String sql = BASE_SELECT + "WHERE pj.id_penjualan = ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, saleId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    /**
     * Mengambil daftar transaksi. Filter status boleh null/"Semua" untuk semua
     * status; tanggal boleh null untuk tanpa batas.
     */
    public List<Penjualan> findAll(String status, LocalDate from, LocalDate to) throws SQLException {
        List<Penjualan> results = new ArrayList<>();
        StringBuilder sql = new StringBuilder(BASE_SELECT).append("WHERE 1 = 1 ");
        List<Object> params = new ArrayList<>();

        if (status != null && !status.trim().isEmpty() && !"Semua".equalsIgnoreCase(status.trim())) {
            sql.append("AND pj.status_penjualan = ? ");
            params.add(status.trim());
        }
        if (from != null) {
            sql.append("AND pj.tanggal_penjualan >= ? ");
            params.add(Timestamp.valueOf(from.atStartOfDay()));
        }
        if (to != null) {
            sql.append("AND pj.tanggal_penjualan < ? ");
            params.add(Timestamp.valueOf(to.plusDays(1).atStartOfDay()));
        }
        sql.append("ORDER BY pj.tanggal_penjualan DESC, pj.id_penjualan DESC");

        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql.toString())) {
            for (int index = 0; index < params.size(); index++) {
                ps.setObject(index + 1, params.get(index));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    results.add(mapRow(rs));
                }
            }
        }
        return results;
    }

    public List<DetailPenjualan> findDetails(int saleId) throws SQLException {
        List<DetailPenjualan> results = new ArrayList<>();
        String sql = "SELECT d.id_detail, d.id_penjualan, d.id_produk, pr.nama_produk, d.jumlah, "
                + "d.harga_satuan, d.subtotal "
                + "FROM detail_penjualan d JOIN produk pr ON d.id_produk = pr.id_produk "
                + "WHERE d.id_penjualan = ? ORDER BY d.id_detail";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, saleId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DetailPenjualan detail = new DetailPenjualan();
                    detail.setIdDetail(rs.getInt("id_detail"));
                    detail.setIdPenjualan(rs.getInt("id_penjualan"));
                    detail.setIdProduk(rs.getInt("id_produk"));
                    detail.setNamaProduk(rs.getString("nama_produk"));
                    detail.setJumlah(rs.getInt("jumlah"));
                    detail.setHargaSatuan(rs.getBigDecimal("harga_satuan"));
                    detail.setSubtotal(rs.getBigDecimal("subtotal"));
                    results.add(detail);
                }
            }
        }
        return results;
    }

    private Penjualan mapRow(ResultSet rs) throws SQLException {
        Penjualan sale = new Penjualan();
        sale.setIdPenjualan(rs.getInt("id_penjualan"));
        int customerId = rs.getInt("id_pelanggan");
        sale.setIdPelanggan(rs.wasNull() ? null : customerId);
        sale.setNamaPelanggan(rs.getString("nama_pelanggan"));
        Timestamp timestamp = rs.getTimestamp("tanggal_penjualan");
        LocalDateTime dateTime = timestamp == null ? null : timestamp.toLocalDateTime();
        sale.setTanggalPenjualan(dateTime);
        sale.setJenisTransaksi(rs.getString("jenis_transaksi"));
        sale.setTotalHarga(rs.getBigDecimal("total_harga"));
        sale.setMetodePembayaran(rs.getString("metode_pembayaran"));
        sale.setStatusPenjualan(rs.getString("status_penjualan"));
        sale.setIdPengguna(rs.getInt("id_pengguna"));
        sale.setNamaPengguna(rs.getString("nama_pengguna"));
        return sale;
    }
}
