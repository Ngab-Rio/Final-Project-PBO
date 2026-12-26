package pkgfinal.project;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import pkgfinal.project.dao.PenjualanDao;
import pkgfinal.project.model.DetailPenjualan;
import pkgfinal.project.model.Penjualan;

/**
 * Form riwayat transaksi penjualan: filter status & tanggal, lihat detail,
 * menandai transaksi selesai, dan membatalkan transaksi (khusus Admin).
 */
public class FormPenjualan extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormPenjualan.class.getName());

    private final PenjualanDao saleDao = new PenjualanDao();
    private final List<Penjualan> saleList = new ArrayList<>();
    private DefaultTableModel saleModel;
    private DefaultTableModel detailModel;

    public FormPenjualan() {
        initComponents();
        setLocationRelativeTo(null);

        saleModel = new DefaultTableModel(
                new Object[]{"ID", "Tanggal", "Pelanggan", "Jenis", "Kasir", "Metode", "Total", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblSale.setModel(saleModel);
        Ui.rightAlign(tblSale, 0, 6);
        Ui.setColumnWidths(tblSale, 52, 150, 150, 80, 110, 110, 110, 90);

        detailModel = new DefaultTableModel(
                new Object[]{"ID Produk", "Nama Produk", "Jumlah", "Harga Satuan", "Subtotal"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblDetail.setModel(detailModel);
        Ui.rightAlign(tblDetail, 0, 2, 3, 4);
        Ui.setColumnWidths(tblDetail, 80, 300, 80, 140, 140);

        LocalDate today = LocalDate.now();
        txtFrom.setText(today.withDayOfMonth(1).toString());
        txtTo.setText(today.toString());
        loadData();
    }

    private void loadData() {
        LocalDate fromDate;
        LocalDate toDate;
        try {
            fromDate = Util.parseDate(txtFrom.getText());
            toDate = Util.parseDate(txtTo.getText());
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Format tanggal harus yyyy-MM-dd (contoh: 2026-12-01).",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (fromDate.isAfter(toDate)) {
            JOptionPane.showMessageDialog(this, "Tanggal 'Dari' tidak boleh setelah tanggal 'Sampai'.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String status = (String) cmbStatus.getSelectedItem();
        try {
            saleList.clear();
            saleList.addAll(saleDao.findAll(status, fromDate, toDate));
            saleModel.setRowCount(0);
            for (Penjualan sale : saleList) {
                saleModel.addRow(new Object[]{
                    sale.getIdPenjualan(), Util.formatDateTime(sale.getTanggalPenjualan()),
                    sale.getNamaPelanggan() == null ? "Umum" : sale.getNamaPelanggan(),
                    sale.getJenisTransaksi(), sale.getNamaPengguna(), sale.getMetodePembayaran(),
                    Util.formatRupiah(sale.getTotalHarga()), sale.getStatusPenjualan()
                });
            }
            detailModel.setRowCount(0);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data penjualan: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private int getSelectedId() {
        int row = tblSale.getSelectedRow();
        if (row == -1) {
            return -1;
        }
        return Integer.parseInt(saleModel.getValueAt(row, 0).toString());
    }

    private String getSelectedStatus() {
        int row = tblSale.getSelectedRow();
        return String.valueOf(saleModel.getValueAt(row, 7));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        lblFrom = new javax.swing.JLabel();
        txtFrom = new javax.swing.JTextField();
        lblTo = new javax.swing.JLabel();
        txtTo = new javax.swing.JTextField();
        btnShow = new javax.swing.JButton();
        lblFormat = new javax.swing.JLabel();
        scrSale = new javax.swing.JScrollPane();
        tblSale = new javax.swing.JTable();
        lblDetail = new javax.swing.JLabel();
        scrDetail = new javax.swing.JScrollPane();
        tblDetail = new javax.swing.JTable();
        btnComplete = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();

        Ui.install();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Penjualan");
        setMinimumSize(new Dimension(1080, 720));

        lblStatus.setText("Status");
        lblFrom.setText("Dari");
        lblTo.setText("Sampai");
        lblFormat.setText("Format tanggal: yyyy-MM-dd (contoh: 2026-12-01)");
        lblFormat.setFont(Ui.FONT_SMALL);
        lblFormat.setForeground(Ui.MUTED);
        lblDetail.setText("Detail Transaksi");
        lblDetail.setFont(Ui.FONT_SECTION);
        lblDetail.setForeground(Ui.INK);

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Semua", "Diproses", "Selesai", "Dibatalkan" }));
        Ui.combo(cmbStatus);
        cmbStatus.setPreferredSize(new Dimension(150, 36));

        Ui.field(txtFrom);
        Ui.field(txtTo);
        txtFrom.setPreferredSize(new Dimension(140, 36));
        txtTo.setPreferredSize(new Dimension(140, 36));

        btnShow.setText("Tampil");
        Ui.primary(btnShow);
        btnShow.addActionListener(this::btnShowActionPerformed);

        tblSale.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[]{"ID", "Tanggal", "Pelanggan", "Jenis", "Kasir", "Metode", "Total", "Status"}));
        tblSale.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSaleMouseClicked(evt);
            }
        });
        scrSale.setViewportView(tblSale);
        Ui.styleTable(tblSale, scrSale);

        tblDetail.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[]{"ID Produk", "Nama Produk", "Jumlah", "Harga Satuan", "Subtotal"}));
        scrDetail.setViewportView(tblDetail);
        Ui.styleTable(tblDetail, scrDetail);

        btnComplete.setText("Tandai Selesai");
        Ui.primary(btnComplete);
        btnComplete.addActionListener(this::btnCompleteActionPerformed);

        btnCancel.setText("Batalkan Transaksi");
        Ui.danger(btnCancel);
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        JPanel header = Ui.header(lblTitle, "Data Penjualan",
                "Pantau transaksi, lihat detail item, selesaikan transaksi, atau batalkan transaksi.");

        // ---- Kartu filter ----
        Ui.RoundedPanel filterCard = Ui.card(new BorderLayout(0, 8));
        JPanel filterRow = new JPanel(new GridBagLayout());
        filterRow.setOpaque(false);
        GridBagConstraints f = new GridBagConstraints();
        f.gridy = 0;
        f.anchor = GridBagConstraints.WEST;
        f.insets = new Insets(0, 0, 0, 12);
        JPanel statusField = Ui.formField(lblStatus, cmbStatus);
        statusField.setPreferredSize(new Dimension(160, 60));
        filterRow.add(statusField, f);
        f.gridx = 1;
        JPanel fromField = Ui.formField(lblFrom, txtFrom);
        fromField.setPreferredSize(new Dimension(150, 60));
        filterRow.add(fromField, f);
        f.gridx = 2;
        JPanel toField = Ui.formField(lblTo, txtTo);
        toField.setPreferredSize(new Dimension(150, 60));
        filterRow.add(toField, f);
        f.gridx = 3;
        f.weightx = 1;
        f.anchor = GridBagConstraints.EAST;
        f.insets = new Insets(0, 0, 0, 0);
        JPanel showWrap = new JPanel(new BorderLayout());
        showWrap.setOpaque(false);
        showWrap.setBorder(new EmptyBorder(18, 0, 0, 0));
        btnShow.setPreferredSize(new Dimension(110, 36));
        showWrap.add(btnShow, BorderLayout.CENTER);
        filterRow.add(showWrap, f);
        filterCard.add(filterRow, BorderLayout.NORTH);
        filterCard.add(lblFormat, BorderLayout.SOUTH);

        // ---- Kartu daftar transaksi ----
        Ui.RoundedPanel saleCard = Ui.card(new BorderLayout(0, 10));
        JPanel saleHeader = new JPanel(new BorderLayout());
        saleHeader.setOpaque(false);
        saleHeader.add(Ui.sectionTitle("Daftar Transaksi"), BorderLayout.WEST);
        saleHeader.add(Ui.subtitle("Klik baris untuk melihat detail item."), BorderLayout.EAST);
        saleCard.add(saleHeader, BorderLayout.NORTH);
        saleCard.add(scrSale, BorderLayout.CENTER);

        // ---- Kartu detail & aksi ----
        Ui.RoundedPanel detailCard = Ui.card(new BorderLayout(0, 10));
        detailCard.add(lblDetail, BorderLayout.NORTH);
        detailCard.add(scrDetail, BorderLayout.CENTER);
        JPanel actionRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        actionRow.setOpaque(false);
        actionRow.add(btnComplete);
        actionRow.add(btnCancel);
        detailCard.add(actionRow, BorderLayout.SOUTH);

        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 0, 12, 0);
        gbc.weighty = 0;
        content.add(filterCard, gbc);
        gbc.gridy = 1;
        gbc.weighty = 0.55;
        content.add(saleCard, gbc);
        gbc.gridy = 2;
        gbc.weighty = 0.45;
        gbc.insets = new Insets(0, 0, 0, 0);
        content.add(detailCard, gbc);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(Ui.BG);
        root.setBorder(new EmptyBorder(20, 24, 20, 24));
        root.add(header, BorderLayout.NORTH);
        root.add(content, BorderLayout.CENTER);
        setContentPane(root);
        pack();
        setSize(new Dimension(1160, 800));
    }// </editor-fold>//GEN-END:initComponents

    private void btnShowActionPerformed(java.awt.event.ActionEvent evt) {
        loadData();
    }//GEN-LAST:event_btnShowActionPerformed

    private void tblSaleMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblSale.getSelectedRow();
        if (row == -1) {
            return;
        }
        int id = Integer.parseInt(saleModel.getValueAt(row, 0).toString());
        detailModel.setRowCount(0);
        try {
            for (DetailPenjualan detail : saleDao.findDetails(id)) {
                detailModel.addRow(new Object[]{
                    detail.getIdProduk(), detail.getNamaProduk(), detail.getJumlah(),
                    Util.formatRupiah(detail.getHargaSatuan()), Util.formatRupiah(detail.getSubtotal())
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat detail transaksi: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_tblSaleMouseClicked

    private void btnCompleteActionPerformed(java.awt.event.ActionEvent evt) {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih transaksi terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!"Diproses".equals(getSelectedStatus())) {
            JOptionPane.showMessageDialog(this, "Hanya transaksi berstatus Diproses yang dapat diselesaikan.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "Tandai transaksi #" + id + " sebagai Selesai?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            saleDao.completeSale(id);
            JOptionPane.showMessageDialog(this, "Transaksi #" + id + " telah diselesaikan.");
            loadData();
        } catch (IllegalStateException | IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyelesaikan transaksi: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnCompleteActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {
        if (!Session.isAdmin()) {
            JOptionPane.showMessageDialog(this, "Hanya Admin yang dapat membatalkan transaksi.",
                    "Akses Ditolak", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih transaksi terlebih dahulu.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!"Diproses".equals(getSelectedStatus())) {
            JOptionPane.showMessageDialog(this, "Hanya transaksi berstatus Diproses yang dapat dibatalkan.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "Batalkan transaksi #" + id + "? Stok produk akan dikembalikan.",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            saleDao.cancelSale(id);
            JOptionPane.showMessageDialog(this, "Transaksi #" + id + " telah dibatalkan.");
            loadData();
        } catch (IllegalStateException | IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal membatalkan transaksi: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnCancelActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables

    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel lblFrom;
    private javax.swing.JTextField txtFrom;
    private javax.swing.JLabel lblTo;
    private javax.swing.JTextField txtTo;
    private javax.swing.JButton btnShow;
    private javax.swing.JLabel lblFormat;
    private javax.swing.JScrollPane scrSale;
    private javax.swing.JTable tblSale;
    private javax.swing.JLabel lblDetail;
    private javax.swing.JScrollPane scrDetail;
    private javax.swing.JTable tblDetail;
    private javax.swing.JButton btnComplete;
    private javax.swing.JButton btnCancel;

    // End of variables declaration//GEN-END:variables
}
