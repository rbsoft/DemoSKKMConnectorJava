package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample46 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Коррекция малой суммы с распределением по нескольким видам оплаты";

    public SkkmConnector PostCheckSample46() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Вода 1л.";
        fiscalLine.Quantity = new BigDecimal("3");
        fiscalLine.Price = new BigDecimal("0.01");
        fiscalLine.Sum = new BigDecimal("0.04");
        fiscalLine.Tax = "none";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine);

        FiscalLine fiscalLine2 = new FiscalLine();
        fiscalLine2.Name = "Хлеб";
        fiscalLine2.Quantity = new BigDecimal("1.7");
        fiscalLine2.Price = new BigDecimal("0.03");
        fiscalLine2.Sum = new BigDecimal("0.05");
        fiscalLine2.Tax = "none";
        fiscalLine2.TaxSum = BigDecimal.ZERO;
        fiscalLine2.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine2.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine2.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine2);

        FiscalLine fiscalLine3 = new FiscalLine();
        fiscalLine3.Name = "Молоко 1л.";
        fiscalLine3.Quantity = new BigDecimal("0.333");
        fiscalLine3.Price = new BigDecimal("0.3");
        fiscalLine3.Sum = new BigDecimal("0.1");
        fiscalLine3.Tax = "none";
        fiscalLine3.TaxSum = BigDecimal.ZERO;
        fiscalLine3.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine3.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine3.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine3);

        FiscalLine fiscalLine4 = new FiscalLine();
        fiscalLine4.Name = "Сок 1л.";
        fiscalLine4.Quantity = new BigDecimal("11");
        fiscalLine4.Price = new BigDecimal("0.09");
        fiscalLine4.Sum = new BigDecimal("1.0");
        fiscalLine4.Tax = "none";
        fiscalLine4.TaxSum = BigDecimal.ZERO;
        fiscalLine4.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine4.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine4.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine4);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("1.19");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
