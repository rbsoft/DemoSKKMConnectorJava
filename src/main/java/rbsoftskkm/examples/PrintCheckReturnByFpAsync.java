package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class PrintCheckReturnByFpAsync extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Асинхронная печать чека возврата по ФП";

    public SkkmConnector PostPrintCheckReturnByFpAsync() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.SaleReturn;
        kkm.TaxVariant = TaxSystem.ОСН;
        kkm.Electronically = false;
        kkm.AdditionalAttribute = "1775661887";

        Customer customer = new Customer();
        customer.Info = "ООО 'Рога и Копыта'";
        customer.Email = "kuznicov@mail.ru";
        customer.Vatin = "500100732259";
        kkm.Customer = customer;

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("90");
        payments.ElectronicPayment = BigDecimal.ZERO;
        payments.AdvancePayment = BigDecimal.ZERO;
        payments.Credit = BigDecimal.ZERO;
        payments.CashProvision = BigDecimal.ZERO;
        kkm.Payments = payments;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Бутылка с водой 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("73.18");
        fiscalLine.Sum = new BigDecimal("73.18");
        fiscalLine.DiscountSum = BigDecimal.ZERO;
        fiscalLine.Department = 1;
        fiscalLine.Tax = "20";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Service;
        kkm.Positions.add(fiscalLine);

        kkm.PrintCheckAsync();

        return kkm;
    }
}
