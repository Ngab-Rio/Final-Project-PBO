package pkgfinal.project;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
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

        productModel = new DefaultTableModel(
                new Object[]{"ID", "Nama Produk", "Merek", "Harga", "Stok"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblProduct.setModel(productModel);

        cartModel = new DefaultTableModel(
                new Object[]{"ID", "Nama Produk", "Harga", "Jumlah", "Subtotal"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblCart.setModel(cartModel);
        Ui.rightAlign(tblProduct, 3, 4);
        Ui.rightAlign(tblCart, 2, 3, 4);
        Ui.setColumnWidths(tblProduct, 48, 220, 110, 110, 60);
        Ui.setColumnWidths(tblCart, 40, 130, 74, 64, 92);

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

        Ui.install();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Kasir - Transaksi Penjualan");
        setMinimumSize(new Dimension(1120, 720));

        lblCustomer.setText("Pelanggan");
        lblTransactionType.setText("Jenis Transaksi");
        lblPaymentMethod.setText("Metode Pembayaran");
        lblSearch.setText("Cari Produk");
        lblQuantity.setText("Jumlah");
        lblTotal.setFont(Ui.FONT_STAT);
        lblTotal.setForeground(Ui.INK);

        cmbCustomer.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Umum" }));
        cmbTransactionType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Eceran", "Grosir" }));
        cmbTransactionType.addActionListener(this::cmbTransactionTypeActionPerformed);
        cmbPaymentMethod.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tunai", "Transfer Bank", "QRIS", "Kartu Debit" }));
        Ui.combo(cmbCustomer);
        Ui.combo(cmbTransactionType);
        Ui.combo(cmbPaymentMethod);

        Ui.field(txtSearch);
        Ui.field(txtQuantity);
        txtQuantity.setText("1");
        txtQuantity.setPreferredSize(new Dimension(72, 36));
        txtQuantity.setMaximumSize(new Dimension(72, 36));
        txtQuantity.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        btnSearch.setText("Cari");
        Ui.secondary(btnSearch);
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        btnAddToCart.setText("Tambah ke Keranjang");
        Ui.primary(btnAddToCart);
        btnAddToCart.addActionListener(this::btnAddToCartActionPerformed);
        btnRemoveItem.setText("Hapus Item Terpilih");
        Ui.danger(btnRemoveItem);
        btnRemoveItem.addActionListener(this::btnRemoveItemActionPerformed);
        btnSave.setText("Simpan Transaksi");
        Ui.primary(btnSave);
        btnSave.addActionListener(this::btnSaveActionPerformed);
        btnClearCart.setText("Kosongkan Keranjang");
        Ui.secondary(btnClearCart);
        btnClearCart.addActionListener(this::btnClearCartActionPerformed);

        tblProduct.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[]{"ID", "Nama Produk", "Merek", "Harga", "Stok"}));
        scrProduct.setViewportView(tblProduct);
        Ui.styleTable(tblProduct, scrProduct);
        scrProduct.setPreferredSize(new Dimension(620, 430));

        tblCart.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[]{"ID", "Nama Produk", "Harga", "Jumlah", "Subtotal"}));
        scrCart.setViewportView(tblCart);
        Ui.styleTable(tblCart, scrCart);
        scrCart.setPreferredSize(new Dimension(430, 260));

        // ---- Header halaman ----
        JPanel header = Ui.header(lblTitle, "Kasir",
                "Pilih produk, atur jumlah di keranjang, lalu simpan transaksi penjualan.");

        // ---- Kartu katalog produk (kiri) ----
        Ui.RoundedPanel productCard = Ui.card(new BorderLayout(0, 12));
        JPanel searchRow = new JPanel(new BorderLayout(8, 0));
        searchRow.setOpaque(false);
        JPanel searchField = Ui.formField(lblSearch, txtSearch);
        searchRow.add(searchField, BorderLayout.CENTER);
        JPanel searchBtnWrap = new JPanel(new BorderLayout());
        searchBtnWrap.setOpaque(false);
        searchBtnWrap.setBorder(new EmptyBorder(18, 0, 0, 0));
        btnSearch.setPreferredSize(new Dimension(86, 36));
        searchBtnWrap.add(btnSearch, BorderLayout.CENTER);
        searchRow.add(searchBtnWrap, BorderLayout.EAST);
        productCard.add(searchRow, BorderLayout.NORTH);
        productCard.add(scrProduct, BorderLayout.CENTER);

        JPanel productFooter = new JPanel(new BorderLayout(8, 0));
        productFooter.setOpaque(false);
        JPanel qtyWrap = new JPanel(new BorderLayout(8, 0));
        qtyWrap.setOpaque(false);
        JPanel qtyField = Ui.formField(lblQuantity, txtQuantity);
        qtyField.setPreferredSize(new Dimension(140, 60));
        qtyWrap.add(qtyField, BorderLayout.WEST);
        JPanel productButtons = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
        productButtons.setOpaque(false);
        productButtons.setBorder(new EmptyBorder(20, 0, 0, 0));
        productButtons.add(btnAddToCart);
        productButtons.add(btnRemoveItem);
        qtyWrap.add(productButtons, BorderLayout.CENTER);
        productFooter.add(qtyWrap, BorderLayout.CENTER);
        productCard.add(productFooter, BorderLayout.SOUTH);

        // ---- Kartu keranjang & pembayaran (kanan) ----
        Ui.RoundedPanel cartCard = Ui.card(new BorderLayout(0, 12));

        JPanel transactionFields = new JPanel();
        transactionFields.setOpaque(false);
        transactionFields.setLayout(new BoxLayout(transactionFields, BoxLayout.Y_AXIS));
        JPanel customerField = Ui.formField(lblCustomer, cmbCustomer);
        customerField.setAlignmentX(Component.LEFT_ALIGNMENT);
        transactionFields.add(customerField);
        transactionFields.add(Box.createVerticalStrut(10));
        JPanel typeField = Ui.formField(lblTransactionType, cmbTransactionType);
        JPanel paymentField = Ui.formField(lblPaymentMethod, cmbPaymentMethod);
        JPanel typePaymentRow = Ui.twoColumns(typeField, paymentField, 8);
        typePaymentRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        transactionFields.add(typePaymentRow);
        cartCard.add(transactionFields, BorderLayout.NORTH);

        JPanel cartCenter = new JPanel(new BorderLayout(0, 8));
        cartCenter.setOpaque(false);
        cartCenter.add(Ui.sectionTitle("Keranjang"), BorderLayout.NORTH);
        cartCenter.add(scrCart, BorderLayout.CENTER);
        cartCard.add(cartCenter, BorderLayout.CENTER);

        JPanel cartFooter = new JPanel();
        cartFooter.setOpaque(false);
        cartFooter.setLayout(new BoxLayout(cartFooter, BoxLayout.Y_AXIS));
        lblTotal.setAlignmentX(Component.LEFT_ALIGNMENT);
        cartFooter.add(lblTotal);
        cartFooter.add(Box.createVerticalStrut(12));
        btnSave.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnSave.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btnSave.setPreferredSize(new Dimension(200, 40));
        cartFooter.add(btnSave);
        cartFooter.add(Box.createVerticalStrut(8));
        btnClearCart.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnClearCart.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        btnClearCart.setPreferredSize(new Dimension(200, 38));
        cartFooter.add(btnClearCart);
        cartCard.add(cartFooter, BorderLayout.SOUTH);

        // ---- Susunan utama ----
        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1;
        gbc.gridx = 0;
        gbc.weightx = 0.60;
        gbc.insets = new Insets(0, 0, 0, 16);
        center.add(productCard, gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.40;
        gbc.insets = new Insets(0, 0, 0, 0);
        center.add(cartCard, gbc);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(Ui.BG);
        root.setBorder(new EmptyBorder(20, 24, 20, 24));
        root.add(header, BorderLayout.NORTH);
        root.add(center, BorderLayout.CENTER);
        setContentPane(root);
        pack();
        setSize(new Dimension(1220, 780));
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
