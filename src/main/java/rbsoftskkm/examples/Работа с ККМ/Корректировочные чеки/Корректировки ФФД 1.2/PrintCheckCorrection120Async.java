package rbsoftskkm.examples;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

public class PrintCheckCorrection120Async extends Sample {
    public static final String GroupPath = "Работа с ККМ|Корректировочные чеки|Корректировки ФФД 1.2";
    public static final String Title = "Асинхронная печать коррекции 1.2";

    public SkkmConnector PostPrintCheckCorrection120Async() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира:
        connector.CashierVatin = cashierVatin;
        // NewCheck — очищает предыдущий чек и задаёт тип операции, систему налогообложения
        // CheckType.CorrectionSale задаёт чеку тип операции «коррекция прихода».
        // TaxSystem.Osn задаёт чеку систему налогообложения ОСН (общая).
        connector.NewCheck(CheckType.CorrectionSale, TaxSystem.Osn);

        // Основание коррекции для ФФД 1.2:
        connector.CorrectionDataType = CorrectionTypes.OnOwn; // самостоятельно (без предписания ФНС); ByPrescription — по предписанию
        connector.CorrectionDataDate = LocalDateTime.of(2026, 10, 11, 0, 0); // дата корректируемого расчёта
        connector.CorrectionDataNumber = "0"; // номер предписания; «0» — без предписания ФНС
        connector.CorrectionDataDescription = "Коррекция выручки"; // содержание основания

        connector.AddPosition("Коррекция", new BigDecimal("1"), new BigDecimal("120"), new BigDecimal("120"), TaxRate.None, // без НДС
            SignCalculationObject.Goods, // предмет расчёта — товар
            SignMethodCalculation.FullPayment, // полный расчёт
            MeasureOfQuantity.Piece); // штуки

        connector.Cash = new BigDecimal("120"); // сумма наличными
        if (connector.PrintCheckCorrection120Async().join()) {
            System.out.println("Идентификатор документа: " + connector.getDocId());
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);



        return connector;
    }
}
