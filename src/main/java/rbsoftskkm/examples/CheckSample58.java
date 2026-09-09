package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample58 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Два одинаковых кода маркировки в двух позициях";

    public SkkmConnector PostCheckSample58() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        Marking marking = new Marking();
        marking.Code = "MDEwNDYwMjIyMDAwNjU0OTIxNW9wRmNtSx05M2RHVno=";

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Сыр";
        fiscalLine.Quantity = new BigDecimal("0.2");
        fiscalLine.Price = new BigDecimal("300");
        fiscalLine.Sum = new BigDecimal("60.0");
        fiscalLine.Tax = "10";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine.MeasurementUnit = "11";
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Kilogram;
        fiscalLine.Marking = marking;
        kkm.Positions.add(fiscalLine);

        Marking marking2 = new Marking();
        marking2.Code = "MDEwNDYwMjIyMDAwNjU0OTIxNW9wRmNtSx05M2RHVno=";

        FiscalLine fiscalLine2 = new FiscalLine();
        fiscalLine2.Name = "Сыр";
        fiscalLine2.Quantity = new BigDecimal("0.15");
        fiscalLine2.Price = new BigDecimal("300");
        fiscalLine2.Sum = new BigDecimal("45.0");
        fiscalLine2.Tax = "10";
        fiscalLine2.TaxSum = BigDecimal.ZERO;
        fiscalLine2.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine2.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine2.MeasurementUnit = "11";
        fiscalLine2.MeasureOfQuantity = MeasureOfQuantity.Kilogram;
        fiscalLine2.Marking = marking2;
        kkm.Positions.add(fiscalLine2);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("105.0");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
