package rbsoftskkm.examples;

import java.math.BigDecimal;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

/** Одна позиция и все виды оплаты в одном чеке (сумма 100 ₽ по 20 ₽ на каждый вид). */
public class CheckSample11 extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Смешанная оплата";
    public static final int SortOrder = 9;

    public SkkmConnector PostCheckSample11() {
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
        // Добавляем одну позицию — на неё ниже разнесены все виды оплаты.
        var line1 = connector.AddPosition("Вода 1л.",
            new BigDecimal("1"),
            new BigDecimal("100"),
            new BigDecimal("100.0"),
            TaxRate.None, // без НДС
            SignCalculationObject.Goods, // предмет расчёта — товар
            SignMethodCalculation.FullPayment, // полный расчёт
            MeasureOfQuantity.Piece); // штуки
        line1.TaxSum = new BigDecimal("0"); // сумма НДС по строке
        // Виды оплаты в одном чеке (сумма всех = сумме чека 100 ₽):
        connector.Cash = new BigDecimal("20"); // наличными
        connector.ElectronicPayment = new BigDecimal("20"); // безналичными
        connector.AdvancePayment = new BigDecimal("20"); // предоплатой (зачёт аванса)
        connector.Credit = new BigDecimal("20"); // постоплатой (в кредит)
        connector.CashProvision = new BigDecimal("20"); // встречным предоставлением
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
