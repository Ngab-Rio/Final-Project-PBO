package pkgfinal.project;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.sql.SQLException;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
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

        productModel = new DefaultTableModel(
                new Object[]{"ID", "Nama Produk", "Kategori", "Supplier", "Merek", "Harga", "Stok"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblProduct.setModel(productModel);
        Ui.rightAlign(tblProduct, 5, 6);
        Ui.setColumnWidths(tblProduct, 44, 170, 100, 100, 80, 90, 50);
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

        Ui.install();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Produk");
        setMinimumSize(new Dimension(1100, 680));

        lblCategory.setText("Kategori");
        lblSupplier.setText("Supplier");
        lblName.setText("Nama Produk");
        lblBrand.setText("Merek");
        lblPrice.setText("Harga (Rp)");
        lblStock.setText("Stok");
        lblDescription.setText("Deskripsi");
        lblSearch.setText("Cari Produk");

        cmbCategory.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {}));
        cmbSupplier.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {}));
        Ui.combo(cmbCategory);
        Ui.combo(cmbSupplier);

        Ui.field(txtName);
        Ui.field(txtBrand);
        Ui.field(txtPrice);
        Ui.field(txtStock);
        Ui.field(txtSearch);
        Ui.styleArea(txtDescription, scrDescription);
        scrDescription.setPreferredSize(new Dimension(280, 92));

        btnSearch.setText("Cari");
        Ui.secondary(btnSearch);
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        tblProduct.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[]{"ID", "Nama Produk", "Kategori", "Supplier", "Merek", "Harga", "Stok"}));
        tblProduct.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblProductMouseClicked(evt);
            }
        });
        scrProduct.setViewportView(tblProduct);
        Ui.styleTable(tblProduct, scrProduct);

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

        JPanel header = Ui.header(lblTitle, "Data Produk",
                "Kelola katalog produk, harga, stok, kategori, dan supplier.");

        // ---- Kartu form ----
        Ui.RoundedPanel formCard = Ui.card();
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        JLabel formTitle = Ui.sectionTitle("Form Produk");
        formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        formCard.add(formTitle);
        formCard.add(Box.createVerticalStrut(14));

        JPanel categorySupplierRow = Ui.twoColumns(
                Ui.formField(lblCategory, cmbCategory),
                Ui.formField(lblSupplier, cmbSupplier), 10);
        formCard.add(categorySupplierRow);
        formCard.add(Box.createVerticalStrut(12));

        JPanel nameBrandRow = Ui.twoColumns(
                Ui.formField(lblName, txtName),
                Ui.formField(lblBrand, txtBrand), 10);
        formCard.add(nameBrandRow);
        formCard.add(Box.createVerticalStrut(12));

        JPanel priceStockRow = Ui.twoColumns(
                Ui.formField(lblPrice, txtPrice),
                Ui.formField(lblStock, txtStock), 10);
        formCard.add(priceStockRow);
        formCard.add(Box.createVerticalStrut(12));

        formCard.add(Ui.formField(lblDescription, scrDescription));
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

        // ---- Kartu daftar produk ----
        Ui.RoundedPanel tableCard = Ui.card(new BorderLayout(0, 10));
        JPanel tableTop = new JPanel();
        tableTop.setOpaque(false);
        tableTop.setLayout(new BoxLayout(tableTop, BoxLayout.Y_AXIS));
        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setOpaque(false);
        tableHeader.add(Ui.sectionTitle("Daftar Produk"), BorderLayout.WEST);
        tableHeader.add(Ui.subtitle("Pilih baris untuk mengisi form."), BorderLayout.EAST);
        tableHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
        tableTop.add(tableHeader);
        tableTop.add(Box.createVerticalStrut(10));

        JPanel searchRow = new JPanel(new BorderLayout(8, 0));
        searchRow.setOpaque(false);
        searchRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        searchRow.add(Ui.formField(lblSearch, txtSearch), BorderLayout.CENTER);
        JPanel searchBtnWrap = new JPanel(new BorderLayout());
        searchBtnWrap.setOpaque(false);
        searchBtnWrap.setBorder(new EmptyBorder(18, 0, 0, 0));
        btnSearch.setPreferredSize(new Dimension(86, 36));
        searchBtnWrap.add(btnSearch, BorderLayout.CENTER);
        searchRow.add(searchBtnWrap, BorderLayout.EAST);
        tableTop.add(searchRow);
        tableCard.add(tableTop, BorderLayout.NORTH);
        tableCard.add(scrProduct, BorderLayout.CENTER);

        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1;
        gbc.gridx = 0;
        gbc.weightx = 0.36;
        gbc.insets = new Insets(0, 0, 0, 14);
        content.add(formCard, gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.64;
        gbc.insets = new Insets(0, 0, 0, 0);
        content.add(tableCard, gbc);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(Ui.BG);
        root.setBorder(new EmptyBorder(20, 24, 20, 24));
        root.add(header, BorderLayout.NORTH);
        root.add(content, BorderLayout.CENTER);
        setContentPane(root);
        pack();
        setSize(new Dimension(1240, 760));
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
