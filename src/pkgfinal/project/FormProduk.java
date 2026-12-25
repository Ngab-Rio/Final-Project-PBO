package pkgfinal.project;

import java.math.BigDecimal;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import pkgfinal.project.dao.KategoriDao;
import pkgfinal.project.dao.ProdukDao;
import pkgfinal.project.dao.SupplierDao;
import pkgfinal.project.model.Kategori;
import pkgfinal.project.model.Produk;
import pkgfinal.project.model.Supplier;

/**
 * Form kelola data produk. Kategori dan supplier dipilih dari data master
 * yang tersedia di database.
 */
public class FormProduk extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormProduk.class.getName());

    private final ProdukDao productDao = new ProdukDao();
    private final KategoriDao categoryDao = new KategoriDao();
    private final SupplierDao supplierDao = new SupplierDao();
    private DefaultTableModel productModel;

    public FormProduk() {
        initComponents();
        setLocationRelativeTo(null);
        lblTitle.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 16));

        productModel = new DefaultTableModel(
                new Object[]{"ID", "Nama Produk", "Kategori", "Supplier", "Merek", "Harga", "Stok"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblProduct.setModel(productModel);
        loadCombos();
        loadData("");
    }

    private void loadCombos() {
        try {
            cmbCategory.removeAllItems();
            for (Kategori category : categoryDao.findAll()) {
                cmbCategory.addItem(category);
            }
            cmbSupplier.removeAllItems();
            for (Supplier supplier : supplierDao.findAll()) {
                cmbSupplier.addItem(supplier);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data kategori/supplier: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadData(String keyword) {
        productModel.setRowCount(0);
        try {
            for (Produk product : productDao.search(keyword)) {
                productModel.addRow(new Object[]{
                    product.getIdProduk(), product.getNamaProduk(), product.getNamaKategori(), product.getNamaSupplier(),
                    product.getMerek(), Util.formatRupiah(product.getHarga()), product.getStok()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data produk: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        txtName.setText("");
        txtBrand.setText("");
        txtPrice.setText("");
        txtStock.setText("");
        txtDescription.setText("");
        txtSearch.setText("");
        if (cmbCategory.getItemCount() > 0) {
            cmbCategory.setSelectedIndex(0);
        }
        if (cmbSupplier.getItemCount() > 0) {
            cmbSupplier.setSelectedIndex(0);
        }
        tblProduct.clearSelection();
    }

    private int getSelectedId() {
        int row = tblProduct.getSelectedRow();
        if (row == -1) {
            return -1;
        }
        return Integer.parseInt(productModel.getValueAt(row, 0).toString());
    }

    private void selectCategory(int categoryId) {
        for (int index = 0; index < cmbCategory.getItemCount(); index++) {
            Kategori category = (Kategori) cmbCategory.getItemAt(index);
            if (category.getIdKategori() == categoryId) {
                cmbCategory.setSelectedIndex(index);
                return;
            }
        }
    }

    private void selectSupplier(int idSupplier) {
        for (int index = 0; index < cmbSupplier.getItemCount(); index++) {
            Supplier supplier = (Supplier) cmbSupplier.getItemAt(index);
            if (supplier.getIdSupplier() == idSupplier) {
                cmbSupplier.setSelectedIndex(index);
                return;
            }
        }
    }

    private void fillForm(Produk product) {
        txtName.setText(product.getNamaProduk());
        txtBrand.setText(product.getMerek() == null ? "" : product.getMerek());
        txtPrice.setText(product.getHarga().toPlainString());
        txtStock.setText(String.valueOf(product.getStok()));
        txtDescription.setText(product.getDeskripsi() == null ? "" : product.getDeskripsi());
        selectCategory(product.getIdKategori());
        selectSupplier(product.getIdSupplier());
    }

    /**
     * Membaca input form. Mengembalikan null (setelah menampilkan pesan) jika
     * input tidak valid.
     */
    private Produk readForm() {
        BigDecimal price;
        int stock;
        try {
            price = Util.parseMoney(txtPrice.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga harus berupa angka tanpa titik/koma, contoh: 85000",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        try {
            stock = Integer.parseInt(txtStock.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Stok harus berupa angka bulat.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Kategori category = (Kategori) cmbCategory.getSelectedItem();
        Supplier supplier = (Supplier) cmbSupplier.getSelectedItem();
        if (category == null || supplier == null) {
            JOptionPane.showMessageDialog(this, "Kategori dan supplier wajib dipilih.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Produk product = new Produk();
        product.setIdKategori(category.getIdKategori());
        product.setIdSupplier(supplier.getIdSupplier());
        product.setNamaProduk(txtName.getText());
        product.setMerek(txtBrand.getText());
        product.setHarga(price);
        product.setStok(stock);
        product.setDeskripsi(txtDescription.getText());
        return product;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblCategory = new javax.swing.JLabel();
        cmbCategory = new javax.swing.JComboBox();
        lblSupplier = new javax.swing.JLabel();
        cmbSupplier = new javax.swing.JComboBox();
        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblBrand = new javax.swing.JLabel();
        txtBrand = new javax.swing.JTextField();
        lblPrice = new javax.swing.JLabel();
        txtPrice = new javax.swing.JTextField();
        lblStock = new javax.swing.JLabel();
        txtStock = new javax.swing.JTextField();
        lblDescription = new javax.swing.JLabel();
        scrDescription = new javax.swing.JScrollPane();
        txtDescription = new javax.swing.JTextArea();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        scrProduct = new javax.swing.JScrollPane();
        tblProduct = new javax.swing.JTable();
        btnAdd = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Produk");

        lblTitle.setText("DATA PRODUK");

        lblCategory.setText("Kategori");

        cmbCategory.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

        lblSupplier.setText("Supplier");

        cmbSupplier.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

        lblName.setText("Nama Produk");

        lblBrand.setText("Merek");

        lblPrice.setText("Harga (Rp)");

        lblStock.setText("Stok");

        lblDescription.setText("Deskripsi");

        txtDescription.setColumns(30);
        txtDescription.setLineWrap(true);
        txtDescription.setRows(2);
        txtDescription.setWrapStyleWord(true);
        scrDescription.setViewportView(txtDescription);

        lblSearch.setText("Cari Produk");

        btnSearch.setText("Cari");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        tblProduct.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "ID", "Nama Produk", "Kategori", "Supplier", "Merek", "Harga", "Stok"
            }
        ));
        tblProduct.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblProductMouseClicked(evt);
            }
        });
        scrProduct.setViewportView(tblProduct);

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
                    .addComponent(lblCategory)
                    .addGap(8, 8, 8)
                    .addComponent(cmbCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblSupplier)
                    .addGap(8, 8, 8)
                    .addComponent(cmbSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblName)
                    .addGap(8, 8, 8)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblBrand)
                    .addGap(8, 8, 8)
                    .addComponent(txtBrand, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblPrice)
                    .addGap(8, 8, 8)
                    .addComponent(txtPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblStock)
                    .addGap(8, 8, 8)
                    .addComponent(txtStock, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblDescription)
                    .addGap(8, 8, 8)
                    .addComponent(scrDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblSearch)
                    .addGap(8, 8, 8)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnSearch))
                .addComponent(scrProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(lblCategory)
                .addComponent(cmbCategory)
                .addComponent(lblSupplier)
                .addComponent(cmbSupplier))
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblName)
                .addComponent(txtName)
                .addComponent(lblBrand)
                .addComponent(txtBrand))
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblPrice)
                .addComponent(txtPrice)
                .addComponent(lblStock)
                .addComponent(txtStock))
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblDescription)
                .addComponent(scrDescription))
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblSearch)
                .addComponent(txtSearch)
                .addComponent(btnSearch))
            .addGap(8, 8, 8)
            .addComponent(scrProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    private void tblProductMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblProduct.getSelectedRow();
        if (row == -1) {
            return;
        }
        int id = Integer.parseInt(productModel.getValueAt(row, 0).toString());
        try {
            Produk product = productDao.findById(id);
            if (product != null) {
                fillForm(product);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil data produk: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_tblProductMouseClicked

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        loadData(txtSearch.getText());
        tblProduct.clearSelection();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {
        Produk product = readForm();
        if (product == null) {
            return;
        }
        try {
            productDao.insert(product);
            JOptionPane.showMessageDialog(this, "Produk berhasil ditambahkan.");
            loadData("");
            clearForm();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menambah produk: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data produk yang ingin diubah terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Produk product = readForm();
        if (product == null) {
            return;
        }
        product.setIdProduk(id);
        try {
            productDao.update(product);
            JOptionPane.showMessageDialog(this, "Produk berhasil diubah.");
            loadData("");
            clearForm();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah produk: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data produk yang ingin dihapus terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Hapus produk yang dipilih?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            productDao.delete(id);
            JOptionPane.showMessageDialog(this, "Produk berhasil dihapus.");
            loadData("");
            clearForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus produk: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {
        clearForm();
        loadData("");
    }//GEN-LAST:event_btnClearActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables

    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblCategory;
    private javax.swing.JComboBox cmbCategory;
    private javax.swing.JLabel lblSupplier;
    private javax.swing.JComboBox cmbSupplier;
    private javax.swing.JLabel lblName;
    private javax.swing.JTextField txtName;
    private javax.swing.JLabel lblBrand;
    private javax.swing.JTextField txtBrand;
    private javax.swing.JLabel lblPrice;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JLabel lblStock;
    private javax.swing.JTextField txtStock;
    private javax.swing.JLabel lblDescription;
    private javax.swing.JScrollPane scrDescription;
    private javax.swing.JTextArea txtDescription;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JButton btnSearch;
    private javax.swing.JScrollPane scrProduct;
    private javax.swing.JTable tblProduct;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnClear;

    // End of variables declaration//GEN-END:variables
}
