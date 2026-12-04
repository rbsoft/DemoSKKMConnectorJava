package rbsoftskkm.ui;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.KmConfirmationType;
import rbsoftskkm.dto.enums.MarkingPlannedStatus;
import rbsoftskkm.dto.enums.MeasureOfQuantity;
import rbsoftskkm.examples.Sample;

/**
 * Значения полей панели подключения в окне демо (не сам коннектор).
 */
public class ConnectionSettings {
    public static final String DateFormat = "dd.MM.yyyy";
    private static final DateTimeFormatter[] DateFormats =
    {
        DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT),
        DateTimeFormatter.ofPattern("uuuu-MM-dd").withResolverStyle(ResolverStyle.STRICT),
        DateTimeFormatter.ofPattern("d.M.uuuu").withResolverStyle(ResolverStyle.STRICT),
    };

    public String Address = "";
    public String Token = "";
    public String Device = "";
    public String Cashier = "";
    public String CashierVatin = "";
    public String DocumentId = "";
    public String FilePath = "";
    public String FromText = "";
    public String ToText = "";
    public String Pool = "";
    public String CheckNumberText = "";
    public String CashAmountText = "";
    public String Guid = "";
    public KmConfirmationType ConfirmationType = KmConfirmationType.Included;
    public String Codes = "";
    /** null — from не передавать в коннектор / запрос. */
    private LocalDateTime From;
    /** null — to не передавать в коннектор / запрос. */
    private LocalDateTime To;
    private int CheckNumber;
    private BigDecimal CashAmount = BigDecimal.ZERO;

    public String ShiftNumberText = "";
    public String MarkingCode = "";
    public String MarkingQuantityText = "";
    public MeasureOfQuantity MeasureOfQuantity = rbsoftskkm.dto.enums.MeasureOfQuantity.Piece;
    public String FractionalNumeratorText = "";
    public String FractionalDenominatorText = "";
    public MarkingPlannedStatus PlannedStatus = MarkingPlannedStatus.Sold;
    public boolean NotSendToServer;
    public boolean WaitForResult = true;
    private int ShiftNumber;
    /** null — isProcessed не передавать. */
    public Boolean IsProcessed;
    private BigDecimal MarkingQuantity = BigDecimal.ONE;
    private int FractionalQuantityNumerator;
    private int FractionalQuantityDenominator;

    /**
     * Проверяет поля, которые нужны запросу {@code item}, и разбирает числа и даты.
     *
     * @return null — всё в порядке, иначе текст ошибки.
     */
    public String TryRead(ExampleItem item) {
        if (Address.strip().length() == 0)
            return "Укажите адрес сервера ККМ (хост:порт).";

        if (item.Uses("documentId") && !item.DocumentIdOptional && DocumentId.strip().length() == 0)
            return "Укажите Id документа.";

        if (item.Uses("filePath") && FilePath.strip().length() == 0)
            return "Укажите путь к файлу картинки (BMP/PNG).";

        if (item.Uses("pool") && Pool.strip().length() == 0)
            return "Укажите имя пула.";

        CheckNumber = 0;
        if (item.Uses("checkNumber")) {
            var number = TryParseInt(CheckNumberText.strip());
            if (number == null || number <= 0)
                return "Укажите номер фискального документа — целое число больше 0.";
            CheckNumber = number;
        }

        // Сумму не валидируем здесь: пустая/нулевая уйдёт на Сервер ККМ, ошибку смотрим в ErrorCode.
        CashAmount = BigDecimal.ZERO;
        if (item.Uses("cashAmount") && CashAmountText.strip().length() > 0) {
            var amount = TryParseDecimal(CashAmountText);
            if (amount == null)
                return "Сумма должна быть числом, напр. 1000 или 150,50.";
            CashAmount = amount;
        }

        // Guid обязателен только там, где его передают в запрос (ConfirmKM). После RequestKM поле заполняется само.
        if (item.Uses("guid") && !item.GuidOptional && Guid.strip().length() == 0)
            return "Укажите Guid из проверки кода маркировки (RequestKM).";

        // shift необязателен для списков: пусто — не передаём.
        ShiftNumber = 0;
        if (item.Uses("shiftNumber") && ShiftNumberText.strip().length() > 0) {
            var shift = TryParseInt(ShiftNumberText.strip());
            if (shift == null || shift <= 0)
                return "Номер смены — целое число больше 0 (или пусто, чтобы не фильтровать).";
            ShiftNumber = shift;
        }

        // Код маркировки и количество не блокируем: пустые значения проверит Сервер ККМ.
        MarkingQuantity = BigDecimal.ONE;
        if (item.Uses("markingQuantity") && MarkingQuantityText.strip().length() > 0) {
            var quantity = TryParseDecimal(MarkingQuantityText);
            if (quantity == null)
                return "Количество должно быть числом, напр. 1 или 0,5.";
            MarkingQuantity = quantity;
        }

        FractionalQuantityNumerator = 0;
        FractionalQuantityDenominator = 0;
        if (item.Uses("fractionalQuantityNumerator") || item.Uses("fractionalQuantityDenominator")) {
            var numerator = TryParseOptionalInt(FractionalNumeratorText);
            var denominator = TryParseOptionalInt(FractionalDenominatorText);
            if (numerator == null || denominator == null)
                return "Числитель и знаменатель дробного количества — целые числа от 0 (или пусто).";
            FractionalQuantityNumerator = numerator;
            FractionalQuantityDenominator = denominator;
        }

        // from/to независимо необязательны (changelog 4.0.70.1116): пусто — параметр не уходит.
        From = null;
        To = null;
        if (item.Uses("fromDate") || item.Uses("toDate")) {
            var from = TryParseOptionalDate(FromText, "с");
            if (from.Error() != null)
                return from.Error();
            var to = TryParseOptionalDate(ToText, "по");
            if (to.Error() != null)
                return to.Error();
            if (from.Date() != null && to.Date() != null && from.Date().isAfter(to.Date()))
                return "Дата «с» позже даты «по».";
            From = from.Date();
            To = to.Date();
        }

        return null;
    }

    /**
     * Подставляет параметры панели в пример и в коннектор.
     */
    public void ApplyTo(Sample sample, SkkmConnector connector) {
        connector.Clear();
        connector.Address = Address.strip();
        connector.Token = Token.strip();
        connector.FromDate = From != null ? From : SkkmConnector.DateTimeMinValue;
        connector.ToDate = To != null ? To : SkkmConnector.DateTimeMinValue;
        connector.IsProcessed = IsProcessed;

        sample.connector = connector;
        sample.deviceName = Device.strip();
        sample.cashierName = Cashier.strip();
        sample.cashierVatin = CashierVatin.strip();
        sample.documentId = DocumentId.strip();
        sample.filePath = FilePath.strip();
        sample.pool = Pool.strip();
        sample.checkNumber = CheckNumber;
        sample.cashAmount = CashAmount;
        sample.guid = Guid.strip();
        sample.confirmationType = ConfirmationType;
        sample.codes = Codes.strip();
        sample.shiftNumber = ShiftNumber;
        sample.isProcessed = IsProcessed;
        sample.markingCode = MarkingCode.strip();
        sample.markingQuantity = MarkingQuantity;
        sample.measureOfQuantity = MeasureOfQuantity;
        sample.fractionalQuantityNumerator = FractionalQuantityNumerator;
        sample.fractionalQuantityDenominator = FractionalQuantityDenominator;
        sample.plannedStatus = PlannedStatus;
        sample.notSendToServer = NotSendToServer;
        sample.waitForResult = WaitForResult;
        sample.fromDate = From != null ? From : SkkmConnector.DateTimeMinValue;
        sample.toDate = To != null ? To : SkkmConnector.DateTimeMinValue;
    }

    private static Integer TryParseInt(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    // Число с точкой или запятой, пробелы между разрядами допустимы. Не число — null.
    private static BigDecimal TryParseDecimal(String text) {
        try {
            return new BigDecimal(text.strip().replace(" ", "").replace(',', '.'));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    // Пусто — 0; целое от 0 — само число; иначе null.
    private static Integer TryParseOptionalInt(String text) {
        var trimmed = text.strip();
        if (trimmed.length() == 0)
            return 0;
        var value = TryParseInt(trimmed);
        return value != null && value >= 0 ? value : null;
    }

    // Результат разбора даты: дата (null — не задана) или текст ошибки.
    private record DateResult(LocalDateTime Date, String Error) {
    }

    /** Пустая строка — null (параметр не уйдёт в запрос). */
    private static DateResult TryParseOptionalDate(String text, String label) {
        var value = text.strip();
        if (value.length() == 0)
            return new DateResult(null, null);

        for (var format : DateFormats) {
            try {
                return new DateResult(LocalDate.parse(value, format).atStartOfDay(), null);
            } catch (DateTimeParseException e) {
                // следующий формат
            }
        }

        return new DateResult(null, "Укажите дату «" + label + "» в формате дд.мм.гггг (или оставьте пустым).");
    }
}
