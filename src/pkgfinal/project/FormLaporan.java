package pkgfinal.project;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import pkgfinal.project.dao.LaporanDao;
import pkgfinal.project.dao.PenjualanDao;
import pkgfinal.project.model.Penjualan;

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

        transactionModel = new DefaultTableModel(
                new Object[]{"ID", "Tanggal", "Pelanggan", "Jenis", "Kasir", "Metode", "Total", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblTransaction.setModel(transactionModel);
        Ui.rightAlign(tblTransaction, 0, 6);
        Ui.setColumnWidths(tblTransaction, 50, 140, 140, 76, 110, 105, 110, 86);

        bestSellingModel = new DefaultTableModel(
                new Object[]{"Nama Produk", "Total Terjual", "Total Penjualan"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblBestSelling.setModel(bestSellingModel);
        Ui.rightAlign(tblBestSelling, 1, 2);
        Ui.setColumnWidths(tblBestSelling, 200, 110, 140);

        monthlyModel = new DefaultTableModel(
                new Object[]{"Bulan", "Jumlah Transaksi", "Total Pendapatan"}, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblMonthly.setModel(monthlyModel);
        Ui.rightAlign(tblMonthly, 1, 2);
        Ui.setColumnWidths(tblMonthly, 130, 130, 160);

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
            lblCount.setText(String.valueOf(summary[0]));
            lblTotal.setText(Util.formatRupiah((BigDecimal) summary[1]));
            lblAverage.setText(Util.formatRupiah((BigDecimal) summary[2]));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat laporan: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel statCard(String caption, JLabel valueLabel) {
        Ui.RoundedPanel card = Ui.card(new BorderLayout(0, 6));
        card.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                new Ui.RoundedBorder(Ui.BORDER, 12, new Insets(0, 0, 0, 0)),
                new EmptyBorder(16, 18, 16, 18)));
        JLabel captionLabel = new JLabel(caption);
        captionLabel.setFont(Ui.FONT_LABEL);
        captionLabel.setForeground(Ui.MUTED);
        valueLabel.setFont(new java.awt.Font(Ui.FONT_FAMILY_NAME, java.awt.Font.BOLD, 17));
        valueLabel.setForeground(Ui.INK);
        card.add(captionLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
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

        Ui.install();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Laporan Penjualan");
        setMinimumSize(new Dimension(1120, 740));

        lblFrom.setText("Dari");
        lblTo.setText("Sampai");
        lblFormat.setText("Format tanggal: yyyy-MM-dd. Ringkasan dihitung dari transaksi berstatus Selesai.");
        lblFormat.setFont(Ui.FONT_SMALL);
        lblFormat.setForeground(Ui.MUTED);
        lblCount.setText("0");
        lblTotal.setText("Rp 0");
        lblAverage.setText("Rp 0");
        lblTransactions.setText("Daftar Transaksi");
        lblTransactions.setFont(Ui.FONT_SECTION);
        lblTransactions.setForeground(Ui.INK);
        lblBestSelling.setText("Produk Terlaris");
        lblBestSelling.setFont(Ui.FONT_SECTION);
        lblBestSelling.setForeground(Ui.INK);
        lblMonthly.setText("Penjualan per Bulan");
        lblMonthly.setFont(Ui.FONT_SECTION);
        lblMonthly.setForeground(Ui.INK);

        Ui.field(txtFrom);
        Ui.field(txtTo);
        txtFrom.setPreferredSize(new Dimension(140, 36));
        txtTo.setPreferredSize(new Dimension(140, 36));

        btnShow.setText("Tampil");
        Ui.primary(btnShow);
        btnShow.addActionListener(this::btnShowActionPerformed);

        tblTransaction.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[]{"ID", "Tanggal", "Pelanggan", "Jenis", "Kasir", "Metode", "Total", "Status"}));
        scrTransaction.setViewportView(tblTransaction);
        Ui.styleTable(tblTransaction, scrTransaction);

        tblBestSelling.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[]{"Nama Produk", "Total Terjual", "Total Penjualan"}));
        scrBestSelling.setViewportView(tblBestSelling);
        Ui.styleTable(tblBestSelling, scrBestSelling);

        tblMonthly.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[]{"Bulan", "Jumlah Transaksi", "Total Pendapatan"}));
        scrMonthly.setViewportView(tblMonthly);
        Ui.styleTable(tblMonthly, scrMonthly);

        JPanel header = Ui.header(lblTitle, "Laporan Penjualan",
                "Ringkasan pendapatan, produk terlaris, dan rekap bulanan dari transaksi selesai.");

        // ---- Filter ----
        Ui.RoundedPanel filterCard = Ui.card(new BorderLayout(0, 8));
        JPanel filterRow = new JPanel(new GridBagLayout());
        filterRow.setOpaque(false);
        GridBagConstraints f = new GridBagConstraints();
        f.gridy = 0;
        f.anchor = GridBagConstraints.WEST;
        f.insets = new Insets(0, 0, 0, 12);
        JPanel fromField = Ui.formField(lblFrom, txtFrom);
        fromField.setPreferredSize(new Dimension(150, 60));
        filterRow.add(fromField, f);
        f.gridx = 1;
        JPanel toField = Ui.formField(lblTo, txtTo);
        toField.setPreferredSize(new Dimension(150, 60));
        filterRow.add(toField, f);
        f.gridx = 2;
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

        // ---- Kartu ringkasan ----
        JPanel stats = new JPanel(new GridLayout(1, 3, 14, 0));
        stats.setOpaque(false);
        stats.add(statCard("JUMLAH TRANSAKSI", lblCount));
        stats.add(statCard("TOTAL PENDAPATAN", lblTotal));
        stats.add(statCard("RATA-RATA TRANSAKSI", lblAverage));

        // ---- Kartu daftar transaksi ----
        Ui.RoundedPanel transactionCard = Ui.card(new BorderLayout(0, 10));
        JPanel transactionHeader = new JPanel(new BorderLayout());
        transactionHeader.setOpaque(false);
        transactionHeader.add(lblTransactions, BorderLayout.WEST);
        transactionHeader.add(Ui.subtitle("Seluruh status transaksi pada rentang tanggal."), BorderLayout.EAST);
        transactionCard.add(transactionHeader, BorderLayout.NORTH);
        transactionCard.add(scrTransaction, BorderLayout.CENTER);

        // ---- Kartu produk terlaris & bulanan ----
        Ui.RoundedPanel bestCard = Ui.card(new BorderLayout(0, 10));
        bestCard.add(lblBestSelling, BorderLayout.NORTH);
        bestCard.add(scrBestSelling, BorderLayout.CENTER);

        Ui.RoundedPanel monthlyCard = Ui.card(new BorderLayout(0, 10));
        monthlyCard.add(lblMonthly, BorderLayout.NORTH);
        monthlyCard.add(scrMonthly, BorderLayout.CENTER);

        JPanel bottomRow = new JPanel(new GridLayout(1, 2, 14, 0));
        bottomRow.setOpaque(false);
        bottomRow.add(bestCard);
        bottomRow.add(monthlyCard);

        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 0, 12, 0);
        gbc.gridy = 0;
        gbc.weighty = 0;
        content.add(filterCard, gbc);
        gbc.gridy = 1;
        content.add(stats, gbc);
        gbc.gridy = 2;
        gbc.weighty = 0.46;
        content.add(transactionCard, gbc);
        gbc.gridy = 3;
        gbc.weighty = 0.54;
        gbc.insets = new Insets(0, 0, 0, 0);
        content.add(bottomRow, gbc);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(Ui.BG);
        root.setBorder(new EmptyBorder(20, 24, 20, 24));
        root.add(header, BorderLayout.NORTH);
        root.add(content, BorderLayout.CENTER);
        setContentPane(root);
        pack();
        setSize(new Dimension(1220, 820));
    }// </editor-fold>//GEN-END:initComponents

    private void btnShowActionPerformed(java.awt.event.ActionEvent evt) {
        showReport();
    }//GEN-LAST:event_btnShowActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables

    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblFrom;
    private javax.swing.JTextField txtFrom;
    private javax.swing.JLabel lblTo;
    private javax.swing.JTextField txtTo;
    private javax.swing.JButton btnShow;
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
