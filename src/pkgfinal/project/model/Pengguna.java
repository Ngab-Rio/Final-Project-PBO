package pkgfinal.project.model;

public class Pengguna extends Orang {

    private int idPengguna;
    private String username;
    private String password;
    private String role;
    private String status;

    public Pengguna() {
    }

    public Pengguna(int idPengguna, String nama, String username, String password,
            String role, String noTelepon, String status) {
        super(nama, noTelepon, null, null);
        this.idPengguna = idPengguna;
        this.username = username;
        this.password = password;
        this.role = role;
        this.status = status;
    }

    public int getIdPengguna() {
        return idPengguna;
    }

    public void setIdPengguna(int idPengguna) {
        this.idPengguna = idPengguna;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return getNama();
    }
}
