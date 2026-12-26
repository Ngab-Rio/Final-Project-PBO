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

        supplierModel = new DefaultTableModel(
                new Object[]{"ID", "Nama Supplier", "No. Telepon", "Email", "Alamat"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblSupplier.setModel(supplierModel);
        Ui.setColumnWidths(tblSupplier, 50, 170, 120, 170, 210);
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

        Ui.install();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Supplier");
        setMinimumSize(new Dimension(980, 620));

        lblName.setText("Nama Supplier");
        lblPhone.setText("No. Telepon");
        lblEmail.setText("Email");
        lblAddress.setText("Alamat");
        Ui.field(txtName);
        Ui.field(txtPhone);
        Ui.field(txtEmail);
        Ui.styleArea(txtAddress, scrAddress);
        scrAddress.setPreferredSize(new Dimension(280, 86));

        tblSupplier.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[]{"ID", "Nama Supplier", "No. Telepon", "Email", "Alamat"}));
        tblSupplier.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSupplierMouseClicked(evt);
            }
        });
        scrSupplier.setViewportView(tblSupplier);
        Ui.styleTable(tblSupplier, scrSupplier);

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

        JPanel header = Ui.header(lblTitle, "Data Supplier",
                "Kelola data supplier untuk kebutuhan pengadaan produk.");

        Ui.RoundedPanel formCard = Ui.card();
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        JLabel formTitle = Ui.sectionTitle("Form Supplier");
        formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        formCard.add(formTitle);
        formCard.add(Box.createVerticalStrut(14));
        formCard.add(Ui.formField(lblName, txtName));
        formCard.add(Box.createVerticalStrut(12));
        formCard.add(Ui.formField(lblPhone, txtPhone));
        formCard.add(Box.createVerticalStrut(12));
        formCard.add(Ui.formField(lblEmail, txtEmail));
        formCard.add(Box.createVerticalStrut(12));
        formCard.add(Ui.formField(lblAddress, scrAddress));
        formCard.add(Box.createVerticalStrut(18));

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
        tableHeader.add(Ui.sectionTitle("Daftar Supplier"), BorderLayout.WEST);
        tableHeader.add(Ui.subtitle("Pilih baris untuk mengisi form."), BorderLayout.EAST);
        tableCard.add(tableHeader, BorderLayout.NORTH);
        tableCard.add(scrSupplier, BorderLayout.CENTER);

        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1;
        gbc.gridx = 0;
        gbc.weightx = 0.34;
        gbc.insets = new Insets(0, 0, 0, 14);
        content.add(formCard, gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.66;
        gbc.insets = new Insets(0, 0, 0, 0);
        content.add(tableCard, gbc);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(Ui.BG);
        root.setBorder(new EmptyBorder(20, 24, 20, 24));
        root.add(header, BorderLayout.NORTH);
        root.add(content, BorderLayout.CENTER);
        setContentPane(root);
        pack();
        setSize(new Dimension(1080, 680));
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
