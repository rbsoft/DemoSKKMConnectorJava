package rbsoftskkm.examples;

import java.math.BigDecimal;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

/**
 * Частичное выбытие штучного маркированного товара (пачка, ФФД 1.2, тег 1291):
 * количество предмета расчёта = 1 (одна потребительская упаковка с КМ),
 * дробь числитель/знаменатель = сколько единиц из упаковки продаём / сколько единиц в упаковке.
 * Пример: 1/2 — половина упаковки. Числитель строго меньше знаменателя, оба ≠ 0.
 */
public class CheckSampleFractional extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Дробная маркировка";
    public static final int SortOrder = 26;

    public SkkmConnector PostCheckSampleFractional() {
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

        // Штучный маркированный товар: Quantity = 1 (упаковка с одним КМ),
        // частичная реализация — через FractionalQuantity (тег 1291), не через Quantity < 1.
        var row = connector.AddPosition(
            "Пачка сигарет",
            new BigDecimal("1"), // количество предмета расчёта — одна маркированная упаковка
            new BigDecimal("900"), // цена = МРЦ 900 ₽ из кода маркировки (тег 8005)
            new BigDecimal("900"),
            TaxRate.Vat20, // ставка НДС 20%
            SignCalculationObject.MarkedWithCode, // признак предмета — товар с маркировкой с кодом (33)
            SignMethodCalculation.FullPayment, // полный расчёт
            MeasureOfQuantity.Piece); // мера — штуки
        // Дробное количество маркированного товара (тег 1291): 1 из 2 единиц в упаковке
        row.FractionalQuantityNumerator = 1; // числитель (тег 1293) — сколько продаём
        row.FractionalQuantityDenominator = 2; // знаменатель (тег 1294) — единиц в упаковке с этим КМ
        // Код марки в формате Base64
        row.Cis_Base64 = "MDEwNDYyOTMwODg3NzA0NDIxRHprY1l0Mh04MDA1MDkwMDAwHTkzZEdWeg==";

        connector.Cash = new BigDecimal("900"); // сумма наличными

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
