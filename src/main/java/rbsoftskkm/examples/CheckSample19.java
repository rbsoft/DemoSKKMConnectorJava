package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample19 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Дробное количество маркированного товара";

    public SkkmConnector PostCheckSample19() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.УСН;

        Customer customer = new Customer();
        customer.Info = "ООО 'Рога и Копыта'";
        customer.Vatin = "500100732259";
        customer.Email = "kuznicov@mail.ru";
        kkm.Customer = customer;

        Marking marking = new Marking();
        marking.Gs1m = "MDEwNDYwNzAxMDM1MDI0NjIxNURzPkpSak5FIWpaIR05M2RHVno=";

        FractionalQuantity fractionalQuantity = new FractionalQuantity();
        fractionalQuantity.Numerator = 1;
        fractionalQuantity.Denominator = 208;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Бутылка с водой 1л.";
        fiscalLine.Quantity = new BigDecimal("1.234");
        fiscalLine.Price = new BigDecimal("750.0");
        fiscalLine.Sum = new BigDecimal("750.0");
        fiscalLine.Department = 2;
        fiscalLine.Tax = "20";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine.MeasurementUnit = "0";
        fiscalLine.Marking = marking;
        fiscalLine.Fractional = fractionalQuantity;
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("750.0");
        payments.ElectronicPayment = new BigDecimal("0.0");
        payments.AdvancePayment = new BigDecimal("0.0");
        payments.Credit = new BigDecimal("0.0");
        payments.CashProvision = new BigDecimal("0.0");
        kkm.Payments = payments;

        kkm.PrintCheck();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
