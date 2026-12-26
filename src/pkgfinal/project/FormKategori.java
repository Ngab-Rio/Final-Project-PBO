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
import pkgfinal.project.dao.KategoriDao;
import pkgfinal.project.model.Kategori;

/**
 * Form kelola data kategori produk (tambah, ubah, hapus, lihat).
 */
public class FormKategori extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormKategori.class.getName());

    private final KategoriDao categoryDao = new KategoriDao();
    private DefaultTableModel categoryModel;

    public FormKategori() {
        initComponents();
        setLocationRelativeTo(null);

        categoryModel = new DefaultTableModel(new Object[]{"ID", "Nama Kategori", "Deskripsi"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblCategory.setModel(categoryModel);
        Ui.setColumnWidths(tblCategory, 60, 200, 340);
        loadData();
    }

    private void loadData() {
        categoryModel.setRowCount(0);
        try {
            for (Kategori category : categoryDao.findAll()) {
                categoryModel.addRow(new Object[]{category.getIdKategori(), category.getNamaKategori(), category.getDeskripsi()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data kategori: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        txtName.setText("");
        txtDescription.setText("");
        tblCategory.clearSelection();
    }

    private int getSelectedId() {
        int row = tblCategory.getSelectedRow();
        if (row == -1) {
            return -1;
        }
        return Integer.parseInt(categoryModel.getValueAt(row, 0).toString());
    }

    private Kategori readForm() {
        Kategori category = new Kategori();
        category.setNamaKategori(txtName.getText());
        category.setDeskripsi(txtDescription.getText());
        return category;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblDescription = new javax.swing.JLabel();
        scrDescription = new javax.swing.JScrollPane();
        txtDescription = new javax.swing.JTextArea();
        scrCategory = new javax.swing.JScrollPane();
        tblCategory = new javax.swing.JTable();
        btnAdd = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();

        Ui.install();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Kategori");
        setMinimumSize(new Dimension(920, 600));

        lblName.setText("Nama Kategori");
        lblDescription.setText("Deskripsi");
        Ui.field(txtName);
        Ui.styleArea(txtDescription, scrDescription);
        scrDescription.setPreferredSize(new Dimension(280, 96));

        tblCategory.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[]{"ID", "Nama Kategori", "Deskripsi"}));
        tblCategory.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCategoryMouseClicked(evt);
            }
        });
        scrCategory.setViewportView(tblCategory);
        Ui.styleTable(tblCategory, scrCategory);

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

        JPanel header = Ui.header(lblTitle, "Data Kategori",
                "Kelola kategori produk untuk pengelompokan katalog.");

        // ---- Kartu form ----
        Ui.RoundedPanel formCard = Ui.card();
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        JLabel formTitle = Ui.sectionTitle("Form Kategori");
        formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        formCard.add(formTitle);
        formCard.add(Box.createVerticalStrut(14));
        JPanel nameField = Ui.formField(lblName, txtName);
        formCard.add(nameField);
        formCard.add(Box.createVerticalStrut(12));
        JPanel descField = Ui.formField(lblDescription, scrDescription);
        formCard.add(descField);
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

        // ---- Kartu tabel ----
        Ui.RoundedPanel tableCard = Ui.card(new BorderLayout(0, 10));
        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setOpaque(false);
        tableHeader.add(Ui.sectionTitle("Daftar Kategori"), BorderLayout.WEST);
        tableHeader.add(Ui.subtitle("Pilih baris untuk mengisi form."), BorderLayout.EAST);
        tableCard.add(tableHeader, BorderLayout.NORTH);
        tableCard.add(scrCategory, BorderLayout.CENTER);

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
        setSize(new Dimension(1000, 640));
    }// </editor-fold>//GEN-END:initComponents

    private void tblCategoryMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblCategory.getSelectedRow();
        if (row == -1) {
            return;
        }
        txtName.setText(String.valueOf(categoryModel.getValueAt(row, 1)));
        Object description = categoryModel.getValueAt(row, 2);
        txtDescription.setText(description == null ? "" : description.toString());
    }//GEN-LAST:event_tblCategoryMouseClicked

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            categoryDao.insert(readForm());
            JOptionPane.showMessageDialog(this, "Kategori berhasil ditambahkan.");
            loadData();
            clearForm();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menambah kategori: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data kategori yang ingin diubah terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Kategori category = readForm();
            category.setIdKategori(id);
            categoryDao.update(category);
            JOptionPane.showMessageDialog(this, "Kategori berhasil diubah.");
            loadData();
            clearForm();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah kategori: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data kategori yang ingin dihapus terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Hapus kategori yang dipilih?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            categoryDao.delete(id);
            JOptionPane.showMessageDialog(this, "Kategori berhasil dihapus.");
            loadData();
            clearForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus kategori: " + e.getMessage(),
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
    private javax.swing.JLabel lblDescription;
    private javax.swing.JScrollPane scrDescription;
    private javax.swing.JTextArea txtDescription;
    private javax.swing.JScrollPane scrCategory;
    private javax.swing.JTable tblCategory;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnClear;

    // End of variables declaration//GEN-END:variables
}
