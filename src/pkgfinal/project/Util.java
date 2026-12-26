package pkgfinal.project;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

/**
 * Kumpulan fungsi bantu untuk format dan validasi sederhana.
 */
public final class Util {

    private static final DateTimeFormatter DATE_TIME_FORMAT
            = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
    private static final DateTimeFormatter DATE_FORMAT
            = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    /** Diskon grosir 10% per item. Samakan dengan rumus di stored procedure. */
    private static final BigDecimal WHOLESALE_DISCOUNT_RATE = new BigDecimal("0.90");

    /** Minimal jumlah per produk untuk transaksi grosir. Samakan dengan init.sql. */
    public static final int MIN_WHOLESALE_QUANTITY = 5;

    private Util() {
    }

    /**
     * Harga satuan setelah aturan jenis transaksi. Eceran memakai harga normal,
     * Grosir memakai diskon 10% (dibulatkan 2 angka desimal) dan hanya berlaku
     * untuk jumlah minimal {@link #MIN_WHOLESALE_QUANTITY} pcs per produk.
     */
    public static BigDecimal calculateUnitPrice(BigDecimal price, String transactionType) {
        if (price == null) {
            return BigDecimal.ZERO;
        }
        if ("Grosir".equals(transactionType)) {
            return price.multiply(WHOLESALE_DISCOUNT_RATE).setScale(2, RoundingMode.HALF_UP);
        }
        return price;
    }

    public static BigDecimal calculateSubtotal(BigDecimal price, int quantity, String transactionType) {
        return calculateUnitPrice(price, transactionType)
                .multiply(BigDecimal.valueOf(quantity))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public static String formatRupiah(BigDecimal value) {
        if (value == null) {
            return "Rp 0";
        }
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.forLanguageTag("id-ID"));
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        DecimalFormat decimalFormat = new DecimalFormat("#,##0.##", symbols);
        return "Rp " + decimalFormat.format(value);
    }

    public static BigDecimal parseMoney(String text) {
        if (text == null) {
            throw new NumberFormatException("kosong");
        }
        String cleaned = text.trim().replace("Rp", "").replace("rp", "").replace(" ", "");
        if (cleaned.isEmpty()) {
            throw new NumberFormatException("kosong");
        }
        return new BigDecimal(cleaned);
    }

    public static LocalDate parseDate(String text) throws DateTimeParseException {
        if (text == null) {
            throw new DateTimeParseException("Tanggal kosong", "", 0);
        }
        return LocalDate.parse(text.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public static String formatDateTime(LocalDateTime dateTime) {
        return dateTime == null ? "-" : dateTime.format(DATE_TIME_FORMAT);
    }

    public static String formatDate(LocalDate date) {
        return date == null ? "-" : date.format(DATE_FORMAT);
    }

    public static boolean isBlank(String text) {
        return text == null || text.trim().isEmpty();
    }

    public static String trimText(String text) {
        if (text == null) {
            return "";
        }
        return text.trim();
    }

    public static String nullIfBlank(String text) {
        String result = trimText(text);
        return result.isEmpty() ? null : result;
    }

    public static boolean isValidEmail(String email) {
        if (isBlank(email)) {
            return true;
        }
        return email.trim().matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    }

    public static boolean isValidPhoneNumber(String number) {
        if (isBlank(number)) {
            return true;
        }
        return number.trim().matches("^[0-9+\\- ]{6,20}$");
    }
}
