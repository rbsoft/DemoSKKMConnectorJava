package rbsoftskkm.examples;

import java.math.BigDecimal;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

/** Маркированный товар с отраслевым реквизитом на позиции (теги 1262–1265). */
public class CheckSample59 extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Маркировка + отраслевой";
    public static final int SortOrder = 27;

    public SkkmConnector PostCheckSample59() {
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

        // Пачка сигарет + отраслевой реквизит на позиции (не на чеке).
        var row = connector.AddPosition(
            "Пачка сигарет",
            new BigDecimal("1"),
            new BigDecimal("150"),
            new BigDecimal("150"),
            TaxRate.Vat0, // ставка НДС 0%
            SignCalculationObject.MarkedWithCode, // признак предмета — товар с маркировкой с кодом (33)
            SignMethodCalculation.FullPayment, // полный расчёт
            MeasureOfQuantity.Piece); // мера — штуки
        // Код марки в формате Base64
        row.Cis_Base64 = "MDQ2MDE2NTMwMzU4MjlIO2RWKWJGQUNWVWRHVno=";
        // Идентификатор ФОИВ (тег 1262)
        row.IndustryAttributeIdentifierFoiv = "030";
        // Дата документа-основания
        row.IndustryAttributeDocumentDate = "21.11.2023";
        // Номер документа-основания
        row.IndustryAttributeDocumentNumber = "1944";
        // Значение отраслевого реквизита (тег 1265)
        row.IndustryAttributeAttributeValue = "UUID=8f3a9d1c-7e2b-4a5f-9c8d-1e2f3a4b5c6d&Time=1746530733410";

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
