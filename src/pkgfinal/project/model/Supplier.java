package pkgfinal.project.model;

public class Supplier extends Orang {

    private int idSupplier;

    public Supplier() {
    }

    public Supplier(int idSupplier, String nama, String noTelepon, String email, String alamat) {
        super(nama, noTelepon, email, alamat);
        this.idSupplier = idSupplier;
    }

    public int getIdSupplier() {
        return idSupplier;
    }

    public void setIdSupplier(int idSupplier) {
        this.idSupplier = idSupplier;
    }

    @Override
    public String toString() {
        return getNama();
    }
}
