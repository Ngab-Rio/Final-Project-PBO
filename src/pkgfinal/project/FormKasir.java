package pkgfinal.project;

import java.awt.Dimension;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;
import pkgfinal.project.dao.PelangganDao;
import pkgfinal.project.dao.PenjualanDao;
import pkgfinal.project.dao.ProdukDao;
import pkgfinal.project.model.DetailPenjualan;
import pkgfinal.project.model.ItemKeranjang;
import pkgfinal.project.model.Pelanggan;
import pkgfinal.project.model.Pengguna;
import pkgfinal.project.model.Penjualan;
import pkgfinal.project.model.Produk;

/**
 * Form kasir: memilih produk, mengatur jumlah di keranjang, lalu menyimpan
 * transaksi penjualan. Validasi stok sebenarnya tetap dilakukan di database
 * (stored procedure + transaksi) sehingga aman dari manipulasi tampilan.
 */
public class FormKasir extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormKasir.class.getName());

    private final ProdukDao productDao = new ProdukDao();
    private final PelangganDao customerDao = new PelangganDao();
    private final PenjualanDao saleDao = new PenjualanDao();
    private final List<Pelanggan> customerList = new ArrayList<>();
    private final List<Produk> productList = new ArrayList<>();
    private final List<ItemKeranjang> cart = new ArrayList<>();
    private DefaultTableModel productModel;
    private DefaultTableModel cartModel;
    private String lastTransactionType = "Eceran";
    private boolean updatingTransactionType = false;

    public FormKasir() {
        initComponents();
        setLocationRelativeTo(null);
        lblTitle.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 16));
        lblTotal.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 15));

        productModel = new DefaultTableModel(
                new Object[]{"ID", "Nama Produk", "Merek", "Harga", "Stok"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblProduct.setModel(productModel);

        cartModel = new DefaultTableModel(
                new Object[]{"ID Produk", "Nama Produk", "Harga", "Jumlah", "Subtotal"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblCart.setModel(cartModel);

        loadCustomers();
        loadProducts("");
        refreshCart();
    }

    private void loadCustomers() {
        cmbCustomer.removeAllItems();
        customerList.clear();
        cmbCustomer.addItem("Umum");
        try {
            customerList.addAll(customerDao.findAll());
            for (Pelanggan customer : customerList) {
                cmbCustomer.addItem(customer.getNama());
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data pelanggan: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadProducts(String keyword) {
        productModel.setRowCount(0);
        productList.clear();
        try {
            productList.addAll(productDao.search(keyword));
            for (Produk product : productList) {
                productModel.addRow(new Object[]{
                    product.getIdProduk(), product.getNamaProduk(), product.getMerek(), Util.formatRupiah(product.getHarga()), product.getStok()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data produk: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String getTransactionType() {
        Object selected = cmbTransactionType.getSelectedItem();
        return selected == null ? "Eceran" : selected.toString();
    }

    private String findProductBelowWholesaleMinimum() {
        for (ItemKeranjang item : cart) {
            if (item.getJumlah() < Util.MIN_WHOLESALE_QUANTITY) {
                return item.getNamaProduk();
            }
        }
        return null;
    }

    private void refreshCart() {
        String transactionType = getTransactionType();
        cartModel.setRowCount(0);
        BigDecimal total = BigDecimal.ZERO;
        for (ItemKeranjang item : cart) {
            BigDecimal unitPrice = Util.calculateUnitPrice(item.getHarga(), transactionType);
            BigDecimal subtotal = Util.calculateSubtotal(item.getHarga(), item.getJumlah(), transactionType);
            total = total.add(subtotal);
            cartModel.addRow(new Object[]{
                item.getIdProduk(), item.getNamaProduk(), Util.formatRupiah(unitPrice),
                item.getJumlah(), Util.formatRupiah(subtotal)
            });
        }
        String info = "Grosir".equals(transactionType) ? "Grosir (diskon 10%)" : transactionType;
        lblTotal.setText("Total (" + info + "): " + Util.formatRupiah(total));
    }

    private void showReceipt(int saleId) {
        try {
            Penjualan sale = saleDao.findById(saleId);
            if (sale == null) {
                return;
            }
            List<DetailPenjualan> details = saleDao.findDetails(saleId);
            JTextArea receiptArea = new JTextArea(Struk.build(sale, details));
            receiptArea.setEditable(false);
            receiptArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
            JScrollPane scrollPane = new JScrollPane(receiptArea);
            scrollPane.setPreferredSize(new Dimension(400, 420));
            JOptionPane.showMessageDialog(this, scrollPane, "Struk Penjualan #" + saleId,
                    JOptionPane.PLAIN_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat struk: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblCustomer = new javax.swing.JLabel();
        cmbCustomer = new javax.swing.JComboBox<>();
        lblTransactionType = new javax.swing.JLabel();
        cmbTransactionType = new javax.swing.JComboBox<>();
        lblPaymentMethod = new javax.swing.JLabel();
        cmbPaymentMethod = new javax.swing.JComboBox<>();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        scrProduct = new javax.swing.JScrollPane();
        tblProduct = new javax.swing.JTable();
        lblQuantity = new javax.swing.JLabel();
        txtQuantity = new javax.swing.JTextField();
        btnAddToCart = new javax.swing.JButton();
        btnRemoveItem = new javax.swing.JButton();
        scrCart = new javax.swing.JScrollPane();
        tblCart = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();
        btnSave = new javax.swing.JButton();
        btnClearCart = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Kasir - Transaksi Penjualan");

        lblTitle.setText("KASIR - TRANSAKSI PENJUALAN");

        lblCustomer.setText("Pelanggan");

        cmbCustomer.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Umum" }));

        lblTransactionType.setText("Jenis Transaksi");

        cmbTransactionType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Eceran", "Grosir" }));
        cmbTransactionType.addActionListener(this::cmbTransactionTypeActionPerformed);

        lblPaymentMethod.setText("Metode Pembayaran");

        cmbPaymentMethod.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tunai", "Transfer Bank", "QRIS", "Kartu Debit" }));

        lblSearch.setText("Cari Produk");

        btnSearch.setText("Cari");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        tblProduct.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "ID", "Nama Produk", "Merek", "Harga", "Stok"
            }
        ));
        scrProduct.setViewportView(tblProduct);

        lblQuantity.setText("Jumlah");

        txtQuantity.setText("1");

        btnAddToCart.setText("Tambah ke Keranjang");
        btnAddToCart.addActionListener(this::btnAddToCartActionPerformed);

        btnRemoveItem.setText("Hapus Item Terpilih");
        btnRemoveItem.addActionListener(this::btnRemoveItemActionPerformed);

        tblCart.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "ID Produk", "Nama Produk", "Harga", "Jumlah", "Subtotal"
            }
        ));
        scrCart.setViewportView(tblCart);

        lblTotal.setText("Total: Rp 0");

        btnSave.setText("Simpan Transaksi");
        btnSave.addActionListener(this::btnSaveActionPerformed);

        btnClearCart.setText("Kosongkan Keranjang");
        btnClearCart.addActionListener(this::btnClearCartActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblTitle)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblCustomer)
                    .addGap(8, 8, 8)
                    .addComponent(cmbCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblTransactionType)
                    .addGap(8, 8, 8)
                    .addComponent(cmbTransactionType, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblPaymentMethod)
                    .addGap(8, 8, 8)
                    .addComponent(cmbPaymentMethod, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblSearch)
                    .addGap(8, 8, 8)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnSearch))
                .addComponent(scrProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 820, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblQuantity)
                    .addGap(8, 8, 8)
                    .addComponent(txtQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnAddToCart)
                    .addGap(8, 8, 8)
                    .addComponent(btnRemoveItem))
                .addComponent(scrCart, javax.swing.GroupLayout.PREFERRED_SIZE, 820, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblTotal)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(btnSave)
                    .addGap(8, 8, 8)
                    .addComponent(btnClearCart)))
            .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addComponent(lblTitle)
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblCustomer)
                .addComponent(cmbCustomer)
                .addComponent(lblTransactionType)
                .addComponent(cmbTransactionType)
                .addComponent(lblPaymentMethod)
                .addComponent(cmbPaymentMethod))
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblSearch)
                .addComponent(txtSearch)
                .addComponent(btnSearch))
            .addGap(8, 8, 8)
            .addComponent(scrProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblQuantity)
                .addComponent(txtQuantity)
                .addComponent(btnAddToCart)
                .addComponent(btnRemoveItem))
            .addGap(8, 8, 8)
            .addComponent(scrCart, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(10, 10, 10)
            .addComponent(lblTotal)
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnSave)
                .addComponent(btnClearCart))
            .addGap(8, 8, 8)
            .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();

    }// </editor-fold>//GEN-END:initComponents

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        loadProducts(txtSearch.getText());
        tblProduct.clearSelection();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void cmbTransactionTypeActionPerformed(java.awt.event.ActionEvent evt) {
        if (updatingTransactionType) {
            return;
        }
        String selected = getTransactionType();
        if ("Grosir".equals(selected)) {
            String belowMinimum = findProductBelowWholesaleMinimum();
            if (belowMinimum != null) {
                updatingTransactionType = true;
                try {
                    cmbTransactionType.setSelectedItem(lastTransactionType);
                } finally {
                    updatingTransactionType = false;
                }
                JOptionPane.showMessageDialog(this,
                        "Minimal pembelian grosir adalah " + Util.MIN_WHOLESALE_QUANTITY
                        + " pcs per produk. Ubah jumlah " + belowMinimum + " terlebih dahulu.",
                        "Validasi", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        lastTransactionType = selected;
        refreshCart();
    }//GEN-LAST:event_cmbTransactionTypeActionPerformed

    private void btnAddToCartActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblProduct.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih produk pada tabel terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int quantity;
        try {
            quantity = Integer.parseInt(txtQuantity.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Jumlah harus berupa angka bulat.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (quantity <= 0) {
            JOptionPane.showMessageDialog(this, "Jumlah harus lebih dari 0.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int modelRow = tblProduct.convertRowIndexToModel(row);
        Produk product = productList.get(modelRow);

        ItemKeranjang existingItem = null;
        int quantityInCart = 0;
        for (ItemKeranjang item : cart) {
            if (item.getIdProduk() == product.getIdProduk()) {
                existingItem = item;
                quantityInCart = item.getJumlah();
                break;
            }
        }
        if ("Grosir".equals(getTransactionType())
                && quantityInCart + quantity < Util.MIN_WHOLESALE_QUANTITY) {
            JOptionPane.showMessageDialog(this,
                    "Minimal pembelian grosir adalah " + Util.MIN_WHOLESALE_QUANTITY + " pcs per produk.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (quantityInCart + quantity > product.getStok()) {
            JOptionPane.showMessageDialog(this,
                    "Stok tidak mencukupi. Stok tersedia: " + product.getStok()
                    + ", sudah di keranjang: " + quantityInCart,
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (existingItem == null) {
            cart.add(new ItemKeranjang(product.getIdProduk(), product.getNamaProduk(),
                    product.getHarga(), quantity));
        } else {
            existingItem.tambahJumlah(quantity);
        }
        refreshCart();
        txtQuantity.setText("1");
    }//GEN-LAST:event_btnAddToCartActionPerformed

    private void btnRemoveItemActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblCart.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih item di keranjang yang ingin dihapus.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int modelRow = tblCart.convertRowIndexToModel(row);
        cart.remove(modelRow);
        refreshCart();
    }//GEN-LAST:event_btnRemoveItemActionPerformed

    private void btnClearCartActionPerformed(java.awt.event.ActionEvent evt) {
        if (cart.isEmpty()) {
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Kosongkan keranjang?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            cart.clear();
            refreshCart();
            txtQuantity.setText("1");
        }
    }//GEN-LAST:event_btnClearCartActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keranjang masih kosong. Tambahkan produk terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Pengguna user = Session.getCurrentUser();
        if (user == null) {
            JOptionPane.showMessageDialog(this, "Sesi login tidak ditemukan. Silakan login ulang.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String transactionType = getTransactionType();
        if ("Grosir".equals(transactionType)) {
            String belowMinimum = findProductBelowWholesaleMinimum();
            if (belowMinimum != null) {
                JOptionPane.showMessageDialog(this,
                        "Minimal pembelian grosir adalah " + Util.MIN_WHOLESALE_QUANTITY
                        + " pcs per produk. Ubah jumlah " + belowMinimum + " terlebih dahulu.",
                        "Validasi", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        BigDecimal total = BigDecimal.ZERO;
        for (ItemKeranjang item : cart) {
            total = total.add(Util.calculateSubtotal(item.getHarga(), item.getJumlah(), transactionType));
        }
        int confirmation = JOptionPane.showConfirmDialog(this,
                "Simpan transaksi " + transactionType + " dengan total " + Util.formatRupiah(total) + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        Integer customerId = null;
        int customerIndex = cmbCustomer.getSelectedIndex();
        if (customerIndex > 0 && customerIndex - 1 < customerList.size()) {
            customerId = customerList.get(customerIndex - 1).getIdPelanggan();
        }
        String paymentMethod = (String) cmbPaymentMethod.getSelectedItem();

        try {
            int saleId = saleDao.createSale(
                    customerId, user.getIdPengguna(), transactionType, paymentMethod, cart);
            JOptionPane.showMessageDialog(this,
                    "Transaksi berhasil disimpan dengan nomor " + saleId + ".",
                    "Sukses", JOptionPane.INFORMATION_MESSAGE);
            cart.clear();
            refreshCart();
            loadProducts(txtSearch.getText());
            showReceipt(saleId);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Transaksi gagal disimpan: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSaveActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables

    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblCustomer;
    private javax.swing.JComboBox<String> cmbCustomer;
    private javax.swing.JLabel lblTransactionType;
    private javax.swing.JComboBox<String> cmbTransactionType;
    private javax.swing.JLabel lblPaymentMethod;
    private javax.swing.JComboBox<String> cmbPaymentMethod;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JButton btnSearch;
    private javax.swing.JScrollPane scrProduct;
    private javax.swing.JTable tblProduct;
    private javax.swing.JLabel lblQuantity;
    private javax.swing.JTextField txtQuantity;
    private javax.swing.JButton btnAddToCart;
    private javax.swing.JButton btnRemoveItem;
    private javax.swing.JScrollPane scrCart;
    private javax.swing.JTable tblCart;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnClearCart;

    // End of variables declaration//GEN-END:variables
}
