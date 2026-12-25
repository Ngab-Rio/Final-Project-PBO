package pkgfinal.project;

import java.sql.SQLException;
import javax.swing.JOptionPane;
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
        lblTitle.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 16));

        categoryModel = new DefaultTableModel(new Object[]{"ID", "Nama Kategori", "Deskripsi"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblCategory.setModel(categoryModel);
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

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Kategori");

        lblTitle.setText("DATA KATEGORI");

        lblName.setText("Nama Kategori");

        lblDescription.setText("Deskripsi");

        txtDescription.setColumns(30);
        txtDescription.setLineWrap(true);
        txtDescription.setRows(3);
        txtDescription.setWrapStyleWord(true);
        scrDescription.setViewportView(txtDescription);

        tblCategory.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "ID", "Nama Kategori", "Deskripsi"
            }
        ));
        tblCategory.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCategoryMouseClicked(evt);
            }
        });
        scrCategory.setViewportView(tblCategory);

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
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblDescription)
                    .addGap(8, 8, 8)
                    .addComponent(scrDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(scrCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(txtName))
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblDescription)
                .addComponent(scrDescription))
            .addGap(8, 8, 8)
            .addComponent(scrCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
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
