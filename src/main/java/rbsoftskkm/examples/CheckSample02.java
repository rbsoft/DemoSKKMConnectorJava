package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample02 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Подакцизный товар";

    public SkkmConnector PostCheckSample02() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.УСН;
        kkm.Electronically = true;

        Customer customer = new Customer();
        customer.Info = "ООО 'Рога и Копыта'";
        customer.Vatin = "500100732259";
        customer.Email = "kuznicov@mail.ru";
        kkm.Customer = customer;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Бутылка с водой 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("10");
        fiscalLine.Sum = new BigDecimal("10");
        fiscalLine.Department = 0;
        fiscalLine.Tax = "20";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.ExcisableGoods;
        fiscalLine.ExciseAmount = BigDecimal.ONE;
        kkm.Positions.add(fiscalLine);

        FiscalLine fiscalLine2 = new FiscalLine();
        fiscalLine2.Name = "Пиво";
        fiscalLine2.Quantity = new BigDecimal("3");
        fiscalLine2.Price = new BigDecimal("10.50");
        fiscalLine2.Sum = new BigDecimal("31.50");
        fiscalLine2.Department = 1;
        fiscalLine2.Tax = "20";
        fiscalLine2.TaxSum = BigDecimal.ZERO;
        fiscalLine2.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine2.SignCalculationObject = SignCalculationObject.ExcisableGoods;
        kkm.Positions.add(fiscalLine2);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("100.01");
        kkm.Payments = payments;

        kkm.PrintCheck();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
