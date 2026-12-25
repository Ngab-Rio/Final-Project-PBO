package pkgfinal.project;

import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import pkgfinal.project.dao.SupplierDao;
import pkgfinal.project.model.Supplier;

/**
 * Form kelola data nama supplier (tambah, ubah, hapus, lihat).
 */
public class FormSupplier extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormSupplier.class.getName());

    private final SupplierDao supplierDao = new SupplierDao();
    private DefaultTableModel supplierModel;

    public FormSupplier() {
        initComponents();
        setLocationRelativeTo(null);
        lblTitle.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 16));

        supplierModel = new DefaultTableModel(
                new Object[]{"ID", "Nama Supplier", "No. Telepon", "Email", "Alamat"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblSupplier.setModel(supplierModel);
        loadData();
    }

    private void loadData() {
        supplierModel.setRowCount(0);
        try {
            for (Supplier supplier : supplierDao.findAll()) {
                supplierModel.addRow(new Object[]{supplier.getIdSupplier(), supplier.getNama(), supplier.getNoTelepon(),
                    supplier.getEmail(), supplier.getAlamat()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data nama supplier: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        txtName.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtAddress.setText("");
        tblSupplier.clearSelection();
    }

    private int getSelectedId() {
        int row = tblSupplier.getSelectedRow();
        if (row == -1) {
            return -1;
        }
        return Integer.parseInt(supplierModel.getValueAt(row, 0).toString());
    }

    private Supplier readForm() {
        Supplier supplier = new Supplier();
        supplier.setNama(txtName.getText());
        supplier.setNoTelepon(txtPhone.getText());
        supplier.setEmail(txtEmail.getText());
        supplier.setAlamat(txtAddress.getText());
        return supplier;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblAddress = new javax.swing.JLabel();
        scrAddress = new javax.swing.JScrollPane();
        txtAddress = new javax.swing.JTextArea();
        scrSupplier = new javax.swing.JScrollPane();
        tblSupplier = new javax.swing.JTable();
        btnAdd = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Supplier");

        lblTitle.setText("DATA SUPPLIER");

        lblName.setText("Nama Supplier");

        lblPhone.setText("No. Telepon");

        lblEmail.setText("Email");

        lblAddress.setText("Alamat");

        txtAddress.setColumns(30);
        txtAddress.setLineWrap(true);
        txtAddress.setRows(2);
        txtAddress.setWrapStyleWord(true);
        scrAddress.setViewportView(txtAddress);

        tblSupplier.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "ID", "Nama Supplier", "No. Telepon", "Email", "Alamat"
            }
        ));
        tblSupplier.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSupplierMouseClicked(evt);
            }
        });
        scrSupplier.setViewportView(tblSupplier);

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
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblPhone)
                    .addGap(8, 8, 8)
                    .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblEmail)
                    .addGap(8, 8, 8)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblAddress)
                    .addGap(8, 8, 8)
                    .addComponent(scrAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(scrSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, 760, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(lblPhone)
                .addComponent(txtPhone))
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblEmail)
                .addComponent(txtEmail))
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblAddress)
                .addComponent(scrAddress))
            .addGap(8, 8, 8)
            .addComponent(scrSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    private void tblSupplierMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblSupplier.getSelectedRow();
        if (row == -1) {
            return;
        }
        txtName.setText(textValue(supplierModel.getValueAt(row, 1)));
        txtPhone.setText(textValue(supplierModel.getValueAt(row, 2)));
        txtEmail.setText(textValue(supplierModel.getValueAt(row, 3)));
        txtAddress.setText(textValue(supplierModel.getValueAt(row, 4)));
    }

    private String textValue(Object value) {
        return value == null ? "" : value.toString();
    }

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            supplierDao.insert(readForm());
            JOptionPane.showMessageDialog(this, "Data nama supplier berhasil ditambahkan.");
            loadData();
            clearForm();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menambah data nama supplier: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data nama supplier yang ingin diubah terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Supplier supplier = readForm();
            supplier.setIdSupplier(id);
            supplierDao.update(supplier);
            JOptionPane.showMessageDialog(this, "Data nama supplier berhasil diubah.");
            loadData();
            clearForm();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah data nama supplier: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data nama supplier yang ingin dihapus terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Hapus data nama supplier yang dipilih?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            supplierDao.delete(id);
            JOptionPane.showMessageDialog(this, "Data nama supplier berhasil dihapus.");
            loadData();
            clearForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data nama supplier: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {
        clearForm();
    }



    // Variables declaration - do not modify//GEN-BEGIN:variables

    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblName;
    private javax.swing.JTextField txtName;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JLabel lblAddress;
    private javax.swing.JScrollPane scrAddress;
    private javax.swing.JTextArea txtAddress;
    private javax.swing.JScrollPane scrSupplier;
    private javax.swing.JTable tblSupplier;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnClear;

    // End of variables declaration//GEN-END:variables
}
