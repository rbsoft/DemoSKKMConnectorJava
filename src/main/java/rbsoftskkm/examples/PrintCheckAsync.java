package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class PrintCheckAsync extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков";
    public static final String Title = "Асинхронная печать чека";
    public static final int SortOrder = 1;

    public SkkmConnector PostPrintCheckAsync() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ЕНВД;
        kkm.Electronically = false;

        Customer customer = new Customer();
        customer.Info = "ООО 'Рога и Копыта'";
        customer.Vatin = "500100732259";
        customer.Email = "kuznicov@mail.ru";
        kkm.Customer = customer;

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("30");
        payments.ElectronicPayment = BigDecimal.ZERO;
        payments.AdvancePayment = BigDecimal.ZERO;
        payments.Credit = BigDecimal.ZERO;
        payments.CashProvision = BigDecimal.ZERO;
        kkm.Payments = payments;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Бутылка с водой 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("30");
        fiscalLine.Sum = new BigDecimal("30");
        fiscalLine.DiscountSum = BigDecimal.ZERO;
        fiscalLine.Department = 1;
        fiscalLine.Tax = "0";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Service;
        fiscalLine.MeasurementUnit = "0";
        kkm.Positions.add(fiscalLine);

        FiscalLine fiscalLine2 = new FiscalLine();
        fiscalLine2.Name = "Бутылка с крышкой (пустая) 4л.";
        fiscalLine2.Quantity = BigDecimal.ONE;
        fiscalLine2.Price = new BigDecimal("30");
        fiscalLine2.Sum = new BigDecimal("30");
        fiscalLine2.DiscountSum = BigDecimal.ZERO;
        fiscalLine2.Department = 1;
        fiscalLine2.Tax = "20";
        fiscalLine2.TaxSum = new BigDecimal("5");
        fiscalLine2.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine2.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine2.MeasurementUnit = "11";
        fiscalLine2.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine2);

        kkm.PrintCheckAsync();

        return kkm;
    }
}
