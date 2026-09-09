package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample01 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Продажа (базовый чек)";

    public SkkmConnector PostCheckSample01() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ЕНВД;

        Customer customer = new Customer();
        customer.Info = "ООО 'Рога и Копыта'";
        customer.Vatin = "500100732259";
        customer.Email = "kuznicov@mail.ru";
        kkm.Customer = customer;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Бутылка с водой 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("30");
        fiscalLine.Sum = new BigDecimal("30");
        fiscalLine.DiscountSum = BigDecimal.ZERO;
        fiscalLine.Department = 1;
        fiscalLine.Tax = "20";
        fiscalLine.TaxSum = new BigDecimal("5");
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine.MeasurementUnit = "11";
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("30");
        payments.ElectronicPayment = BigDecimal.ZERO;
        payments.AdvancePayment = BigDecimal.ZERO;
        payments.Credit = BigDecimal.ZERO;
        payments.CashProvision = BigDecimal.ZERO;
        kkm.Payments = payments;

        kkm.PrintCheck();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
