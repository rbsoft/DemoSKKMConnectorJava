package rbsoftskkm.examples;

import java.math.BigDecimal;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

/** Приход (все штрихкоды) */
public class CheckSample40 extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Штрихкоды";
    public static final int SortOrder = 29;

    public SkkmConnector PostCheckSample40() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира:
        connector.CashierVatin = cashierVatin;
        connector.NewCheck(CheckType.Sale, TaxSystem.Osn);

        connector.AddPosition(
            "Вода 1л.",
            new BigDecimal("1"),
            new BigDecimal("1"),
            new BigDecimal("1"),
            TaxRate.Vat0,
            SignCalculationObject.Goods,
            SignMethodCalculation.FullPayment,
            MeasureOfQuantity.Piece);

        connector.AddBarcode(BarcodeType.QR, "aHR0cHM6Ly9zaG9wLnJ1L2NoZWNr", PrintAlignment.Center);
        connector.AddBarcode(BarcodeType.EAN13, "4601234567890", PrintAlignment.Center);
        connector.AddBarcode(BarcodeType.EAN8, "46012346", PrintAlignment.Center);
        connector.AddBarcode(BarcodeType.CODE128, "ABC-12345", PrintAlignment.Center);
        connector.AddBarcode(BarcodeType.CODE39, "CODE39-TEST", PrintAlignment.Center);
        connector.AddBarcode(BarcodeType.CODE93, "CODE93", PrintAlignment.Center);
        connector.AddBarcode(BarcodeType.PDF417, "pdf417-payload", PrintAlignment.Center);
        connector.AddBarcode(BarcodeType.UPCA, "012345678905", PrintAlignment.Center);
        connector.AddBarcode(BarcodeType.UPCE, "01234565", PrintAlignment.Center);
        connector.AddBarcode(BarcodeType.ITF, "1234567890", PrintAlignment.Center);
        connector.AddBarcode(BarcodeType.CODABAR, "A123456A", PrintAlignment.Center);
        connector.AddBarcode(BarcodeType.CODE32, "01234567", PrintAlignment.Center);

        connector.Cash = new BigDecimal("1");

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
