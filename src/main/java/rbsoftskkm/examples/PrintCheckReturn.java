package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class PrintCheckReturn extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Печать чека возврата";

    public SkkmConnector PostPrintCheckReturn() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.SaleReturn;
        kkm.TaxVariant = TaxSystem.УСН;

        Customer customer = new Customer();
        customer.Info = "ООО 'Рога и Копыта'";
        customer.Email = "kuznicov@mail.ru";
        customer.Vatin = "500100732259";
        kkm.Customer = customer;

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("90");
        kkm.Payments = payments;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Бутылка с водой 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.MeasurementUnit = "шт";
        fiscalLine.Price = new BigDecimal("60");
        fiscalLine.Sum = new BigDecimal("60");
        fiscalLine.DiscountSum = BigDecimal.ZERO;
        fiscalLine.Department = 1;
        fiscalLine.Tax = "20";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPrepayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Advance;
        kkm.Positions.add(fiscalLine);

        FiscalLine fiscalLine2 = new FiscalLine();
        fiscalLine2.Name = "SIMTEK манжета переходная D50х32";
        fiscalLine2.Quantity = BigDecimal.ONE;
        fiscalLine2.MeasurementUnit = "шт";
        fiscalLine2.Price = new BigDecimal("21.85");
        fiscalLine2.Sum = new BigDecimal("21.85");
        fiscalLine2.DiscountSum = BigDecimal.ZERO;
        fiscalLine2.Department = 1;
        fiscalLine2.Tax = "none";
        fiscalLine2.TaxSum = BigDecimal.ZERO;
        fiscalLine2.SignMethodCalculation = SignMethodCalculation.FullPrepayment;
        fiscalLine2.SignCalculationObject = SignCalculationObject.Advance;
        kkm.Positions.add(fiscalLine2);

        kkm.PrintCheck();

        return kkm;
    }
}
