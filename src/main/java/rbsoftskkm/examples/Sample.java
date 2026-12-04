package rbsoftskkm.examples;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.KmConfirmationType;
import rbsoftskkm.dto.enums.MarkingPlannedStatus;
import rbsoftskkm.dto.enums.MeasureOfQuantity;

/**
 * Хост, порт и токен подставляются в сессию; имя касса и кассир — в тело запроса в коде примера.
 */
public class Sample {
    public SkkmConnector connector;

    /** Имя ККМ, {{SKKMDEVICE}}. */
    public String deviceName = "";

    /** Имя кассира из панели подключения. */
    public String cashierName = "";

    /** ИНН кассира из панели подключения. */
    public String cashierVatin = "";

    /** Id документа (DocId). Тот же идентификатор в очереди называется taskId. */
    public String documentId = "";

    /** Начало периода (from) из панели. DateTimeMinValue — from в запрос не уходит. */
    public LocalDateTime fromDate = SkkmConnector.DateTimeMinValue;

    /** Конец периода (to) из панели. DateTimeMinValue — to в запрос не уходит. */
    public LocalDateTime toDate = SkkmConnector.DateTimeMinValue;

    /** Путь к файлу картинки (BMP/PNG) из панели подключения. Проверку формата делает коннектор. */
    public String filePath = "";

    /** Имя пула ККТ из панели подключения. */
    public String pool = "";

    /** Номер фискального документа (ФД) из панели подключения. */
    public int checkNumber;

    /** Сумма внесения / выемки из панели подключения. */
    public BigDecimal cashAmount = BigDecimal.ZERO;

    /** Guid из проверки кода маркировки (RequestKM). */
    public String guid = "";

    /** Признак подтверждения кода маркировки. */
    public KmConfirmationType confirmationType = KmConfirmationType.Included;

    /** Коды маркировки через запятую. */
    public String codes = "";

    /** Номер смены из панели. 0 — shift в запрос не уходит. */
    public int shiftNumber;

    /** Фильтр isProcessed из панели. null — параметр не уходит. */
    public Boolean isProcessed;

    /** Код маркировки в Base64 для проверки (RequestKM). */
    public String markingCode = "";

    /** Количество товара с кодом маркировки. */
    public BigDecimal markingQuantity = BigDecimal.ONE;

    /** Мера количества (таблица 114 ФФД). */
    public MeasureOfQuantity measureOfQuantity = MeasureOfQuantity.Piece;

    /** Числитель дробного количества. */
    public int fractionalQuantityNumerator;

    /** Знаменатель дробного количества. */
    public int fractionalQuantityDenominator;

    /** Планируемый статус товара (таблица 105 ФФД). */
    public MarkingPlannedStatus plannedStatus = MarkingPlannedStatus.Sold;

    /** Не отправлять результат проверки на сервер ОИСМ (RequestKM). */
    public boolean notSendToServer;

    /** Ждать ответа ОИСМ (RequestKM). */
    public boolean waitForResult;
}
