package rbsoftskkm.examples;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

public class PrintCheckCorrection105Async extends Sample {
    public static final String GroupPath = "Работа с ККМ|Корректировочные чеки|Корректировки ФФД 1.0.5";
    public static final String Title = "Асинхронная печать коррекции 1.0.5";
    public static final boolean DocumentIdOptional = true;

    public SkkmConnector PostPrintCheckCorrection105Async() {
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

        // Id документа для повторной печати (необязательно, задаётся после NewCheck): если чек
        // с таким DocId уже есть, сервер новый не создаст, а напечатает его повторно.
        if (documentId.length() > 0)
            // Идентификатор документа (DocId) — из прошлого вызова:
            connector.setDocId(documentId);

        // Основание коррекции (теги 1173–1177 ФФД 1.0.5):
        connector.CorrectionDataType = CorrectionTypes.OnOwn; // самостоятельно (без предписания ФНС); ByPrescription — по предписанию
        connector.CorrectionDataDate = LocalDateTime.of(2026, 10, 11, 15, 30, 0); // дата совершения корректируемого расчёта
        connector.CorrectionDataNumber = "0"; // номер предписания налогового органа; «0» — без предписания
        connector.AdditionalAttribute = "2474536032";

        connector.Cash = new BigDecimal("100"); // сумма наличными (итог коррекции)

        // Сумма НДС по ставке 20%. Остальные ставки: SumTaxNone, SumTax0, SumTax5, SumTax105,
        // SumTax7, SumTax107, SumTax10, SumTax110, SumTax18, SumTax118, SumTax120, SumTax22, SumTax122.
        // Позиции в чек коррекции ФФД 1.0.5 не передаются.
        connector.SumTax20 = new BigDecimal("16.67");
        if (connector.PrintCheckCorrection105Async().join()) {
            System.out.println("Идентификатор документа: " + connector.getDocId());
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);



        return connector;
    }
}
