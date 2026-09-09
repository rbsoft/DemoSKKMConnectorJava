package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample36 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Все признаки способа расчета";

    public SkkmConnector PostCheckSample36() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Предоплата 100%";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("10");
        fiscalLine.Sum = new BigDecimal("10.0");
        fiscalLine.Tax = "none";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPrepayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine);

        FiscalLine fiscalLine2 = new FiscalLine();
        fiscalLine2.Name = "Предоплата";
        fiscalLine2.Quantity = BigDecimal.ONE;
        fiscalLine2.Price = new BigDecimal("10");
        fiscalLine2.Sum = new BigDecimal("10.0");
        fiscalLine2.Tax = "none";
        fiscalLine2.TaxSum = BigDecimal.ZERO;
        fiscalLine2.SignMethodCalculation = SignMethodCalculation.PartialPrepayment;
        fiscalLine2.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine2.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine2);

        FiscalLine fiscalLine3 = new FiscalLine();
        fiscalLine3.Name = "Аванс";
        fiscalLine3.Quantity = BigDecimal.ONE;
        fiscalLine3.Price = new BigDecimal("10");
        fiscalLine3.Sum = new BigDecimal("10.0");
        fiscalLine3.Tax = "none";
        fiscalLine3.TaxSum = BigDecimal.ZERO;
        fiscalLine3.SignMethodCalculation = SignMethodCalculation.Advance;
        fiscalLine3.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine3.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine3);

        FiscalLine fiscalLine4 = new FiscalLine();
        fiscalLine4.Name = "Полный расчёт";
        fiscalLine4.Quantity = BigDecimal.ONE;
        fiscalLine4.Price = new BigDecimal("10");
        fiscalLine4.Sum = new BigDecimal("10.0");
        fiscalLine4.Tax = "none";
        fiscalLine4.TaxSum = BigDecimal.ZERO;
        fiscalLine4.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine4.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine4.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine4);

        FiscalLine fiscalLine5 = new FiscalLine();
        fiscalLine5.Name = "Частичный расчёт";
        fiscalLine5.Quantity = BigDecimal.ONE;
        fiscalLine5.Price = new BigDecimal("10");
        fiscalLine5.Sum = new BigDecimal("10.0");
        fiscalLine5.Tax = "none";
        fiscalLine5.TaxSum = BigDecimal.ZERO;
        fiscalLine5.SignMethodCalculation = SignMethodCalculation.PartialPaymentAndCredit;
        fiscalLine5.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine5.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine5);

        FiscalLine fiscalLine6 = new FiscalLine();
        fiscalLine6.Name = "Передача в кредит";
        fiscalLine6.Quantity = BigDecimal.ONE;
        fiscalLine6.Price = new BigDecimal("10");
        fiscalLine6.Sum = new BigDecimal("10.0");
        fiscalLine6.Tax = "none";
        fiscalLine6.TaxSum = BigDecimal.ZERO;
        fiscalLine6.SignMethodCalculation = SignMethodCalculation.CreditTransfer;
        fiscalLine6.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine6.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine6);

        FiscalLine fiscalLine7 = new FiscalLine();
        fiscalLine7.Name = "Оплата кредита";
        fiscalLine7.Quantity = BigDecimal.ONE;
        fiscalLine7.Price = new BigDecimal("10");
        fiscalLine7.Sum = new BigDecimal("10.0");
        fiscalLine7.Tax = "none";
        fiscalLine7.TaxSum = BigDecimal.ZERO;
        fiscalLine7.SignMethodCalculation = SignMethodCalculation.CreditPayment;
        fiscalLine7.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine7.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine7);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("70.0");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
