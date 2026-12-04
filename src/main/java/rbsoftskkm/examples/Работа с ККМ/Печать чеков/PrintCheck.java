package rbsoftskkm.examples;

import java.math.BigDecimal;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

public class PrintCheck extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков";
    public static final String Title = "Печать чека (базовый)";
    public static final int SortOrder = 0;

    public SkkmConnector PostPrintCheck() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира (необязательно):
        connector.CashierVatin = cashierVatin;
        // NewCheck — очищает предыдущий чек и задаёт тип операции, систему налогообложения
        // CheckType.Sale задаёт чеку тип операции «приход».
        // TaxSystem.Osn задаёт чеку систему налогообложения ОСН (общая).
        connector.NewCheck(CheckType.Sale, TaxSystem.Osn);

        // Добавляем позицию в чек: товар, полная оплата, 1 шт. × 150 ₽ = 150 ₽.
        connector.AddPosition("Кофе американо", new BigDecimal("1"), new BigDecimal("150"), new BigDecimal("150"), TaxRate.Vat20,
            SignCalculationObject.Goods, // предмет расчёта — товар
            SignMethodCalculation.FullPayment); // способ расчёта — полный расчёт
        connector.Cash = new BigDecimal("150"); // сумма наличными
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
