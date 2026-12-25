package pkgfinal.project.model;

public class Pelanggan extends Orang {

    private int idPelanggan;

    public Pelanggan() {
    }

    public Pelanggan(int idPelanggan, String nama, String noTelepon, String email, String alamat) {
        super(nama, noTelepon, email, alamat);
        this.idPelanggan = idPelanggan;
    }

    public int getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(int idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    @Override
    public String toString() {
        return getNama();
    }
}
