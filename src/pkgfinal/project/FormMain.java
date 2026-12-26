package pkgfinal.project;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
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
        applyAccessControl();
    }

    private void applyAccessControl() {
        Pengguna user = Session.getCurrentUser();
        if (user == null) {
            return;
        }
        lblUser.setText("<html>Login sebagai:<br><b>" + user.getNama() + "</b> (" + user.getRole() + ")</html>");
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

        Ui.install();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Menu Utama - Aplikasi Kasir Komponen Elektronika");
        setMinimumSize(new Dimension(1000, 760));

        // ---- Sidebar navigasi ----
        Ui.RoundedPanel sidebar = new Ui.RoundedPanel();
        sidebar.setRadius(18);
        sidebar.setBackground(Ui.SIDEBAR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(22, 16, 18, 16));
        sidebar.setPreferredSize(new Dimension(252, 0));

        JLabel brand = new JLabel("Komponen Elektronika");
        brand.setFont(new Font(Ui.FONT_FAMILY_NAME, Font.BOLD, 16));
        brand.setForeground(Color.WHITE);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(brand);
        sidebar.add(Box.createVerticalStrut(2));
        JLabel brandSub = new JLabel("Sistem Kasir & Penjualan");
        brandSub.setFont(Ui.FONT_SMALL);
        brandSub.setForeground(new Color(0x93C5FD));
        brandSub.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(brandSub);
        sidebar.add(Box.createVerticalStrut(18));

        Ui.RoundedPanel userBox = Ui.softCard(new Color(0x1E293B));
        userBox.setBorder(BorderFactory.createCompoundBorder(
                new Ui.RoundedBorder(new Color(0x334155), 10, new java.awt.Insets(0, 0, 0, 0)),
                new EmptyBorder(10, 12, 10, 12)));
        lblUser.setFont(Ui.FONT_SMALL);
        lblUser.setForeground(Ui.SIDEBAR_TEXT);
        userBox.add(lblUser, BorderLayout.CENTER);
        userBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        userBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));
        userBox.setMinimumSize(new Dimension(100, 58));
        sidebar.add(userBox);
        sidebar.add(Box.createVerticalStrut(22));

        lblMaster.setText("DATA MASTER");
        styleSidebarSection(lblMaster);
        sidebar.add(lblMaster);
        sidebar.add(Box.createVerticalStrut(6));

        btnCategory.setText("Kategori");
        addNavButton(sidebar, btnCategory, this::btnCategoryActionPerformed);
        btnProduct.setText("Produk");
        addNavButton(sidebar, btnProduct, this::btnProductActionPerformed);
        btnCustomer.setText("Pelanggan");
        addNavButton(sidebar, btnCustomer, this::btnCustomerActionPerformed);
        btnSupplier.setText("Supplier");
        addNavButton(sidebar, btnSupplier, this::btnSupplierActionPerformed);
        btnUser.setText("Pengguna");
        addNavButton(sidebar, btnUser, this::btnUserActionPerformed);

        sidebar.add(Box.createVerticalStrut(18));
        lblTransaction.setText("TRANSAKSI");
        styleSidebarSection(lblTransaction);
        sidebar.add(lblTransaction);
        sidebar.add(Box.createVerticalStrut(6));

        btnCashier.setText("Kasir");
        addNavButton(sidebar, btnCashier, this::btnCashierActionPerformed);
        btnSales.setText("Data Penjualan");
        addNavButton(sidebar, btnSales, this::btnSalesActionPerformed);

        sidebar.add(Box.createVerticalStrut(18));
        lblReport.setText("LAPORAN");
        styleSidebarSection(lblReport);
        sidebar.add(lblReport);
        sidebar.add(Box.createVerticalStrut(6));

        btnReport.setText("Laporan Penjualan");
        addNavButton(sidebar, btnReport, this::btnReportActionPerformed);

        sidebar.add(Box.createVerticalGlue());

        JPanel divider = new JPanel();
        divider.setBackground(new Color(0x1E293B));
        divider.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        divider.setPreferredSize(new Dimension(10, 1));
        divider.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(divider);
        sidebar.add(Box.createVerticalStrut(12));

        btnLogout.setText("Logout");
        Ui.sidebarButton(btnLogout);
        btnLogout.addActionListener(this::btnLogoutActionPerformed);
        sidebar.add(btnLogout);
        sidebar.add(Box.createVerticalStrut(4));

        btnExit.setText("Keluar Aplikasi");
        Ui.sidebarDangerButton(btnExit);
        btnExit.addActionListener(this::btnExitActionPerformed);
        sidebar.add(btnExit);

        // ---- Area konten ----
        JPanel content = new JPanel(new BorderLayout());
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(8, 24, 8, 8));

        JPanel header = Ui.header(lblTitle, "Menu Utama",
                "Pilih menu di panel kiri untuk mulai mengelola data dan transaksi.");
        content.add(header, BorderLayout.NORTH);

        Ui.RoundedPanel overview = Ui.card();
        overview.setLayout(new BoxLayout(overview, BoxLayout.Y_AXIS));
        overview.setBorder(BorderFactory.createCompoundBorder(
                new Ui.RoundedBorder(Ui.BORDER, 14, new java.awt.Insets(0, 0, 0, 0)),
                new EmptyBorder(24, 24, 24, 24)));

        JLabel overviewTitle = Ui.sectionTitle("Panduan Singkat");
        overviewTitle.setFont(new Font(Ui.FONT_FAMILY_NAME, Font.BOLD, 16));
        overviewTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        overview.add(overviewTitle);
        overview.add(Box.createVerticalStrut(4));
        lblSubtitle.setText("Setiap kelompok menu memiliki fungsi berikut:");
        lblSubtitle.setFont(Ui.FONT_BASE);
        lblSubtitle.setForeground(Ui.MUTED);
        lblSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        overview.add(lblSubtitle);
        overview.add(Box.createVerticalStrut(18));

        JPanel tiles = new JPanel(new GridLayout(1, 3, 14, 0));
        tiles.setOpaque(false);
        tiles.setAlignmentX(Component.LEFT_ALIGNMENT);
        tiles.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        tiles.setPreferredSize(new Dimension(600, 150));
        tiles.add(infoTile("Data Master",
                "Kelola kategori, produk, pelanggan, supplier, dan pengguna. Menu ini hanya tersedia untuk Admin.",
                Ui.ACCENT_SOFT, Ui.ACCENT_INK));
        tiles.add(infoTile("Transaksi",
                "Buat transaksi penjualan di menu Kasir, lalu pantau status dan proses transaksi di Data Penjualan.",
                Ui.CHART_TEAL, new Color(0x115E59)));
        tiles.add(infoTile("Laporan",
                "Lihat ringkasan pendapatan, produk terlaris, dan rekap penjualan bulanan berdasarkan transaksi selesai.",
                Ui.CHART_AMBER, new Color(0x92400E)));
        overview.add(tiles);
        overview.add(Box.createVerticalGlue());

        content.add(overview, BorderLayout.CENTER);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Ui.BG);
        root.setBorder(new EmptyBorder(16, 16, 16, 16));
        root.add(sidebar, BorderLayout.WEST);
        root.add(content, BorderLayout.CENTER);
        setContentPane(root);
        pack();
        setSize(new Dimension(1120, 800));
    }// </editor-fold>//GEN-END:initComponents

    private void styleSidebarSection(JLabel label) {
        label.setFont(new Font(Ui.FONT_FAMILY_NAME, Font.BOLD, 11));
        label.setForeground(new Color(0x64748B));
        label.setBorder(new EmptyBorder(0, 4, 0, 0));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void addNavButton(JPanel sidebar, javax.swing.JButton button,
            java.awt.event.ActionListener listener) {
        Ui.sidebarButton(button);
        button.setFont(Ui.FONT_BASE);
        button.addActionListener(listener);
        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(2));
    }

    private JPanel infoTile(String title, String description, Color background, Color titleColor) {
        Ui.RoundedPanel tile = new Ui.RoundedPanel();
        tile.setBackground(background);
        tile.setLayout(new BoxLayout(tile, BoxLayout.Y_AXIS));
        tile.setBorder(new EmptyBorder(16, 16, 16, 16));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font(Ui.FONT_FAMILY_NAME, Font.BOLD, 14));
        titleLabel.setForeground(titleColor);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel descriptionLabel = new JLabel("<html><body style='width:132px'>" + description + "</body></html>");
        descriptionLabel.setFont(Ui.FONT_SMALL);
        descriptionLabel.setForeground(Ui.INK_SOFT);
        descriptionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        tile.add(titleLabel);
        tile.add(Box.createVerticalStrut(8));
        tile.add(descriptionLabel);
        return tile;
    }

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
