package pkgfinal.project.util;

import java.io.File;
import java.io.IOException;
import javax.swing.JTable;
import jxl.Workbook;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableFont;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
import jxl.format.Alignment;
import jxl.format.Border;
import jxl.format.BorderLineStyle;
import jxl.format.Colour;

/**
 * Utilitas untuk mengekspor data yang sedang ditampilkan pada FormLaporan
 * ke dalam workbook Excel 97-2003 (.xls) menggunakan JXL.
 */
public final class ExcelExporter {

    private ExcelExporter() {
    }

    public static void exportReport(
            File destination,
            String fromDate,
            String toDate,
            String transactionCount,
            String totalIncome,
            String averageTransaction,
            JTable transactionTable,
            JTable bestSellingTable,
            JTable monthlyTable) throws IOException, WriteException {

        WritableWorkbook workbook = Workbook.createWorkbook(destination);
        try {
            WritableCellFormat titleFormat = new WritableCellFormat(
                    new WritableFont(WritableFont.ARIAL, 14, WritableFont.BOLD));
            titleFormat.setAlignment(Alignment.CENTRE);
            titleFormat.setBackground(Colour.ICE_BLUE);

            WritableCellFormat headerFormat = new WritableCellFormat(
                    new WritableFont(WritableFont.ARIAL, 10, WritableFont.BOLD));
            headerFormat.setBackground(Colour.GRAY_25);
            headerFormat.setBorder(Border.ALL, BorderLineStyle.THIN);
            headerFormat.setWrap(true);

            WritableCellFormat cellFormat = new WritableCellFormat();
            cellFormat.setBorder(Border.ALL, BorderLineStyle.THIN);
            cellFormat.setWrap(true);

            WritableSheet summary = workbook.createSheet("Ringkasan", 0);
            summary.mergeCells(0, 0, 2, 0);
            summary.addCell(new Label(0, 0, "LAPORAN PENJUALAN", titleFormat));
            summary.addCell(new Label(0, 2, "Periode", headerFormat));
            summary.addCell(new Label(1, 2, fromDate + " s.d. " + toDate, cellFormat));
            summary.addCell(new Label(0, 4, "Jumlah Transaksi", headerFormat));
            summary.addCell(new Label(1, 4, safe(transactionCount), cellFormat));
            summary.addCell(new Label(0, 5, "Total Pendapatan", headerFormat));
            summary.addCell(new Label(1, 5, safe(totalIncome), cellFormat));
            summary.addCell(new Label(0, 6, "Rata-rata Transaksi", headerFormat));
            summary.addCell(new Label(1, 6, safe(averageTransaction), cellFormat));
            summary.setColumnView(0, 30);
            summary.setColumnView(1, 35);

            addTableSheet(workbook, "Transaksi", transactionTable, headerFormat, cellFormat);
            addTableSheet(workbook, "Produk Terlaris", bestSellingTable, headerFormat, cellFormat);
            addTableSheet(workbook, "Penjualan Bulanan", monthlyTable, headerFormat, cellFormat);

            workbook.write();
        } finally {
            workbook.close();
        }
    }

    private static void addTableSheet(
            WritableWorkbook workbook,
            String sheetName,
            JTable table,
            WritableCellFormat headerFormat,
            WritableCellFormat cellFormat) throws WriteException {

        WritableSheet sheet = workbook.createSheet(sheetName, workbook.getNumberOfSheets());
        int columnCount = table.getColumnCount();

        for (int column = 0; column < columnCount; column++) {
            String columnName = table.getColumnName(column);
            sheet.addCell(new Label(column, 0, columnName, headerFormat));
            int maxWidth = columnName.length();

            for (int row = 0; row < table.getRowCount(); row++) {
                Object value = table.getValueAt(row, column);
                String text = value == null ? "" : value.toString();
                sheet.addCell(new Label(column, row + 1, text, cellFormat));
                maxWidth = Math.max(maxWidth, text.length());
            }

            sheet.setColumnView(column, Math.min(Math.max(maxWidth + 3, 12), 45));
        }
    }

    private static String safe(String value) {
        return value == null ? "" : value;
    }
}
