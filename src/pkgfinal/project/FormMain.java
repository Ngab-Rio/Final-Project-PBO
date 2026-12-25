package pkgfinal.project;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import pkgfinal.project.model.Pengguna;

/**
 * Menu utama aplikasi. Tombol yang tersedia menyesuaikan role pengguna:
 * Admin dapat mengakses semua menu, Kasir hanya menu transaksi, pelanggan,
 * dan laporan.
 */
public class FormMain extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormMain.class.getName());

    public FormMain() {
        initComponents();
        setLocationRelativeTo(null);
        lblTitle.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 16));
        lblMaster.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 12));
        lblTransaction.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 12));
        lblReport.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 12));
        applyAccessControl();
    }

    private void applyAccessControl() {
        Pengguna user = Session.getCurrentUser();
        if (user == null) {
            return;
        }
        lblUser.setText("Login sebagai: " + user.getNama() + " (" + user.getRole() + ")");
        if (!Session.isAdmin()) {
            // Master data hanya boleh dikelola Admin
            btnCategory.setEnabled(false);
            btnProduct.setEnabled(false);
            btnSupplier.setEnabled(false);
            btnUser.setEnabled(false);
        }
    }

    private void openForm(JFrame form) {
        form.setLocationRelativeTo(this);
        form.setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        lblUser = new javax.swing.JLabel();
        lblMaster = new javax.swing.JLabel();
        btnCategory = new javax.swing.JButton();
        btnProduct = new javax.swing.JButton();
        btnCustomer = new javax.swing.JButton();
        btnSupplier = new javax.swing.JButton();
        btnUser = new javax.swing.JButton();
        lblTransaction = new javax.swing.JLabel();
        btnCashier = new javax.swing.JButton();
        btnSales = new javax.swing.JButton();
        lblReport = new javax.swing.JLabel();
        btnReport = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        btnExit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Menu Utama - Aplikasi Kasir Komponen Elektronika");

        lblTitle.setText("APLIKASI KASIR & MANAJEMEN PENJUALAN");

        lblSubtitle.setText("Komponen Elektronika");

        lblUser.setText("Login sebagai: -");

        lblMaster.setText("DATA MASTER");

        btnCategory.setText("Kategori");
        btnCategory.addActionListener(this::btnCategoryActionPerformed);

        btnProduct.setText("Produk");
        btnProduct.addActionListener(this::btnProductActionPerformed);

        btnCustomer.setText("Pelanggan");
        btnCustomer.addActionListener(this::btnCustomerActionPerformed);

        btnSupplier.setText("Supplier");
        btnSupplier.addActionListener(this::btnSupplierActionPerformed);

        btnUser.setText("Pengguna");
        btnUser.addActionListener(this::btnUserActionPerformed);

        lblTransaction.setText("TRANSAKSI");

        btnCashier.setText("Kasir");
        btnCashier.addActionListener(this::btnCashierActionPerformed);

        btnSales.setText("Data Penjualan");
        btnSales.addActionListener(this::btnSalesActionPerformed);

        lblReport.setText("LAPORAN");

        btnReport.setText("Laporan Penjualan");
        btnReport.addActionListener(this::btnReportActionPerformed);

        btnLogout.setText("Logout");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        btnExit.setText("Keluar Aplikasi");
        btnExit.addActionListener(this::btnExitActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblTitle)
                .addComponent(lblSubtitle)
                .addComponent(lblUser)
                .addComponent(lblMaster)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(btnCategory)
                    .addGap(8, 8, 8)
                    .addComponent(btnProduct)
                    .addGap(8, 8, 8)
                    .addComponent(btnCustomer)
                    .addGap(8, 8, 8)
                    .addComponent(btnSupplier)
                    .addGap(8, 8, 8)
                    .addComponent(btnUser))
                .addComponent(lblTransaction)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(btnCashier)
                    .addGap(8, 8, 8)
                    .addComponent(btnSales))
                .addComponent(lblReport)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(btnReport))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(btnLogout)
                    .addGap(8, 8, 8)
                    .addComponent(btnExit)))
            .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addComponent(lblTitle)
            .addGap(8, 8, 8)
            .addComponent(lblSubtitle)
            .addGap(4, 4, 4)
            .addComponent(lblUser)
            .addGap(8, 8, 8)
            .addGap(4, 4, 4)
            .addComponent(lblMaster)
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnCategory)
                .addComponent(btnProduct)
                .addComponent(btnCustomer)
                .addComponent(btnSupplier)
                .addComponent(btnUser))
            .addGap(8, 8, 8)
            .addComponent(lblTransaction)
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnCashier)
                .addComponent(btnSales))
            .addGap(8, 8, 8)
            .addComponent(lblReport)
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnReport))
            .addGap(8, 8, 8)
            .addGap(16, 16, 16)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnLogout)
                .addComponent(btnExit))
            .addGap(8, 8, 8)
            .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();

    }// </editor-fold>//GEN-END:initComponents

    private void btnCategoryActionPerformed(java.awt.event.ActionEvent evt) {
        openForm(new FormKategori());
    }

    private void btnProductActionPerformed(java.awt.event.ActionEvent evt) {
        openForm(new FormProduk());
    }

    private void btnCustomerActionPerformed(java.awt.event.ActionEvent evt) {
        openForm(new FormPelanggan());
    }

    private void btnSupplierActionPerformed(java.awt.event.ActionEvent evt) {
        openForm(new FormSupplier());
    }

    private void btnUserActionPerformed(java.awt.event.ActionEvent evt) {
        openForm(new FormPengguna());
    }

    private void btnCashierActionPerformed(java.awt.event.ActionEvent evt) {
        openForm(new FormKasir());
    }

    private void btnSalesActionPerformed(java.awt.event.ActionEvent evt) {
        openForm(new FormPenjualan());
    }

    private void btnReportActionPerformed(java.awt.event.ActionEvent evt) {
        openForm(new FormLaporan());
    }

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {
        int choice = JOptionPane.showConfirmDialog(this, "Yakin ingin logout?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }
        Session.logout();
        new FormLogin().setVisible(true);
        dispose();
    }

    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {
        int choice = JOptionPane.showConfirmDialog(this, "Keluar dari aplikasi?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            Session.logout();
            System.exit(0);
        }
    }



    // Variables declaration - do not modify//GEN-BEGIN:variables

    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblUser;
    private javax.swing.JLabel lblMaster;
    private javax.swing.JButton btnCategory;
    private javax.swing.JButton btnProduct;
    private javax.swing.JButton btnCustomer;
    private javax.swing.JButton btnSupplier;
    private javax.swing.JButton btnUser;
    private javax.swing.JLabel lblTransaction;
    private javax.swing.JButton btnCashier;
    private javax.swing.JButton btnSales;
    private javax.swing.JLabel lblReport;
    private javax.swing.JButton btnReport;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnExit;

    // End of variables declaration//GEN-END:variables
}
