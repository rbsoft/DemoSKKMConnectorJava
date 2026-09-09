package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class PrintCheckCorrectionReturn extends Sample {

    public static final String GroupPath = "Работа с ККМ|Корректировочные чеки|Корректировки ФФД 1.2";
    public static final String Title = "Коррекция возврата 1.2";

    public SkkmConnector PostPrintCheckCorrectionReturn() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.CorrectionSaleReturn;
        kkm.TaxVariant = TaxSystem.ОСН;

        CorrectionData correctionData = new CorrectionData();
        correctionData.Type = CorrectionTypes.Самостоятельно;
        correctionData.Description = "Коррекция возврата прихода";
        correctionData.Date = LocalDate.now().atStartOfDay();
        kkm.CorrectionData = correctionData;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Товар по коррекции возврата";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("100");
        fiscalLine.Sum = new BigDecimal("100");
        fiscalLine.Tax = "20";
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("100");
        kkm.Payments = payments;

        kkm.PrintCheckCorrection120();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
