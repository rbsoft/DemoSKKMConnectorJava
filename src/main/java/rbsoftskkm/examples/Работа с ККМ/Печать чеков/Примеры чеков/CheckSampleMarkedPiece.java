package rbsoftskkm.examples;

import java.math.BigDecimal;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

/** Штучный маркированный товар без отраслевого реквизита: КМ, GTIN, StampType — как в демо 1С. */
public class CheckSampleMarkedPiece extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Штучная маркировка";
    public static final int SortOrder = 24;

    public SkkmConnector PostCheckSampleMarkedPiece() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира (необязательно):
        connector.CashierVatin = cashierVatin;
        // NewCheck — очищает предыдущий чек и задаёт тип операции, систему налогообложения
        // CheckType.Sale — приход.
        // TaxSystem.Osn — ОСН (общая).
        connector.NewCheck(CheckType.Sale, TaxSystem.Osn);

        var row = connector.AddPosition(
            "Пачка сигарет",
            new BigDecimal("1"),
            new BigDecimal("1770"), // цена = МРЦ 1770 ₽ из кода маркировки (тег 8005)
            new BigDecimal("1770"),
            TaxRate.Vat0, // ставка НДС 0%
            SignCalculationObject.MarkedWithCode, // товар с маркировкой с кодом (33)
            SignMethodCalculation.FullPayment, // полный расчёт
            MeasureOfQuantity.Piece); // штуки
        // Код марки в формате Base64
        row.Cis_Base64 = "MDEwNDYyOTMwODg3NzA0NDIxRHprY1dxUx04MDA1MTc3MDAwHTkzZEdWeg==";
        row.GTIN = "04629308877044"; // GTIN
        row.StampType = "05"; // тип маркировки

        connector.Cash = new BigDecimal("1770"); // сумма наличными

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
