package pkgfinal.project;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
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
        lblTitle.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 16));

        saleModel = new DefaultTableModel(
                new Object[]{"ID", "Tanggal", "Pelanggan", "Jenis", "Kasir", "Metode", "Total", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblSale.setModel(saleModel);

        detailModel = new DefaultTableModel(
                new Object[]{"ID Produk", "Nama Produk", "Jumlah", "Harga Satuan", "Subtotal"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblDetail.setModel(detailModel);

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

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Penjualan");

        lblTitle.setText("DATA PENJUALAN");

        lblStatus.setText("Status");

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Semua", "Diproses", "Selesai", "Dibatalkan" }));

        lblFrom.setText("Dari");

        lblTo.setText("Sampai");

        btnShow.setText("Tampil");
        btnShow.addActionListener(this::btnShowActionPerformed);

        lblFormat.setText("Format tanggal: yyyy-MM-dd (contoh: 2026-12-01)");

        tblSale.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "ID", "Tanggal", "Pelanggan", "Jenis", "Kasir", "Metode", "Total", "Status"
            }
        ));
        tblSale.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSaleMouseClicked(evt);
            }
        });
        scrSale.setViewportView(tblSale);

        lblDetail.setText("DETAIL TRANSAKSI");

        tblDetail.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "ID Produk", "Nama Produk", "Jumlah", "Harga Satuan", "Subtotal"
            }
        ));
        scrDetail.setViewportView(tblDetail);

        btnComplete.setText("Tandai Selesai");
        btnComplete.addActionListener(this::btnCompleteActionPerformed);

        btnCancel.setText("Batalkan Transaksi");
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblTitle)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblStatus)
                    .addGap(8, 8, 8)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblFrom)
                    .addGap(8, 8, 8)
                    .addComponent(txtFrom, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblTo)
                    .addGap(8, 8, 8)
                    .addComponent(txtTo, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnShow))
                .addComponent(lblFormat)
                .addComponent(scrSale, javax.swing.GroupLayout.PREFERRED_SIZE, 820, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblDetail)
                .addComponent(scrDetail, javax.swing.GroupLayout.PREFERRED_SIZE, 820, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(btnComplete)
                    .addGap(8, 8, 8)
                    .addComponent(btnCancel)))
            .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addComponent(lblTitle)
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblStatus)
                .addComponent(cmbStatus)
                .addComponent(lblFrom)
                .addComponent(txtFrom)
                .addComponent(lblTo)
                .addComponent(txtTo)
                .addComponent(btnShow))
            .addGap(8, 8, 8)
            .addComponent(lblFormat)
            .addGap(4, 4, 4)
            .addComponent(scrSale, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(10, 10, 10)
            .addComponent(lblDetail)
            .addGap(8, 8, 8)
            .addComponent(scrDetail, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnComplete)
                .addComponent(btnCancel))
            .addGap(8, 8, 8)
            .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();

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
