package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class PrintCheckReturnAdvance extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Печать чека возврата аванса";

    public SkkmConnector PostPrintCheckReturnAdvance() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.Electronically = false;
        kkm.PaymentType = CheckType.SaleReturn;
        kkm.TaxVariant = TaxSystem.УСНД_Р;

        Customer customer = new Customer();
        customer.Info = "ООО 'Рога и Копыта'";
        customer.Vatin = "500100732259";
        customer.Email = "kuznicov@mail.ru";
        kkm.Customer = customer;

        Payments payments = new Payments();
        payments.AdvancePayment = new BigDecimal("10");
        payments.Cash = BigDecimal.ZERO;
        payments.CashProvision = BigDecimal.ZERO;
        payments.Credit = BigDecimal.ZERO;
        payments.ElectronicPayment = BigDecimal.ZERO;
        kkm.Payments = payments;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Бутылка с водой 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("10");
        fiscalLine.Sum = new BigDecimal("10");
        fiscalLine.DiscountSum = BigDecimal.ZERO;
        fiscalLine.Department = 2;
        fiscalLine.Tax = "120";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.Advance;
        fiscalLine.SignCalculationObject = SignCalculationObject.Advance;
        kkm.Positions.add(fiscalLine);

        kkm.PrintCheck();

        return kkm;
    }
}
