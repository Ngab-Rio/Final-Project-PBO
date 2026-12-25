package pkgfinal.project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import pkgfinal.project.Koneksi;

/**
 * Query laporan penjualan. Seluruh ringkasan dihitung dari transaksi
 * berstatus 'Selesai' pada rentang tanggal tertentu (inklusif).
 */
public class LaporanDao {

    /**
     * @return array berisi [jumlah transaksi selesai (Long), total pendapatan
     * (BigDecimal), rata-rata transaksi (BigDecimal)]
     */
    public Object[] getSummary(LocalDate from, LocalDate to) throws SQLException {
        String sql = "SELECT COUNT(*) AS jumlah_transaksi, "
                + "COALESCE(SUM(total_harga), 0) AS total_pendapatan, "
                + "COALESCE(AVG(total_harga), 0) AS rata_rata "
                + "FROM penjualan WHERE status_penjualan = 'Selesai' "
                + "AND tanggal_penjualan >= ? AND tanggal_penjualan < ?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setTimestamp(1, startOfDay(from));
            ps.setTimestamp(2, startOfNextDay(to));
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return new Object[]{
                    rs.getLong("jumlah_transaksi"),
                    rs.getBigDecimal("total_pendapatan"),
                    rs.getBigDecimal("rata_rata")
                };
            }
        }
    }

    /**
     * @return daftar baris [nama produk (String), total terjual (Long/Int),
     * total penjualan (BigDecimal)] diurutkan dari yang paling laku.
     */
    public List<Object[]> getBestSellingProducts(LocalDate from, LocalDate to) throws SQLException {
        List<Object[]> results = new ArrayList<>();
        String sql = "SELECT pr.nama_produk, SUM(dp.jumlah) AS total_terjual, "
                + "SUM(dp.subtotal) AS total_penjualan "
                + "FROM detail_penjualan dp "
                + "JOIN produk pr ON dp.id_produk = pr.id_produk "
                + "JOIN penjualan pj ON dp.id_penjualan = pj.id_penjualan "
                + "WHERE pj.status_penjualan = 'Selesai' "
                + "AND pj.tanggal_penjualan >= ? AND pj.tanggal_penjualan < ? "
                + "GROUP BY pr.id_produk, pr.nama_produk "
                + "ORDER BY total_terjual DESC, pr.nama_produk";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setTimestamp(1, startOfDay(from));
            ps.setTimestamp(2, startOfNextDay(to));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    results.add(new Object[]{
                        rs.getString("nama_produk"),
                        rs.getLong("total_terjual"),
                        rs.getBigDecimal("total_penjualan")
                    });
                }
            }
        }
        return results;
    }

    /**
     * @return daftar baris [bulan (String yyyy-MM), jumlah transaksi (Long),
     * total pendapatan (BigDecimal)].
     */
    public List<Object[]> getMonthlySales(LocalDate from, LocalDate to) throws SQLException {
        List<Object[]> results = new ArrayList<>();
        String sql = "SELECT DATE_FORMAT(tanggal_penjualan, '%Y-%m') AS bulan, "
                + "COUNT(*) AS jumlah_transaksi, COALESCE(SUM(total_harga), 0) AS total_pendapatan "
                + "FROM penjualan WHERE status_penjualan = 'Selesai' "
                + "AND tanggal_penjualan >= ? AND tanggal_penjualan < ? "
                + "GROUP BY DATE_FORMAT(tanggal_penjualan, '%Y-%m') ORDER BY bulan";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setTimestamp(1, startOfDay(from));
            ps.setTimestamp(2, startOfNextDay(to));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    results.add(new Object[]{
                        rs.getString("bulan"),
                        rs.getLong("jumlah_transaksi"),
                        rs.getBigDecimal("total_pendapatan")
                    });
                }
            }
        }
        return results;
    }

    private Timestamp startOfDay(LocalDate date) {
        return Timestamp.valueOf(date.atStartOfDay());
    }

    private Timestamp startOfNextDay(LocalDate date) {
        return Timestamp.valueOf(date.plusDays(1).atStartOfDay());
    }
}
