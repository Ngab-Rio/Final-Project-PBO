package pkgfinal.project;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.sql.SQLException;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import pkgfinal.project.dao.PenggunaDao;
import pkgfinal.project.model.Pengguna;

/**
 * Form kelola akun pengguna (khusus Admin). Password di-hash di PenggunaDao.
 */
public class FormPengguna extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormPengguna.class.getName());

    private final PenggunaDao userDao = new PenggunaDao();
    private DefaultTableModel userModel;

    public FormPengguna() {
        initComponents();
        setLocationRelativeTo(null);

        userModel = new DefaultTableModel(
                new Object[]{"ID", "Nama", "Username", "Role", "No. Telepon", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblUser.setModel(userModel);
        Ui.setColumnWidths(tblUser, 50, 170, 130, 80, 120, 90);
        loadData();
    }

    private void loadData() {
        userModel.setRowCount(0);
        try {
            for (Pengguna user : userDao.findAll()) {
                userModel.addRow(new Object[]{
                    user.getIdPengguna(), user.getNama(), user.getUsername(), user.getRole(),
                    user.getNoTelepon(), user.getStatus()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data pengguna: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        txtName.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtPhone.setText("");
        cmbRole.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        tblUser.clearSelection();
    }

    private int getSelectedId() {
        int row = tblUser.getSelectedRow();
        if (row == -1) {
            return -1;
        }
        return Integer.parseInt(userModel.getValueAt(row, 0).toString());
    }

    private Pengguna readForm() {
        Pengguna user = new Pengguna();
        user.setNama(txtName.getText());
        user.setUsername(txtUsername.getText());
        user.setRole((String) cmbRole.getSelectedItem());
        user.setStatus((String) cmbStatus.getSelectedItem());
        user.setNoTelepon(txtPhone.getText());
        return user;
    }

    private String getNewPassword() {
        return new String(txtPassword.getPassword());
    }

    private void fillForm(Pengguna user) {
        txtName.setText(user.getNama());
        txtUsername.setText(user.getUsername());
        txtPassword.setText("");
        txtPhone.setText(user.getNoTelepon() == null ? "" : user.getNoTelepon());
        cmbRole.setSelectedItem(user.getRole());
        cmbStatus.setSelectedItem(user.getStatus());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblRole = new javax.swing.JLabel();
        cmbRole = new javax.swing.JComboBox<>();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        lblInfo = new javax.swing.JLabel();
        scrUser = new javax.swing.JScrollPane();
        tblUser = new javax.swing.JTable();
        btnAdd = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();

        Ui.install();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Pengguna");
        setMinimumSize(new Dimension(1000, 660));

        lblName.setText("Nama Pengguna");
        lblUsername.setText("Username");
        lblPassword.setText("Password");
        lblRole.setText("Role");
        lblStatus.setText("Status");
        lblPhone.setText("No. Telepon");
        lblInfo.setText("<html>Kosongkan password saat Ubah jika tidak ingin mengganti password.</html>");
        lblInfo.setFont(Ui.FONT_SMALL);
        lblInfo.setForeground(Ui.MUTED);

        Ui.field(txtName);
        Ui.field(txtUsername);
        Ui.passwordField(txtPassword);
        Ui.field(txtPhone);
        cmbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Admin", "Kasir" }));
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Aktif", "Nonaktif" }));
        Ui.combo(cmbRole);
        Ui.combo(cmbStatus);

        tblUser.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[]{"ID", "Nama", "Username", "Role", "No. Telepon", "Status"}));
        tblUser.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblUserMouseClicked(evt);
            }
        });
        scrUser.setViewportView(tblUser);
        Ui.styleTable(tblUser, scrUser);

        btnAdd.setText("Tambah");
        Ui.primary(btnAdd);
        btnAdd.addActionListener(this::btnAddActionPerformed);
        btnEdit.setText("Ubah");
        Ui.secondary(btnEdit);
        btnEdit.addActionListener(this::btnEditActionPerformed);
        btnDelete.setText("Hapus");
        Ui.danger(btnDelete);
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        btnClear.setText("Bersihkan");
        Ui.ghost(btnClear);
        btnClear.addActionListener(this::btnClearActionPerformed);

        JPanel header = Ui.header(lblTitle, "Data Pengguna",
                "Kelola akun Admin dan Kasir. Password disimpan dalam bentuk hash.");

        Ui.RoundedPanel formCard = Ui.card();
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        JLabel formTitle = Ui.sectionTitle("Form Pengguna");
        formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        formCard.add(formTitle);
        formCard.add(Box.createVerticalStrut(14));
        formCard.add(Ui.formField(lblName, txtName));
        formCard.add(Box.createVerticalStrut(12));
        formCard.add(Ui.formField(lblUsername, txtUsername));
        formCard.add(Box.createVerticalStrut(12));
        formCard.add(Ui.formField(lblPassword, txtPassword));
        formCard.add(Box.createVerticalStrut(12));

        JPanel roleStatusRow = Ui.twoColumns(
                Ui.formField(lblRole, cmbRole),
                Ui.formField(lblStatus, cmbStatus), 10);
        formCard.add(roleStatusRow);
        formCard.add(Box.createVerticalStrut(12));
        formCard.add(Ui.formField(lblPhone, txtPhone));
        formCard.add(Box.createVerticalStrut(10));
        lblInfo.setAlignmentX(Component.LEFT_ALIGNMENT);
        formCard.add(lblInfo);
        formCard.add(Box.createVerticalStrut(16));

        JPanel buttons = new JPanel(new GridLayout(2, 2, 8, 8));
        buttons.setOpaque(false);
        buttons.add(btnAdd);
        buttons.add(btnEdit);
        buttons.add(btnDelete);
        buttons.add(btnClear);
        buttons.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttons.setMaximumSize(new Dimension(Integer.MAX_VALUE, 84));
        formCard.add(buttons);
        formCard.add(Box.createVerticalGlue());

        Ui.RoundedPanel tableCard = Ui.card(new BorderLayout(0, 10));
        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setOpaque(false);
        tableHeader.add(Ui.sectionTitle("Daftar Pengguna"), BorderLayout.WEST);
        tableHeader.add(Ui.subtitle("Pilih baris untuk mengisi form."), BorderLayout.EAST);
        tableCard.add(tableHeader, BorderLayout.NORTH);
        tableCard.add(scrUser, BorderLayout.CENTER);

        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1;
        gbc.gridx = 0;
        gbc.weightx = 0.35;
        gbc.insets = new Insets(0, 0, 0, 14);
        content.add(formCard, gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.65;
        gbc.insets = new Insets(0, 0, 0, 0);
        content.add(tableCard, gbc);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(Ui.BG);
        root.setBorder(new EmptyBorder(20, 24, 20, 24));
        root.add(header, BorderLayout.NORTH);
        root.add(content, BorderLayout.CENTER);
        setContentPane(root);
        pack();
        setSize(new Dimension(1140, 720));
    }// </editor-fold>//GEN-END:initComponents

    private void tblUserMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblUser.getSelectedRow();
        if (row == -1) {
            return;
        }
        int id = Integer.parseInt(userModel.getValueAt(row, 0).toString());
        try {
            Pengguna user = userDao.findById(id);
            if (user != null) {
                fillForm(user);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil data pengguna: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_tblUserMouseClicked

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            userDao.insert(readForm(), getNewPassword());
            JOptionPane.showMessageDialog(this, "Pengguna berhasil ditambahkan.");
            loadData();
            clearForm();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menambah pengguna: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data pengguna yang ingin diubah terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Pengguna user = readForm();
        user.setIdPengguna(id);

        Pengguna currentUser = Session.getCurrentUser();
        boolean isCurrentUser = currentUser != null && currentUser.getIdPengguna() == id;
        if (isCurrentUser && (!"Admin".equals(user.getRole()) || !"Aktif".equals(user.getStatus()))) {
            JOptionPane.showMessageDialog(this,
                    "Anda tidak dapat menonaktifkan atau mengubah role akun sendiri.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            userDao.update(user, getNewPassword());
            if (isCurrentUser) {
                Session.login(userDao.findById(id));
            }
            JOptionPane.showMessageDialog(this, "Data pengguna berhasil diubah.");
            loadData();
            clearForm();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah pengguna: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data pengguna yang ingin dihapus terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Pengguna currentUser = Session.getCurrentUser();
        if (currentUser != null && currentUser.getIdPengguna() == id) {
            JOptionPane.showMessageDialog(this, "Anda tidak dapat menghapus akun yang sedang digunakan.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Hapus pengguna yang dipilih?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            userDao.delete(id);
            JOptionPane.showMessageDialog(this, "Pengguna berhasil dihapus.");
            loadData();
            clearForm();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus pengguna: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {
        clearForm();
    }//GEN-LAST:event_btnClearActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables

    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblName;
    private javax.swing.JTextField txtName;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JTextField txtUsername;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JLabel lblRole;
    private javax.swing.JComboBox<String> cmbRole;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JScrollPane scrUser;
    private javax.swing.JTable tblUser;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnClear;

    // End of variables declaration//GEN-END:variables
}
