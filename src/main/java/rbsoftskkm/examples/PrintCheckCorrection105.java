package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class PrintCheckCorrection105 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Корректировочные чеки|Корректировки ФФД 1.0.5";
    public static final String Title = "Печать чека коррекции 1.0.5";

    public SkkmConnector PostPrintCheckCorrection105() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.CorrectionSale;
        kkm.TaxVariant = TaxSystem.ОСН;

        CorrectionData correctionData = new CorrectionData();
        correctionData.Type = CorrectionTypes.Самостоятельно;
        correctionData.Description = "Основание коррекции";
        correctionData.Date = LocalDate.now().atStartOfDay();
        kkm.CorrectionData = correctionData;

        Correction105Taxes correction105Taxes = new Correction105Taxes();
        correction105Taxes.SumTax20 = new BigDecimal("16.67");
        kkm.Correction105Taxes = correction105Taxes;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Товар по коррекции 1.05";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("100");
        fiscalLine.Sum = new BigDecimal("100");
        fiscalLine.Tax = "20";
        fiscalLine.TaxSum = new BigDecimal("16.67");
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("100");
        kkm.Payments = payments;

        kkm.PrintCheckCorrection105();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
