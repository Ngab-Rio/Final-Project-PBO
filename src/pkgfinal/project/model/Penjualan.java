package pkgfinal.project.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Penjualan {

    private int idPenjualan;
    private Integer idPelanggan;
    private String namaPelanggan;
    private LocalDateTime tanggalPenjualan;
    private String jenisTransaksi;
    private BigDecimal totalHarga;
    private String metodePembayaran;
    private String statusPenjualan;
    private int idPengguna;
    private String namaPengguna;

    public Penjualan() {
    }

    public int getIdPenjualan() {
        return idPenjualan;
    }

    public void setIdPenjualan(int idPenjualan) {
        this.idPenjualan = idPenjualan;
    }

    public Integer getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(Integer idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    public LocalDateTime getTanggalPenjualan() {
        return tanggalPenjualan;
    }

    public void setTanggalPenjualan(LocalDateTime tanggalPenjualan) {
        this.tanggalPenjualan = tanggalPenjualan;
    }

    public String getJenisTransaksi() {
        return jenisTransaksi;
    }

    public void setJenisTransaksi(String jenisTransaksi) {
        this.jenisTransaksi = jenisTransaksi;
    }

    public BigDecimal getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(BigDecimal totalHarga) {
        this.totalHarga = totalHarga;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }

    public String getStatusPenjualan() {
        return statusPenjualan;
    }

    public void setStatusPenjualan(String statusPenjualan) {
        this.statusPenjualan = statusPenjualan;
    }

    public int getIdPengguna() {
        return idPengguna;
    }

    public void setIdPengguna(int idPengguna) {
        this.idPengguna = idPengguna;
    }

    public String getNamaPengguna() {
        return namaPengguna;
    }

    public void setNamaPengguna(String namaPengguna) {
        this.namaPengguna = namaPengguna;
    }
}
