package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample30 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Позиция с акцизом, страной происхождения, таможенной декларацией и скидкой";

    public SkkmConnector PostCheckSample30() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Сигареты";
        fiscalLine.ProductCode = "2402 20 900 0";
        fiscalLine.Quantity = new BigDecimal("2");
        fiscalLine.Price = new BigDecimal("50");
        fiscalLine.Sum = new BigDecimal("90");
        fiscalLine.DiscountSum = new BigDecimal("10");
        fiscalLine.Department = 1;
        fiscalLine.Tax = "20";
        fiscalLine.TaxSum = new BigDecimal("15");
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.ExcisableGoods;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine.ExciseAmount = new BigDecimal("5.5");
        fiscalLine.CountryOfOrigin = "643";
        fiscalLine.CustomsDeclaration = "10009100/220211/0001122";
        fiscalLine.AdditionalAttribute = "Доп. реквизит";
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("90.0");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
