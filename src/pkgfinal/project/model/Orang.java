package pkgfinal.project.model;

/**
 * Kelas abstrak untuk orang yang memiliki data kontak (nama, telepon, email,
 * alamat). Diturunkan oleh Pelanggan, Supplier, dan Pengguna.
 */
public abstract class Orang {

    private String nama;
    private String noTelepon;
    private String email;
    private String alamat;

    public Orang() {
    }

    public Orang(String nama, String noTelepon, String email, String alamat) {
        this.nama = nama;
        this.noTelepon = noTelepon;
        this.email = email;
        this.alamat = alamat;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
}
