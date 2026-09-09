package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample31 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Коррекция цены при количестве 7 и сумме 10 рублей";

    public SkkmConnector PostCheckSample31() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Вода 1л.";
        fiscalLine.Quantity = new BigDecimal("7");
        fiscalLine.Price = new BigDecimal("1.43");
        fiscalLine.Sum = new BigDecimal("10.0");
        fiscalLine.Tax = "none";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("10.0");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
