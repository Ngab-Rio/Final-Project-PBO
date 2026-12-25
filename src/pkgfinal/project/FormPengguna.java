package pkgfinal.project;

import java.sql.SQLException;
import javax.swing.JOptionPane;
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
        lblTitle.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 16));

        userModel = new DefaultTableModel(
                new Object[]{"ID", "Nama", "Username", "Role", "No. Telepon", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblUser.setModel(userModel);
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

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Pengguna");

        lblTitle.setText("DATA PENGGUNA");

        lblName.setText("Nama Pengguna");

        lblUsername.setText("Username");

        lblPassword.setText("Password");

        lblRole.setText("Role");

        cmbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Admin", "Kasir" }));

        lblStatus.setText("Status");

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Aktif", "Nonaktif" }));

        lblPhone.setText("No. Telepon");

        lblInfo.setText("Kosongkan password saat Ubah jika tidak ingin mengganti password.");

        tblUser.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "ID", "Nama", "Username", "Role", "No. Telepon", "Status"
            }
        ));
        tblUser.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblUserMouseClicked(evt);
            }
        });
        scrUser.setViewportView(tblUser);

        btnAdd.setText("Tambah");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnEdit.setText("Ubah");
        btnEdit.addActionListener(this::btnEditActionPerformed);

        btnDelete.setText("Hapus");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        btnClear.setText("Bersihkan");
        btnClear.addActionListener(this::btnClearActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblTitle)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblName)
                    .addGap(8, 8, 8)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblUsername)
                    .addGap(8, 8, 8)
                    .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblPassword)
                    .addGap(8, 8, 8)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(lblInfo)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblRole)
                    .addGap(8, 8, 8)
                    .addComponent(cmbRole, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblStatus)
                    .addGap(8, 8, 8)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblPhone)
                    .addGap(8, 8, 8)
                    .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(scrUser, javax.swing.GroupLayout.PREFERRED_SIZE, 780, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(btnAdd)
                    .addGap(8, 8, 8)
                    .addComponent(btnEdit)
                    .addGap(8, 8, 8)
                    .addComponent(btnDelete)
                    .addGap(8, 8, 8)
                    .addComponent(btnClear)))
            .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addComponent(lblTitle)
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblName)
                .addComponent(txtName)
                .addComponent(lblUsername)
                .addComponent(txtUsername))
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblPassword)
                .addComponent(txtPassword))
            .addGap(8, 8, 8)
            .addComponent(lblInfo)
            .addGap(4, 4, 4)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblRole)
                .addComponent(cmbRole)
                .addComponent(lblStatus)
                .addComponent(cmbStatus)
                .addComponent(lblPhone)
                .addComponent(txtPhone))
            .addGap(8, 8, 8)
            .addComponent(scrUser, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnAdd)
                .addComponent(btnEdit)
                .addComponent(btnDelete)
                .addComponent(btnClear))
            .addGap(8, 8, 8)
            .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();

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
