package rbsoftskkm.examples;

import java.math.BigDecimal;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

/**
 * СНО задаётся на весь чек — разные системы нельзя смешать в одном запросе.
 * Этот пример: ЕНВД.
 */
public class CheckSample26 extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "ЕНВД";
    public static final int SortOrder = 13;

    public SkkmConnector PostCheckSample26() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира (необязательно):
        connector.CashierVatin = cashierVatin;
        // NewCheck — очищает предыдущий чек и задаёт тип операции, систему налогообложения
        // CheckType.Sale задаёт чеку тип операции «приход».
        // TaxSystem.Envd задаёт чеку систему налогообложения ЕНВД.
        connector.NewCheck(CheckType.Sale, TaxSystem.Envd);
        // Добавляем позицию в чек (СНО уже задана в NewCheck — ЕНВД).
        var line1 = connector.AddPosition("Вода 1л.",
            new BigDecimal("1"),
            new BigDecimal("30"),
            new BigDecimal("30"),
            TaxRate.None, // без НДС
            SignCalculationObject.Goods, // предмет расчёта — товар
            SignMethodCalculation.FullPayment, // способ расчёта — полный расчёт
            MeasureOfQuantity.Piece); // мера количества — штуки
        line1.TaxSum = new BigDecimal("0"); // сумма НДС по строке
        connector.Cash = new BigDecimal("30"); // сумма наличными
        if (connector.PrintCheck().join()) {

            System.out.println("Идентификатор документа: " + connector.getDocId());
            System.out.println("Время операции: " + connector.ServerTime);
            System.out.println("Адрес сайта уполномоченного органа(ФНС) в сети «Интернет»: " + connector.FnFnsUrl);
            System.out.println("Серийный номер фискального накопителя: " + connector.FnSerialNumber);
            System.out.println("Регистрационный номер ККТ: " + connector.RnNumber);
            System.out.println("Номер смены: " + connector.ShiftNumber);
            System.out.println("Номер чека: " + connector.CheckNumber);
            System.out.println("Дата и время документа по часам ФН: " + connector.FiscalDatetime);
            System.out.println("ФП чека: " + connector.FiscalSign);



        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
