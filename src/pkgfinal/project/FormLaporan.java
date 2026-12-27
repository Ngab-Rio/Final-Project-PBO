package pkgfinal.project;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.io.File;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import pkgfinal.project.dao.LaporanDao;
import pkgfinal.project.dao.PenjualanDao;
import pkgfinal.project.model.Penjualan;
import pkgfinal.project.util.ExcelExporter;
import jxl.write.WriteException;

/**
 * Form laporan penjualan: daftar transaksi, ringkasan pendapatan, produk
 * terlaris, dan penjualan per bulan pada rentang tanggal yang dipilih.
 */
public class FormLaporan extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormLaporan.class.getName());

    private final LaporanDao reportDao = new LaporanDao();
    private final PenjualanDao saleDao = new PenjualanDao();
    private DefaultTableModel transactionModel;
    private DefaultTableModel bestSellingModel;
    private DefaultTableModel monthlyModel;

    public FormLaporan() {
        initComponents();
        setLocationRelativeTo(null);
        lblTitle.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 16));
        lblCount.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 12));
        lblTotal.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 12));
        lblAverage.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 12));

        transactionModel = new DefaultTableModel(
                new Object[]{"ID", "Tanggal", "Pelanggan", "Jenis", "Kasir", "Metode", "Total", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblTransaction.setModel(transactionModel);

        bestSellingModel = new DefaultTableModel(
                new Object[]{"Nama Produk", "Total Terjual", "Total Penjualan"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblBestSelling.setModel(bestSellingModel);

        monthlyModel = new DefaultTableModel(
                new Object[]{"Bulan", "Jumlah Transaksi", "Total Pendapatan"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblMonthly.setModel(monthlyModel);

        LocalDate today = LocalDate.now();
        txtFrom.setText(today.withDayOfMonth(1).toString());
        txtTo.setText(today.toString());
        showReport();
    }

    private void showReport() {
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

        try {
            transactionModel.setRowCount(0);
            for (Penjualan sale : saleDao.findAll("Semua", fromDate, toDate)) {
                transactionModel.addRow(new Object[]{
                    sale.getIdPenjualan(), Util.formatDateTime(sale.getTanggalPenjualan()),
                    sale.getNamaPelanggan() == null ? "Umum" : sale.getNamaPelanggan(),
                    sale.getJenisTransaksi(), sale.getNamaPengguna(), sale.getMetodePembayaran(),
                    Util.formatRupiah(sale.getTotalHarga()), sale.getStatusPenjualan()
                });
            }

            bestSellingModel.setRowCount(0);
            for (Object[] row : reportDao.getBestSellingProducts(fromDate, toDate)) {
                bestSellingModel.addRow(new Object[]{
                    row[0], row[1], Util.formatRupiah((BigDecimal) row[2])
                });
            }

            monthlyModel.setRowCount(0);
            for (Object[] row : reportDao.getMonthlySales(fromDate, toDate)) {
                monthlyModel.addRow(new Object[]{
                    row[0], row[1], Util.formatRupiah((BigDecimal) row[2])
                });
            }

            Object[] summary = reportDao.getSummary(fromDate, toDate);
            lblCount.setText("Jumlah Transaksi: " + summary[0]);
            lblTotal.setText("Total Pendapatan: " + Util.formatRupiah((BigDecimal) summary[1]));
            lblAverage.setText("Rata-rata Transaksi: " + Util.formatRupiah((BigDecimal) summary[2]));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat laporan: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblFrom = new javax.swing.JLabel();
        txtFrom = new javax.swing.JTextField();
        lblTo = new javax.swing.JLabel();
        txtTo = new javax.swing.JTextField();
        btnShow = new javax.swing.JButton();
        btnExportExcel = new javax.swing.JButton();
        lblFormat = new javax.swing.JLabel();
        lblCount = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblAverage = new javax.swing.JLabel();
        lblTransactions = new javax.swing.JLabel();
        scrTransaction = new javax.swing.JScrollPane();
        tblTransaction = new javax.swing.JTable();
        lblBestSelling = new javax.swing.JLabel();
        scrBestSelling = new javax.swing.JScrollPane();
        tblBestSelling = new javax.swing.JTable();
        lblMonthly = new javax.swing.JLabel();
        scrMonthly = new javax.swing.JScrollPane();
        tblMonthly = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Laporan Penjualan");

        lblTitle.setText("LAPORAN PENJUALAN");

        lblFrom.setText("Dari");

        lblTo.setText("Sampai");

        btnShow.setText("Tampil");
        btnShow.addActionListener(this::btnShowActionPerformed);

        btnExportExcel.setText("Export Excel");
        btnExportExcel.addActionListener(this::btnExportExcelActionPerformed);

        lblFormat.setText("Format tanggal: yyyy-MM-dd. Ringkasan dihitung dari transaksi berstatus Selesai.");

        lblCount.setText("Jumlah Transaksi: 0");

        lblTotal.setText("Total Pendapatan: Rp 0");

        lblAverage.setText("Rata-rata Transaksi: Rp 0");

        lblTransactions.setText("Daftar Transaksi");

        tblTransaction.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "ID", "Tanggal", "Pelanggan", "Jenis", "Kasir", "Metode", "Total", "Status"
            }
        ));
        scrTransaction.setViewportView(tblTransaction);

        lblBestSelling.setText("Produk Terlaris");

        tblBestSelling.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "Nama Produk", "Total Terjual", "Total Penjualan"
            }
        ));
        scrBestSelling.setViewportView(tblBestSelling);

        lblMonthly.setText("Penjualan per Bulan");

        tblMonthly.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "Bulan", "Jumlah Transaksi", "Total Pendapatan"
            }
        ));
        scrMonthly.setViewportView(tblMonthly);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblTitle)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblFrom)
                    .addGap(8, 8, 8)
                    .addComponent(txtFrom, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblTo)
                    .addGap(8, 8, 8)
                    .addComponent(txtTo, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnShow)
                    .addGap(8, 8, 8)
                    .addComponent(btnExportExcel))
                .addComponent(lblFormat)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblCount)
                    .addGap(8, 8, 8)
                    .addComponent(lblTotal)
                    .addGap(8, 8, 8)
                    .addComponent(lblAverage))
                .addComponent(lblTransactions)
                .addComponent(scrTransaction, javax.swing.GroupLayout.PREFERRED_SIZE, 820, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblBestSelling)
                .addComponent(scrBestSelling, javax.swing.GroupLayout.PREFERRED_SIZE, 820, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblMonthly)
                .addComponent(scrMonthly, javax.swing.GroupLayout.PREFERRED_SIZE, 820, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addComponent(lblTitle)
            .addGap(8, 8, 8)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblFrom)
                .addComponent(txtFrom)
                .addComponent(lblTo)
                .addComponent(txtTo)
                .addComponent(btnShow)
                .addComponent(btnExportExcel))
            .addGap(8, 8, 8)
            .addComponent(lblFormat)
            .addGap(4, 4, 4)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblCount)
                .addComponent(lblTotal)
                .addComponent(lblAverage))
            .addGap(8, 8, 8)
            .addComponent(lblTransactions)
            .addGap(8, 8, 8)
            .addComponent(scrTransaction, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(10, 10, 10)
            .addComponent(lblBestSelling)
            .addGap(8, 8, 8)
            .addComponent(scrBestSelling, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(10, 10, 10)
            .addComponent(lblMonthly)
            .addGap(8, 8, 8)
            .addComponent(scrMonthly, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(10, 10, 10)
            .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();

    }// </editor-fold>//GEN-END:initComponents

    private void btnShowActionPerformed(java.awt.event.ActionEvent evt) {
        showReport();
    }//GEN-LAST:event_btnShowActionPerformed


    private void btnExportExcelActionPerformed(java.awt.event.ActionEvent evt) {
        LocalDate fromDate;
        LocalDate toDate;
        try {
            fromDate = Util.parseDate(txtFrom.getText());
            toDate = Util.parseDate(txtTo.getText());
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this,
                    "Format tanggal harus yyyy-MM-dd (contoh: 2026-12-01).",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (fromDate.isAfter(toDate)) {
            JOptionPane.showMessageDialog(this,
                    "Tanggal 'Dari' tidak boleh setelah tanggal 'Sampai'.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Simpan Laporan Penjualan");
        chooser.setSelectedFile(new File("Laporan_Penjualan_"
                + fromDate + "_" + toDate + ".xls"));
        chooser.setFileFilter(new FileNameExtensionFilter(
                "Excel 97-2003 (*.xls)", "xls"));

        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File destination = chooser.getSelectedFile();
        if (!destination.getName().toLowerCase(java.util.Locale.ROOT).endsWith(".xls")) {
            destination = new File(destination.getParentFile(), destination.getName() + ".xls");
        }

        try {
            ExcelExporter.exportReport(
                    destination,
                    fromDate.toString(),
                    toDate.toString(),
                    lblCount.getText(),
                    lblTotal.getText(),
                    lblAverage.getText(),
                    tblTransaction,
                    tblBestSelling,
                    tblMonthly);

            JOptionPane.showMessageDialog(this,
                    "Laporan berhasil diekspor ke:\n" + destination.getAbsolutePath(),
                    "Export Berhasil", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException | WriteException e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal mengekspor laporan: " + e.getMessage(),
                    "Export Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnExportExcelActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables

    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblFrom;
    private javax.swing.JTextField txtFrom;
    private javax.swing.JLabel lblTo;
    private javax.swing.JTextField txtTo;
    private javax.swing.JButton btnShow;
    private javax.swing.JButton btnExportExcel;
    private javax.swing.JLabel lblFormat;
    private javax.swing.JLabel lblCount;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblAverage;
    private javax.swing.JLabel lblTransactions;
    private javax.swing.JScrollPane scrTransaction;
    private javax.swing.JTable tblTransaction;
    private javax.swing.JLabel lblBestSelling;
    private javax.swing.JScrollPane scrBestSelling;
    private javax.swing.JTable tblBestSelling;
    private javax.swing.JLabel lblMonthly;
    private javax.swing.JScrollPane scrMonthly;
    private javax.swing.JTable tblMonthly;

    // End of variables declaration//GEN-END:variables
}
