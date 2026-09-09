package rbsoftskkm;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Значения панели подключения и их проверка.
 */
public class ConnectionSettings {

    public static final String DateFormat = "dd-MM-yyyy";
    public static final String HintHost = "localhost";
    public static final String HintPort = "4398";
    public static final String HintToken = "api_key";
    public static final String HintDevice = "Emu";
    public static final String HintCashier = "Иванов А.И.";
    public static final String HintCashierVatin = "7722345678";

    private static final DateTimeFormatter Formatter = DateTimeFormatter.ofPattern(DateFormat);

    public String Host = "";
    public int Port;
    public String Token = "";
    public String Device = "";
    public String Cashier = "";
    public String CashierVatin = "";
    public String DocumentId = "";
    public String FromText = "";
    public String ToText = "";

    private LocalDate from = LocalDate.now().minusDays(7);
    private LocalDate to = LocalDate.now();

    public LocalDate getFrom() {
        return from;
    }
    public LocalDate getTo() {
        return to;
    }

    public String Error = "";

    public boolean TryRead(boolean needDocumentId) {
        if (Host.trim().isEmpty()) {
            Error = "Укажите хост сервера ККМ.";
            return false;
        }
        if (Port < 1 || Port > 65535) {
            Error = "Укажите порт сервера ККМ.";
            return false;
        }
        if (needDocumentId && DocumentId.trim().isEmpty()) {
            Error = "Укажите Id документа.";
            return false;
        }

        LocalDate parsedFrom = tryParseDate(FromText, LocalDate.now().minusDays(7), "с");
        if (parsedFrom == null) {
            return false;
        }
        LocalDate parsedTo = tryParseDate(ToText, LocalDate.now(), "по");
        if (parsedTo == null) {
            return false;
        }
        if (parsedFrom.isAfter(parsedTo)) {
            Error = "Дата «с» позже даты «по».";
            return false;
        }

        from = parsedFrom;
        to = parsedTo;
        Error = "";
        return true;
    }

    private LocalDate tryParseDate(String text, LocalDate fallback, String label) {
        String value = text == null ? "" : text.trim();
        if (value.isEmpty()) {
            Error = "";
            return fallback;
        }
        try {
            LocalDate parsed = LocalDate.parse(value, Formatter);
            Error = "";
            return parsed;
        } catch (DateTimeParseException e) {
            Error = "Укажите дату «" + label + "» в формате " + DateFormat + ".";
            return null;
        }
    }
}
