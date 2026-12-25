package pkgfinal.project.model;

import java.math.BigDecimal;

/**
 * Satu baris produk di keranjang transaksi kasir.
 */
public class ItemKeranjang {

    private final int idProduk;
    private final String namaProduk;
    private final BigDecimal harga;
    private int jumlah;

    public ItemKeranjang(int idProduk, String namaProduk, BigDecimal harga, int jumlah) {
        this.idProduk = idProduk;
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    public int getIdProduk() {
        return idProduk;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public BigDecimal getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public void tambahJumlah(int tambahan) {
        this.jumlah += tambahan;
    }

    public BigDecimal getSubtotal() {
        return harga.multiply(BigDecimal.valueOf(jumlah));
    }
}
