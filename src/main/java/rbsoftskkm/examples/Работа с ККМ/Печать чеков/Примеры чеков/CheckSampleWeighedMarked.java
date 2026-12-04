package rbsoftskkm.examples;

import java.math.BigDecimal;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

/** Измеряемый маркированный товар: сыр по весу (кг), КМ, без дробного количества 1291. */
public class CheckSampleWeighedMarked extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Сыр по весу";
    public static final int SortOrder = 25;

    public SkkmConnector PostCheckSampleWeighedMarked() {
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

        // Весовой маркированный товар: Quantity в кг, мера — килограмм (тег 2108 = 11).
        // FractionalQuantity не нужен — частичное выбытие штучной упаковки здесь не применяется.
        var row = connector.AddPosition(
            "Сыр",
            new BigDecimal("0.353"), // количество — 0,353 кг (тег 1023)
            new BigDecimal("900"), // цена за кг = МРЦ 900 ₽ из кода маркировки (тег 8005)
            new BigDecimal("317.7"),
            TaxRate.Vat0, // ставка НДС 0%
            SignCalculationObject.MarkedWithCode, // товар с маркировкой с кодом (33)
            SignMethodCalculation.FullPayment, // полный расчёт
            MeasureOfQuantity.Kilogram); // мера — килограмм
        // Код марки в формате Base64
        row.Cis_Base64 = "MDEwNDYxMDEzNjI4MDU3MTIxJTc5OERNJR04MDA1MDkwMDAwHTkzZEdWeg==";

        connector.Cash = new BigDecimal("317.7"); // сумма наличными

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
