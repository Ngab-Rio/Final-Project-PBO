package pkgfinal.project;

import java.math.BigDecimal;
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

    private Util() {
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
