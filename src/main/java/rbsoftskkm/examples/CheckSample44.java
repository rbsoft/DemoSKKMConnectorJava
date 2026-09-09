package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample44 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Возврат с дополнительным реквизитом";

    public SkkmConnector PostCheckSample44() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.SaleReturn;
        kkm.TaxVariant = TaxSystem.ОСН;
        kkm.AdditionalAttribute = "1352614355";

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Вода 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("101");
        fiscalLine.Sum = new BigDecimal("101.0");
        fiscalLine.Tax = "0";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("101.0");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
