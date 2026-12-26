package pkgfinal.project;

import java.util.List;
import pkgfinal.project.model.DetailPenjualan;
import pkgfinal.project.model.Penjualan;

/**
 * Membuat teks struk penjualan sederhana untuk ditampilkan setelah transaksi.
 */
public final class Struk {

    private Struk() {
    }

    public static String build(Penjualan sale, List<DetailPenjualan> details) {
        StringBuilder receipt = new StringBuilder();
        receipt.append("========================================\n");
        receipt.append("        STRUK PENJUALAN\n");
        receipt.append("   Toko Komponen Elektronika\n");
        receipt.append("========================================\n");
        receipt.append("No. Transaksi : ").append(sale.getIdPenjualan()).append("\n");
        receipt.append("Tanggal       : ").append(Util.formatDateTime(sale.getTanggalPenjualan())).append("\n");
        receipt.append("Pelanggan     : ").append(sale.getNamaPelanggan() == null ? "Umum" : sale.getNamaPelanggan()).append("\n");
        receipt.append("Jenis         : ").append(sale.getJenisTransaksi()).append("\n");
        receipt.append("Kasir         : ").append(sale.getNamaPengguna() == null ? "-" : sale.getNamaPengguna()).append("\n");
        receipt.append("Metode Bayar  : ").append(sale.getMetodePembayaran()).append("\n");
        receipt.append("Status        : ").append(sale.getStatusPenjualan()).append("\n");
        receipt.append("----------------------------------------\n");
        for (DetailPenjualan item : details) {
            receipt.append(item.getNamaProduk()).append("\n");
            receipt.append("   ").append(item.getJumlah()).append(" x ")
                    .append(Util.formatRupiah(item.getHargaSatuan())).append(" = ")
                    .append(Util.formatRupiah(item.getSubtotal())).append("\n");
        }
        receipt.append("----------------------------------------\n");
        receipt.append("TOTAL         : ").append(Util.formatRupiah(sale.getTotalHarga())).append("\n");
        receipt.append("========================================\n");
        receipt.append("      Terima kasih telah berbelanja\n");
        return receipt.toString();
    }
}
