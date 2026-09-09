package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample12 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Все ставки НДС";

    public SkkmConnector PostCheckSample12() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Товар без НДС";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("100");
        fiscalLine.Sum = new BigDecimal("100.0");
        fiscalLine.Tax = "none";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine);

        FiscalLine fiscalLine2 = new FiscalLine();
        fiscalLine2.Name = "Товар НДС 0%";
        fiscalLine2.Quantity = BigDecimal.ONE;
        fiscalLine2.Price = new BigDecimal("100");
        fiscalLine2.Sum = new BigDecimal("100.0");
        fiscalLine2.Tax = "0";
        fiscalLine2.TaxSum = BigDecimal.ZERO;
        fiscalLine2.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine2.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine2.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine2);

        FiscalLine fiscalLine3 = new FiscalLine();
        fiscalLine3.Name = "Товар НДС 5%";
        fiscalLine3.Quantity = BigDecimal.ONE;
        fiscalLine3.Price = new BigDecimal("100");
        fiscalLine3.Sum = new BigDecimal("100.0");
        fiscalLine3.Tax = "5";
        fiscalLine3.TaxSum = BigDecimal.ZERO;
        fiscalLine3.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine3.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine3.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine3);

        FiscalLine fiscalLine4 = new FiscalLine();
        fiscalLine4.Name = "Товар НДС 5/105";
        fiscalLine4.Quantity = BigDecimal.ONE;
        fiscalLine4.Price = new BigDecimal("100");
        fiscalLine4.Sum = new BigDecimal("100.0");
        fiscalLine4.Tax = "5/105";
        fiscalLine4.TaxSum = BigDecimal.ZERO;
        fiscalLine4.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine4.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine4.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine4);

        FiscalLine fiscalLine5 = new FiscalLine();
        fiscalLine5.Name = "Товар НДС 7%";
        fiscalLine5.Quantity = BigDecimal.ONE;
        fiscalLine5.Price = new BigDecimal("100");
        fiscalLine5.Sum = new BigDecimal("100.0");
        fiscalLine5.Tax = "7";
        fiscalLine5.TaxSum = BigDecimal.ZERO;
        fiscalLine5.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine5.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine5.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine5);

        FiscalLine fiscalLine6 = new FiscalLine();
        fiscalLine6.Name = "Товар НДС 7/107";
        fiscalLine6.Quantity = BigDecimal.ONE;
        fiscalLine6.Price = new BigDecimal("100");
        fiscalLine6.Sum = new BigDecimal("100.0");
        fiscalLine6.Tax = "7/107";
        fiscalLine6.TaxSum = BigDecimal.ZERO;
        fiscalLine6.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine6.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine6.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine6);

        FiscalLine fiscalLine7 = new FiscalLine();
        fiscalLine7.Name = "Товар НДС 10%";
        fiscalLine7.Quantity = BigDecimal.ONE;
        fiscalLine7.Price = new BigDecimal("100");
        fiscalLine7.Sum = new BigDecimal("100.0");
        fiscalLine7.Tax = "10";
        fiscalLine7.TaxSum = BigDecimal.ZERO;
        fiscalLine7.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine7.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine7.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine7);

        FiscalLine fiscalLine8 = new FiscalLine();
        fiscalLine8.Name = "Товар НДС 10/110";
        fiscalLine8.Quantity = BigDecimal.ONE;
        fiscalLine8.Price = new BigDecimal("100");
        fiscalLine8.Sum = new BigDecimal("100.0");
        fiscalLine8.Tax = "10/110";
        fiscalLine8.TaxSum = BigDecimal.ZERO;
        fiscalLine8.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine8.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine8.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine8);

        FiscalLine fiscalLine9 = new FiscalLine();
        fiscalLine9.Name = "Товар НДС 18%";
        fiscalLine9.Quantity = BigDecimal.ONE;
        fiscalLine9.Price = new BigDecimal("100");
        fiscalLine9.Sum = new BigDecimal("100.0");
        fiscalLine9.Tax = "18";
        fiscalLine9.TaxSum = BigDecimal.ZERO;
        fiscalLine9.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine9.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine9.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine9);

        FiscalLine fiscalLine10 = new FiscalLine();
        fiscalLine10.Name = "Товар НДС 18/118";
        fiscalLine10.Quantity = BigDecimal.ONE;
        fiscalLine10.Price = new BigDecimal("100");
        fiscalLine10.Sum = new BigDecimal("100.0");
        fiscalLine10.Tax = "18/118";
        fiscalLine10.TaxSum = BigDecimal.ZERO;
        fiscalLine10.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine10.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine10.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine10);

        FiscalLine fiscalLine11 = new FiscalLine();
        fiscalLine11.Name = "Товар НДС 20%";
        fiscalLine11.Quantity = BigDecimal.ONE;
        fiscalLine11.Price = new BigDecimal("100");
        fiscalLine11.Sum = new BigDecimal("100.0");
        fiscalLine11.Tax = "20";
        fiscalLine11.TaxSum = BigDecimal.ZERO;
        fiscalLine11.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine11.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine11.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine11);

        FiscalLine fiscalLine12 = new FiscalLine();
        fiscalLine12.Name = "Товар НДС 20/120";
        fiscalLine12.Quantity = BigDecimal.ONE;
        fiscalLine12.Price = new BigDecimal("100");
        fiscalLine12.Sum = new BigDecimal("100.0");
        fiscalLine12.Tax = "20/120";
        fiscalLine12.TaxSum = BigDecimal.ZERO;
        fiscalLine12.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine12.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine12.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine12);

        FiscalLine fiscalLine13 = new FiscalLine();
        fiscalLine13.Name = "Товар НДС 22%";
        fiscalLine13.Quantity = BigDecimal.ONE;
        fiscalLine13.Price = new BigDecimal("100");
        fiscalLine13.Sum = new BigDecimal("100.0");
        fiscalLine13.Tax = "22";
        fiscalLine13.TaxSum = BigDecimal.ZERO;
        fiscalLine13.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine13.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine13.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine13);

        FiscalLine fiscalLine14 = new FiscalLine();
        fiscalLine14.Name = "Товар НДС 22/122";
        fiscalLine14.Quantity = BigDecimal.ONE;
        fiscalLine14.Price = new BigDecimal("100");
        fiscalLine14.Sum = new BigDecimal("100.0");
        fiscalLine14.Tax = "22/122";
        fiscalLine14.TaxSum = BigDecimal.ZERO;
        fiscalLine14.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine14.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine14.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine14);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("1400.0");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
