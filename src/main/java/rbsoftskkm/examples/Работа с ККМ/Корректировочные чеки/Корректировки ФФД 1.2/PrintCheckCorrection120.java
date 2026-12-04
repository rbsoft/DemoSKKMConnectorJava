package rbsoftskkm.examples;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

public class PrintCheckCorrection120 extends Sample {
    public static final String GroupPath = "Работа с ККМ|Корректировочные чеки|Корректировки ФФД 1.2";
    public static final String Title = "Коррекция прихода 1.2";

    public SkkmConnector PostPrintCheckCorrection120() {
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

        // Основание коррекции для ФФД 1.2 (позиции в чеке обязательны):
        connector.CorrectionDataType = CorrectionTypes.OnOwn; // самостоятельно (без предписания ФНС); ByPrescription — по предписанию
        connector.CorrectionDataDate = LocalDateTime.of(2026, 10, 11, 0, 0); // дата корректируемого расчёта
        connector.CorrectionDataNumber = "0"; // номер предписания
        connector.CorrectionDataDescription = "Коррекция выручки"; // содержание основания (текст для ФН)

        // Позиция чека коррекции — передаётся в ОФД вместе с суммой оплаты:
        connector.AddPosition("Коррекция", new BigDecimal("1"), new BigDecimal("120"), new BigDecimal("120"), TaxRate.None, // без НДС
            SignCalculationObject.Goods, // предмет расчёта — товар
            SignMethodCalculation.FullPayment, // полный расчёт
            MeasureOfQuantity.Piece); // штуки

        connector.Cash = new BigDecimal("120"); // сумма наличными

        // Печатаем чек коррекции:
        if (connector.PrintCheckCorrection120().join()) {
            System.out.println("Идентификатор документа: " + connector.getDocId());
            System.out.println("Время операции: " + connector.ServerTime);
            System.out.println("Адрес сайта уполномоченного органа (ФНС) в сети «Интернет»: " + connector.FnFnsUrl);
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
