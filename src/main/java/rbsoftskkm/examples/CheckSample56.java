package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample56 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "512 некорректный код маркировки - Код маркировки заблокирован по постановлению";

    public SkkmConnector PostCheckSample56() {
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
        fiscalLine.Quantity = new BigDecimal("0.353");
        fiscalLine.Price = new BigDecimal("200");
        fiscalLine.Sum = new BigDecimal("70.6");
        fiscalLine.Tax = "10";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine.MeasurementUnit = "11";
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Kilogram;
        fiscalLine.Marking = marking;
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("70.6");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
