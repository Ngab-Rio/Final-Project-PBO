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
import pkgfinal.project.dao.PelangganDao;
import pkgfinal.project.model.Pelanggan;

/**
 * Form kelola data nama pelanggan (tambah, ubah, hapus, lihat).
 */
public class FormPelanggan extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormPelanggan.class.getName());

    private final PelangganDao customerDao = new PelangganDao();
    private DefaultTableModel customerModel;

    public FormPelanggan() {
        initComponents();
        setLocationRelativeTo(null);

        customerModel = new DefaultTableModel(
                new Object[]{"ID", "Nama Pelanggan", "No. Telepon", "Email", "Alamat"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblCustomer.setModel(customerModel);
        Ui.setColumnWidths(tblCustomer, 50, 170, 120, 170, 210);
        loadData();
    }

    private void loadData() {
        customerModel.setRowCount(0);
        try {
            for (Pelanggan customer : customerDao.findAll()) {
                customerModel.addRow(new Object[]{customer.getIdPelanggan(), customer.getNama(), customer.getNoTelepon(),
                    customer.getEmail(), customer.getAlamat()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data nama pelanggan: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        txtName.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtAddress.setText("");
        tblCustomer.clearSelection();
    }

    private int getSelectedId() {
        int row = tblCustomer.getSelectedRow();
        if (row == -1) {
            return -1;
        }
        return Integer.parseInt(customerModel.getValueAt(row, 0).toString());
    }

    private Pelanggan readForm() {
        Pelanggan customer = new Pelanggan();
        customer.setNama(txtName.getText());
        customer.setNoTelepon(txtPhone.getText());
        customer.setEmail(txtEmail.getText());
        customer.setAlamat(txtAddress.getText());
        return customer;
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
        scrCustomer = new javax.swing.JScrollPane();
        tblCustomer = new javax.swing.JTable();
        btnAdd = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();

        Ui.install();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Pelanggan");
        setMinimumSize(new Dimension(980, 620));

        lblName.setText("Nama Pelanggan");
        lblPhone.setText("No. Telepon");
        lblEmail.setText("Email");
        lblAddress.setText("Alamat");
        Ui.field(txtName);
        Ui.field(txtPhone);
        Ui.field(txtEmail);
        Ui.styleArea(txtAddress, scrAddress);
        scrAddress.setPreferredSize(new Dimension(280, 86));

        tblCustomer.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[]{"ID", "Nama Pelanggan", "No. Telepon", "Email", "Alamat"}));
        tblCustomer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCustomerMouseClicked(evt);
            }
        });
        scrCustomer.setViewportView(tblCustomer);
        Ui.styleTable(tblCustomer, scrCustomer);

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

        JPanel header = Ui.header(lblTitle, "Data Pelanggan",
                "Kelola data pelanggan yang dapat dikaitkan dengan transaksi penjualan.");

        Ui.RoundedPanel formCard = Ui.card();
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        JLabel formTitle = Ui.sectionTitle("Form Pelanggan");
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
        tableHeader.add(Ui.sectionTitle("Daftar Pelanggan"), BorderLayout.WEST);
        tableHeader.add(Ui.subtitle("Pilih baris untuk mengisi form."), BorderLayout.EAST);
        tableCard.add(tableHeader, BorderLayout.NORTH);
        tableCard.add(scrCustomer, BorderLayout.CENTER);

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

    private void tblCustomerMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblCustomer.getSelectedRow();
        if (row == -1) {
            return;
        }
        txtName.setText(textValue(customerModel.getValueAt(row, 1)));
        txtPhone.setText(textValue(customerModel.getValueAt(row, 2)));
        txtEmail.setText(textValue(customerModel.getValueAt(row, 3)));
        txtAddress.setText(textValue(customerModel.getValueAt(row, 4)));
    }

    private String textValue(Object value) {
        return value == null ? "" : value.toString();
    }

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            customerDao.insert(readForm());
            JOptionPane.showMessageDialog(this, "Data nama pelanggan berhasil ditambahkan.");
            loadData();
            clearForm();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menambah data nama pelanggan: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data nama pelanggan yang ingin diubah terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Pelanggan customer = readForm();
            customer.setIdPelanggan(id);
            customerDao.update(customer);
            JOptionPane.showMessageDialog(this, "Data nama pelanggan berhasil diubah.");
            loadData();
            clearForm();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah data nama pelanggan: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data nama pelanggan yang ingin dihapus terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Hapus data nama pelanggan yang dipilih?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            customerDao.delete(id);
            JOptionPane.showMessageDialog(this, "Data nama pelanggan berhasil dihapus.");
            loadData();
            clearForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data nama pelanggan: " + e.getMessage(),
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
    private javax.swing.JScrollPane scrCustomer;
    private javax.swing.JTable tblCustomer;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnClear;

    // End of variables declaration//GEN-END:variables
}
