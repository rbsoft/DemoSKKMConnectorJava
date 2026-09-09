package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample68 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Маркированный товар без указания типа маркировки";

    public SkkmConnector PostCheckSample68() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        Marking marking = new Marking();
        marking.Gtin = "04670540176099";
        marking.Code = "MDEwNDYwNzAxMDM1MDI0NjIxNURzPkpSak5FIWpaIR05M2RHVno=";

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Молоко 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("101");
        fiscalLine.Sum = new BigDecimal("101.0");
        fiscalLine.Tax = "0";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine.Marking = marking;
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("101.0");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
