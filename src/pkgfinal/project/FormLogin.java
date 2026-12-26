package pkgfinal.project;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import pkgfinal.project.dao.PenggunaDao;
import pkgfinal.project.model.Pengguna;

/**
 * Form login pengguna. Hanya akun berstatus Aktif yang dapat masuk.
 */
public class FormLogin extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormLogin.class.getName());

    private final PenggunaDao userDao = new PenggunaDao();

    public FormLogin() {
        initComponents();
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(btnLogin);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        btnLogin = new javax.swing.JButton();
        btnExit = new javax.swing.JButton();
        lblInfo = new javax.swing.JLabel();

        Ui.install();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login - Aplikasi Kasir Komponen Elektronika");
        setResizable(false);

        // ---- Panel kiri: identitas aplikasi ----
        JPanel brandPanel = new JPanel(new BorderLayout());
        brandPanel.setBackground(Ui.SIDEBAR);
        brandPanel.setPreferredSize(new Dimension(420, 560));
        brandPanel.setBorder(new EmptyBorder(44, 44, 36, 44));

        JLabel badge = Ui.pill("SISTEM KASIR & PENJUALAN", new Color(0x1E293B), new Color(0x93C5FD));
        JPanel badgeRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        badgeRow.setOpaque(false);
        badgeRow.add(badge);
        brandPanel.add(badgeRow, BorderLayout.NORTH);

        JPanel brandCenter = new JPanel();
        brandCenter.setOpaque(false);
        brandCenter.setLayout(new BoxLayout(brandCenter, BoxLayout.Y_AXIS));

        JPanel accentBar = new JPanel();
        accentBar.setBackground(Ui.ACCENT);
        accentBar.setPreferredSize(new Dimension(44, 4));
        accentBar.setMaximumSize(new Dimension(44, 4));
        accentBar.setAlignmentX(Component.LEFT_ALIGNMENT);
        brandCenter.add(accentBar);
        brandCenter.add(Box.createVerticalStrut(22));

        lblTitle.setText("<html>Komponen<br>Elektronika</html>");
        lblTitle.setFont(new Font(Ui.FONT_TITLE.getFamily(), Font.BOLD, 30));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        brandCenter.add(lblTitle);
        brandCenter.add(Box.createVerticalStrut(14));

        lblSubtitle.setText("<html>Aplikasi kasir dan manajemen penjualan<br>komponen elektronika.</html>");
        lblSubtitle.setFont(new Font(Ui.FONT_BASE.getFamily(), Font.PLAIN, 14));
        lblSubtitle.setForeground(new Color(0xCBD5E1));
        lblSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        brandCenter.add(lblSubtitle);
        brandCenter.add(Box.createVerticalStrut(34));

        String[] highlights = {
            "Katalog produk dan pengelolaan stok",
            "Transaksi eceran dan grosir",
            "Riwayat transaksi dan laporan penjualan"
        };
        for (String highlight : highlights) {
            JLabel item = new JLabel(highlight);
            item.setFont(Ui.FONT_BASE);
            item.setForeground(new Color(0x94A3B8));
            item.setBorder(new EmptyBorder(0, 14, 0, 0));
            item.setAlignmentX(Component.LEFT_ALIGNMENT);
            brandCenter.add(item);
            brandCenter.add(Box.createVerticalStrut(10));
        }

        JPanel centerWrap = new JPanel(new GridBagLayout());
        centerWrap.setOpaque(false);
        GridBagConstraints gbcCenter = new GridBagConstraints();
        gbcCenter.gridx = 0;
        gbcCenter.gridy = 0;
        gbcCenter.anchor = GridBagConstraints.WEST;
        gbcCenter.weightx = 1;
        centerWrap.add(brandCenter, gbcCenter);
        brandPanel.add(centerWrap, BorderLayout.CENTER);

        JLabel brandFooter = new JLabel("Java Swing  ·  JDBC  ·  MySQL");
        brandFooter.setFont(Ui.FONT_SMALL);
        brandFooter.setForeground(new Color(0x64748B));
        brandPanel.add(brandFooter, BorderLayout.SOUTH);

        // ---- Panel kanan: form login ----
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(Ui.BG);
        rightPanel.setBorder(new EmptyBorder(28, 36, 28, 36));

        Ui.RoundedPanel card = Ui.card();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Ui.SURFACE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new Ui.RoundedBorder(Ui.BORDER, 14, new Insets(0, 0, 0, 0)),
                new EmptyBorder(30, 30, 30, 30)));

        JLabel heading = new JLabel("Masuk ke aplikasi");
        heading.setFont(new Font(Ui.FONT_SECTION.getFamily(), Font.BOLD, 20));
        heading.setForeground(Ui.INK);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(heading);
        card.add(Box.createVerticalStrut(6));

        JLabel caption = Ui.subtitle("Gunakan akun terdaftar untuk melanjutkan.");
        caption.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(caption);
        card.add(Box.createVerticalStrut(22));

        lblUsername.setText("Username");
        Ui.field(txtUsername);
        txtUsername.setPreferredSize(new Dimension(324, 38));
        JPanel usernameGroup = Ui.formField(lblUsername, txtUsername);
        card.add(usernameGroup);
        card.add(Box.createVerticalStrut(14));

        lblPassword.setText("Password");
        Ui.passwordField(txtPassword);
        txtPassword.setPreferredSize(new Dimension(324, 38));
        JPanel passwordGroup = Ui.formField(lblPassword, txtPassword);
        card.add(passwordGroup);
        card.add(Box.createVerticalStrut(22));

        btnLogin.setText("Login");
        Ui.primary(btnLogin);
        btnLogin.setPreferredSize(new Dimension(324, 40));
        btnLogin.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btnLogin.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnLogin.addActionListener(this::btnLoginActionPerformed);
        card.add(btnLogin);
        card.add(Box.createVerticalStrut(10));

        btnExit.setText("Keluar");
        Ui.secondary(btnExit);
        btnExit.setPreferredSize(new Dimension(324, 38));
        btnExit.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        btnExit.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnExit.addActionListener(this::btnExitActionPerformed);
        card.add(btnExit);
        card.add(Box.createVerticalStrut(20));

        Ui.RoundedPanel infoBox = Ui.softCard(Ui.SURFACE_ALT);
        infoBox.setBorder(BorderFactory.createCompoundBorder(
                new Ui.RoundedBorder(Ui.BORDER, 10, new Insets(0, 0, 0, 0)),
                new EmptyBorder(10, 12, 10, 12)));
        lblInfo.setText("<html>Akun demo:<br><b>admin / admin123</b> (Admin)<br><b>kasir / kasir123</b> (Kasir)</html>");
        lblInfo.setFont(Ui.FONT_SMALL);
        lblInfo.setForeground(Ui.MUTED);
        infoBox.add(lblInfo, BorderLayout.CENTER);
        infoBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, infoBox.getPreferredSize().height));
        card.add(infoBox);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        rightPanel.add(card, gbc);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Ui.BG);
        root.add(brandPanel, BorderLayout.WEST);
        root.add(rightPanel, BorderLayout.CENTER);
        setContentPane(root);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {
        String username = txtUsername.getText().trim().toLowerCase();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan password wajib diisi.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Pengguna user = userDao.findByUsername(username);
            if (user == null || !PasswordUtil.matches(password, user.getPassword())) {
                JOptionPane.showMessageDialog(this, "Username atau password salah.",
                        "Login Gagal", JOptionPane.ERROR_MESSAGE);
                txtPassword.setText("");
                return;
            }
            if (!"Aktif".equals(user.getStatus())) {
                JOptionPane.showMessageDialog(this, "Akun Anda sedang nonaktif. Hubungi Admin.",
                        "Login Gagal", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Session.login(user);
            new FormMain().setVisible(true);
            dispose();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Tidak dapat terhubung ke database.\nPeriksa apakah MySQL sudah berjalan.\n\n"
                    + e.getMessage(),
                    "Error Database", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnLoginActionPerformed

    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {
        int choice = JOptionPane.showConfirmDialog(this, "Keluar dari aplikasi?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            dispose();
        }
    }//GEN-LAST:event_btnExitActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables

    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JTextField txtUsername;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JButton btnLogin;
    private javax.swing.JButton btnExit;
    private javax.swing.JLabel lblInfo;

    // End of variables declaration//GEN-END:variables
}
