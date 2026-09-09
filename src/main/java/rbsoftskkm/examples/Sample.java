package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

import java.time.LocalDate;

/**
 * Environment запроса (как переменные Bruno слева). Хост, порт и токен
 * подставляются в сессию; касса и кассир — в тело запроса в коде примера.
 * Порт Examples/Sample.cs.
 */
public class Sample {

    public SkkmConnector kkm;

    /** Имя ККМ, {{SKKMDEVICE}}. */
    public String deviceName = "";

    /** Имя кассира из панели подключения. */
    public String cashierName = "";

    /** ИНН кассира из панели подключения. */
    public String cashierVatin = "";

    /** Id документа (DocId). Тот же идентификатор в очереди называется taskId. */
    public String documentId = "";

    /** Начало периода (from) из панели подключения. */
    public LocalDate fromDate;

    /** Конец периода (to) из панели подключения. */
    public LocalDate toDate;
}
