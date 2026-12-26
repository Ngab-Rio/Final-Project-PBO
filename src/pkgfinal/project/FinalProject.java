package pkgfinal.project;

import javax.swing.UIManager;

/**
 * Aplikasi Kasir dan Manajemen Penjualan Komponen Elektronika.
 * Titik masuk aplikasi: menampilkan form login.
 */
public class FinalProject {

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(FinalProject.class.getName())
                    .log(java.util.logging.Level.WARNING, "Gagal memasang Look and Feel Nimbus", ex);
        }

        Ui.install();
        java.awt.EventQueue.invokeLater(() -> new FormLogin().setVisible(true));
    }
}
