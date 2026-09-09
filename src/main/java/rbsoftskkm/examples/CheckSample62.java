package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample62 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "128 маркированных позиций";

    public SkkmConnector PostCheckSample62() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        Marking marking = new Marking();
        marking.Code = "MDEwNDYwMDAwMDAwMDIwMDIxUzAwMDIwMB05M1RFU1Q=";

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Молоко 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = BigDecimal.ONE;
        fiscalLine.Sum = new BigDecimal("1.0");
        fiscalLine.Tax = "none";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine.Marking = marking;
        kkm.Positions.add(fiscalLine);

        Marking marking2 = new Marking();
        marking2.Code = "MDEwNDYwMDAwMDAwMDIwMTIxUzAwMDIwMR05M1RFU1Q=";

        FiscalLine fiscalLine2 = new FiscalLine();
        fiscalLine2.Name = "Молоко 1л.";
        fiscalLine2.Quantity = BigDecimal.ONE;
        fiscalLine2.Price = BigDecimal.ONE;
        fiscalLine2.Sum = new BigDecimal("1.0");
        fiscalLine2.Tax = "none";
        fiscalLine2.TaxSum = BigDecimal.ZERO;
        fiscalLine2.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine2.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine2.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine2.Marking = marking2;
        kkm.Positions.add(fiscalLine2);

        Marking marking3 = new Marking();
        marking3.Code = "MDEwNDYwMDAwMDAwMDIwMjIxUzAwMDIwMh05M1RFU1Q=";

        FiscalLine fiscalLine3 = new FiscalLine();
        fiscalLine3.Name = "Молоко 1л.";
        fiscalLine3.Quantity = BigDecimal.ONE;
        fiscalLine3.Price = BigDecimal.ONE;
        fiscalLine3.Sum = new BigDecimal("1.0");
        fiscalLine3.Tax = "none";
        fiscalLine3.TaxSum = BigDecimal.ZERO;
        fiscalLine3.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine3.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine3.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine3.Marking = marking3;
        kkm.Positions.add(fiscalLine3);

        Marking marking4 = new Marking();
        marking4.Code = "MDEwNDYwMDAwMDAwMDIwMzIxUzAwMDIwMx05M1RFU1Q=";

        FiscalLine fiscalLine4 = new FiscalLine();
        fiscalLine4.Name = "Молоко 1л.";
        fiscalLine4.Quantity = BigDecimal.ONE;
        fiscalLine4.Price = BigDecimal.ONE;
        fiscalLine4.Sum = new BigDecimal("1.0");
        fiscalLine4.Tax = "none";
        fiscalLine4.TaxSum = BigDecimal.ZERO;
        fiscalLine4.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine4.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine4.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine4.Marking = marking4;
        kkm.Positions.add(fiscalLine4);

        Marking marking5 = new Marking();
        marking5.Code = "MDEwNDYwMDAwMDAwMDIwNDIxUzAwMDIwNB05M1RFU1Q=";

        FiscalLine fiscalLine5 = new FiscalLine();
        fiscalLine5.Name = "Молоко 1л.";
        fiscalLine5.Quantity = BigDecimal.ONE;
        fiscalLine5.Price = BigDecimal.ONE;
        fiscalLine5.Sum = new BigDecimal("1.0");
        fiscalLine5.Tax = "none";
        fiscalLine5.TaxSum = BigDecimal.ZERO;
        fiscalLine5.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine5.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine5.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine5.Marking = marking5;
        kkm.Positions.add(fiscalLine5);

        Marking marking6 = new Marking();
        marking6.Code = "MDEwNDYwMDAwMDAwMDIwNTIxUzAwMDIwNR05M1RFU1Q=";

        FiscalLine fiscalLine6 = new FiscalLine();
        fiscalLine6.Name = "Молоко 1л.";
        fiscalLine6.Quantity = BigDecimal.ONE;
        fiscalLine6.Price = BigDecimal.ONE;
        fiscalLine6.Sum = new BigDecimal("1.0");
        fiscalLine6.Tax = "none";
        fiscalLine6.TaxSum = BigDecimal.ZERO;
        fiscalLine6.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine6.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine6.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine6.Marking = marking6;
        kkm.Positions.add(fiscalLine6);

        Marking marking7 = new Marking();
        marking7.Code = "MDEwNDYwMDAwMDAwMDIwNjIxUzAwMDIwNh05M1RFU1Q=";

        FiscalLine fiscalLine7 = new FiscalLine();
        fiscalLine7.Name = "Молоко 1л.";
        fiscalLine7.Quantity = BigDecimal.ONE;
        fiscalLine7.Price = BigDecimal.ONE;
        fiscalLine7.Sum = new BigDecimal("1.0");
        fiscalLine7.Tax = "none";
        fiscalLine7.TaxSum = BigDecimal.ZERO;
        fiscalLine7.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine7.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine7.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine7.Marking = marking7;
        kkm.Positions.add(fiscalLine7);

        Marking marking8 = new Marking();
        marking8.Code = "MDEwNDYwMDAwMDAwMDIwNzIxUzAwMDIwNx05M1RFU1Q=";

        FiscalLine fiscalLine8 = new FiscalLine();
        fiscalLine8.Name = "Молоко 1л.";
        fiscalLine8.Quantity = BigDecimal.ONE;
        fiscalLine8.Price = BigDecimal.ONE;
        fiscalLine8.Sum = new BigDecimal("1.0");
        fiscalLine8.Tax = "none";
        fiscalLine8.TaxSum = BigDecimal.ZERO;
        fiscalLine8.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine8.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine8.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine8.Marking = marking8;
        kkm.Positions.add(fiscalLine8);

        Marking marking9 = new Marking();
        marking9.Code = "MDEwNDYwMDAwMDAwMDIwODIxUzAwMDIwOB05M1RFU1Q=";

        FiscalLine fiscalLine9 = new FiscalLine();
        fiscalLine9.Name = "Молоко 1л.";
        fiscalLine9.Quantity = BigDecimal.ONE;
        fiscalLine9.Price = BigDecimal.ONE;
        fiscalLine9.Sum = new BigDecimal("1.0");
        fiscalLine9.Tax = "none";
        fiscalLine9.TaxSum = BigDecimal.ZERO;
        fiscalLine9.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine9.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine9.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine9.Marking = marking9;
        kkm.Positions.add(fiscalLine9);

        Marking marking10 = new Marking();
        marking10.Code = "MDEwNDYwMDAwMDAwMDIwOTIxUzAwMDIwOR05M1RFU1Q=";

        FiscalLine fiscalLine10 = new FiscalLine();
        fiscalLine10.Name = "Молоко 1л.";
        fiscalLine10.Quantity = BigDecimal.ONE;
        fiscalLine10.Price = BigDecimal.ONE;
        fiscalLine10.Sum = new BigDecimal("1.0");
        fiscalLine10.Tax = "none";
        fiscalLine10.TaxSum = BigDecimal.ZERO;
        fiscalLine10.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine10.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine10.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine10.Marking = marking10;
        kkm.Positions.add(fiscalLine10);

        Marking marking11 = new Marking();
        marking11.Code = "MDEwNDYwMDAwMDAwMDIxMDIxUzAwMDIxMB05M1RFU1Q=";

        FiscalLine fiscalLine11 = new FiscalLine();
        fiscalLine11.Name = "Молоко 1л.";
        fiscalLine11.Quantity = BigDecimal.ONE;
        fiscalLine11.Price = BigDecimal.ONE;
        fiscalLine11.Sum = new BigDecimal("1.0");
        fiscalLine11.Tax = "none";
        fiscalLine11.TaxSum = BigDecimal.ZERO;
        fiscalLine11.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine11.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine11.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine11.Marking = marking11;
        kkm.Positions.add(fiscalLine11);

        Marking marking12 = new Marking();
        marking12.Code = "MDEwNDYwMDAwMDAwMDIxMTIxUzAwMDIxMR05M1RFU1Q=";

        FiscalLine fiscalLine12 = new FiscalLine();
        fiscalLine12.Name = "Молоко 1л.";
        fiscalLine12.Quantity = BigDecimal.ONE;
        fiscalLine12.Price = BigDecimal.ONE;
        fiscalLine12.Sum = new BigDecimal("1.0");
        fiscalLine12.Tax = "none";
        fiscalLine12.TaxSum = BigDecimal.ZERO;
        fiscalLine12.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine12.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine12.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine12.Marking = marking12;
        kkm.Positions.add(fiscalLine12);

        Marking marking13 = new Marking();
        marking13.Code = "MDEwNDYwMDAwMDAwMDIxMjIxUzAwMDIxMh05M1RFU1Q=";

        FiscalLine fiscalLine13 = new FiscalLine();
        fiscalLine13.Name = "Молоко 1л.";
        fiscalLine13.Quantity = BigDecimal.ONE;
        fiscalLine13.Price = BigDecimal.ONE;
        fiscalLine13.Sum = new BigDecimal("1.0");
        fiscalLine13.Tax = "none";
        fiscalLine13.TaxSum = BigDecimal.ZERO;
        fiscalLine13.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine13.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine13.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine13.Marking = marking13;
        kkm.Positions.add(fiscalLine13);

        Marking marking14 = new Marking();
        marking14.Code = "MDEwNDYwMDAwMDAwMDIxMzIxUzAwMDIxMx05M1RFU1Q=";

        FiscalLine fiscalLine14 = new FiscalLine();
        fiscalLine14.Name = "Молоко 1л.";
        fiscalLine14.Quantity = BigDecimal.ONE;
        fiscalLine14.Price = BigDecimal.ONE;
        fiscalLine14.Sum = new BigDecimal("1.0");
        fiscalLine14.Tax = "none";
        fiscalLine14.TaxSum = BigDecimal.ZERO;
        fiscalLine14.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine14.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine14.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine14.Marking = marking14;
        kkm.Positions.add(fiscalLine14);

        Marking marking15 = new Marking();
        marking15.Code = "MDEwNDYwMDAwMDAwMDIxNDIxUzAwMDIxNB05M1RFU1Q=";

        FiscalLine fiscalLine15 = new FiscalLine();
        fiscalLine15.Name = "Молоко 1л.";
        fiscalLine15.Quantity = BigDecimal.ONE;
        fiscalLine15.Price = BigDecimal.ONE;
        fiscalLine15.Sum = new BigDecimal("1.0");
        fiscalLine15.Tax = "none";
        fiscalLine15.TaxSum = BigDecimal.ZERO;
        fiscalLine15.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine15.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine15.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine15.Marking = marking15;
        kkm.Positions.add(fiscalLine15);

        Marking marking16 = new Marking();
        marking16.Code = "MDEwNDYwMDAwMDAwMDIxNTIxUzAwMDIxNR05M1RFU1Q=";

        FiscalLine fiscalLine16 = new FiscalLine();
        fiscalLine16.Name = "Молоко 1л.";
        fiscalLine16.Quantity = BigDecimal.ONE;
        fiscalLine16.Price = BigDecimal.ONE;
        fiscalLine16.Sum = new BigDecimal("1.0");
        fiscalLine16.Tax = "none";
        fiscalLine16.TaxSum = BigDecimal.ZERO;
        fiscalLine16.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine16.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine16.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine16.Marking = marking16;
        kkm.Positions.add(fiscalLine16);

        Marking marking17 = new Marking();
        marking17.Code = "MDEwNDYwMDAwMDAwMDIxNjIxUzAwMDIxNh05M1RFU1Q=";

        FiscalLine fiscalLine17 = new FiscalLine();
        fiscalLine17.Name = "Молоко 1л.";
        fiscalLine17.Quantity = BigDecimal.ONE;
        fiscalLine17.Price = BigDecimal.ONE;
        fiscalLine17.Sum = new BigDecimal("1.0");
        fiscalLine17.Tax = "none";
        fiscalLine17.TaxSum = BigDecimal.ZERO;
        fiscalLine17.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine17.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine17.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine17.Marking = marking17;
        kkm.Positions.add(fiscalLine17);

        Marking marking18 = new Marking();
        marking18.Code = "MDEwNDYwMDAwMDAwMDIxNzIxUzAwMDIxNx05M1RFU1Q=";

        FiscalLine fiscalLine18 = new FiscalLine();
        fiscalLine18.Name = "Молоко 1л.";
        fiscalLine18.Quantity = BigDecimal.ONE;
        fiscalLine18.Price = BigDecimal.ONE;
        fiscalLine18.Sum = new BigDecimal("1.0");
        fiscalLine18.Tax = "none";
        fiscalLine18.TaxSum = BigDecimal.ZERO;
        fiscalLine18.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine18.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine18.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine18.Marking = marking18;
        kkm.Positions.add(fiscalLine18);

        Marking marking19 = new Marking();
        marking19.Code = "MDEwNDYwMDAwMDAwMDIxODIxUzAwMDIxOB05M1RFU1Q=";

        FiscalLine fiscalLine19 = new FiscalLine();
        fiscalLine19.Name = "Молоко 1л.";
        fiscalLine19.Quantity = BigDecimal.ONE;
        fiscalLine19.Price = BigDecimal.ONE;
        fiscalLine19.Sum = new BigDecimal("1.0");
        fiscalLine19.Tax = "none";
        fiscalLine19.TaxSum = BigDecimal.ZERO;
        fiscalLine19.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine19.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine19.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine19.Marking = marking19;
        kkm.Positions.add(fiscalLine19);

        Marking marking20 = new Marking();
        marking20.Code = "MDEwNDYwMDAwMDAwMDIxOTIxUzAwMDIxOR05M1RFU1Q=";

        FiscalLine fiscalLine20 = new FiscalLine();
        fiscalLine20.Name = "Молоко 1л.";
        fiscalLine20.Quantity = BigDecimal.ONE;
        fiscalLine20.Price = BigDecimal.ONE;
        fiscalLine20.Sum = new BigDecimal("1.0");
        fiscalLine20.Tax = "none";
        fiscalLine20.TaxSum = BigDecimal.ZERO;
        fiscalLine20.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine20.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine20.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine20.Marking = marking20;
        kkm.Positions.add(fiscalLine20);

        Marking marking21 = new Marking();
        marking21.Code = "MDEwNDYwMDAwMDAwMDIyMDIxUzAwMDIyMB05M1RFU1Q=";

        FiscalLine fiscalLine21 = new FiscalLine();
        fiscalLine21.Name = "Молоко 1л.";
        fiscalLine21.Quantity = BigDecimal.ONE;
        fiscalLine21.Price = BigDecimal.ONE;
        fiscalLine21.Sum = new BigDecimal("1.0");
        fiscalLine21.Tax = "none";
        fiscalLine21.TaxSum = BigDecimal.ZERO;
        fiscalLine21.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine21.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine21.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine21.Marking = marking21;
        kkm.Positions.add(fiscalLine21);

        Marking marking22 = new Marking();
        marking22.Code = "MDEwNDYwMDAwMDAwMDIyMTIxUzAwMDIyMR05M1RFU1Q=";

        FiscalLine fiscalLine22 = new FiscalLine();
        fiscalLine22.Name = "Молоко 1л.";
        fiscalLine22.Quantity = BigDecimal.ONE;
        fiscalLine22.Price = BigDecimal.ONE;
        fiscalLine22.Sum = new BigDecimal("1.0");
        fiscalLine22.Tax = "none";
        fiscalLine22.TaxSum = BigDecimal.ZERO;
        fiscalLine22.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine22.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine22.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine22.Marking = marking22;
        kkm.Positions.add(fiscalLine22);

        Marking marking23 = new Marking();
        marking23.Code = "MDEwNDYwMDAwMDAwMDIyMjIxUzAwMDIyMh05M1RFU1Q=";

        FiscalLine fiscalLine23 = new FiscalLine();
        fiscalLine23.Name = "Молоко 1л.";
        fiscalLine23.Quantity = BigDecimal.ONE;
        fiscalLine23.Price = BigDecimal.ONE;
        fiscalLine23.Sum = new BigDecimal("1.0");
        fiscalLine23.Tax = "none";
        fiscalLine23.TaxSum = BigDecimal.ZERO;
        fiscalLine23.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine23.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine23.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine23.Marking = marking23;
        kkm.Positions.add(fiscalLine23);

        Marking marking24 = new Marking();
        marking24.Code = "MDEwNDYwMDAwMDAwMDIyMzIxUzAwMDIyMx05M1RFU1Q=";

        FiscalLine fiscalLine24 = new FiscalLine();
        fiscalLine24.Name = "Молоко 1л.";
        fiscalLine24.Quantity = BigDecimal.ONE;
        fiscalLine24.Price = BigDecimal.ONE;
        fiscalLine24.Sum = new BigDecimal("1.0");
        fiscalLine24.Tax = "none";
        fiscalLine24.TaxSum = BigDecimal.ZERO;
        fiscalLine24.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine24.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine24.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine24.Marking = marking24;
        kkm.Positions.add(fiscalLine24);

        Marking marking25 = new Marking();
        marking25.Code = "MDEwNDYwMDAwMDAwMDIyNDIxUzAwMDIyNB05M1RFU1Q=";

        FiscalLine fiscalLine25 = new FiscalLine();
        fiscalLine25.Name = "Молоко 1л.";
        fiscalLine25.Quantity = BigDecimal.ONE;
        fiscalLine25.Price = BigDecimal.ONE;
        fiscalLine25.Sum = new BigDecimal("1.0");
        fiscalLine25.Tax = "none";
        fiscalLine25.TaxSum = BigDecimal.ZERO;
        fiscalLine25.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine25.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine25.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine25.Marking = marking25;
        kkm.Positions.add(fiscalLine25);

        Marking marking26 = new Marking();
        marking26.Code = "MDEwNDYwMDAwMDAwMDIyNTIxUzAwMDIyNR05M1RFU1Q=";

        FiscalLine fiscalLine26 = new FiscalLine();
        fiscalLine26.Name = "Молоко 1л.";
        fiscalLine26.Quantity = BigDecimal.ONE;
        fiscalLine26.Price = BigDecimal.ONE;
        fiscalLine26.Sum = new BigDecimal("1.0");
        fiscalLine26.Tax = "none";
        fiscalLine26.TaxSum = BigDecimal.ZERO;
        fiscalLine26.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine26.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine26.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine26.Marking = marking26;
        kkm.Positions.add(fiscalLine26);

        Marking marking27 = new Marking();
        marking27.Code = "MDEwNDYwMDAwMDAwMDIyNjIxUzAwMDIyNh05M1RFU1Q=";

        FiscalLine fiscalLine27 = new FiscalLine();
        fiscalLine27.Name = "Молоко 1л.";
        fiscalLine27.Quantity = BigDecimal.ONE;
        fiscalLine27.Price = BigDecimal.ONE;
        fiscalLine27.Sum = new BigDecimal("1.0");
        fiscalLine27.Tax = "none";
        fiscalLine27.TaxSum = BigDecimal.ZERO;
        fiscalLine27.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine27.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine27.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine27.Marking = marking27;
        kkm.Positions.add(fiscalLine27);

        Marking marking28 = new Marking();
        marking28.Code = "MDEwNDYwMDAwMDAwMDIyNzIxUzAwMDIyNx05M1RFU1Q=";

        FiscalLine fiscalLine28 = new FiscalLine();
        fiscalLine28.Name = "Молоко 1л.";
        fiscalLine28.Quantity = BigDecimal.ONE;
        fiscalLine28.Price = BigDecimal.ONE;
        fiscalLine28.Sum = new BigDecimal("1.0");
        fiscalLine28.Tax = "none";
        fiscalLine28.TaxSum = BigDecimal.ZERO;
        fiscalLine28.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine28.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine28.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine28.Marking = marking28;
        kkm.Positions.add(fiscalLine28);

        Marking marking29 = new Marking();
        marking29.Code = "MDEwNDYwMDAwMDAwMDIyODIxUzAwMDIyOB05M1RFU1Q=";

        FiscalLine fiscalLine29 = new FiscalLine();
        fiscalLine29.Name = "Молоко 1л.";
        fiscalLine29.Quantity = BigDecimal.ONE;
        fiscalLine29.Price = BigDecimal.ONE;
        fiscalLine29.Sum = new BigDecimal("1.0");
        fiscalLine29.Tax = "none";
        fiscalLine29.TaxSum = BigDecimal.ZERO;
        fiscalLine29.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine29.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine29.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine29.Marking = marking29;
        kkm.Positions.add(fiscalLine29);

        Marking marking30 = new Marking();
        marking30.Code = "MDEwNDYwMDAwMDAwMDIyOTIxUzAwMDIyOR05M1RFU1Q=";

        FiscalLine fiscalLine30 = new FiscalLine();
        fiscalLine30.Name = "Молоко 1л.";
        fiscalLine30.Quantity = BigDecimal.ONE;
        fiscalLine30.Price = BigDecimal.ONE;
        fiscalLine30.Sum = new BigDecimal("1.0");
        fiscalLine30.Tax = "none";
        fiscalLine30.TaxSum = BigDecimal.ZERO;
        fiscalLine30.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine30.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine30.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine30.Marking = marking30;
        kkm.Positions.add(fiscalLine30);

        Marking marking31 = new Marking();
        marking31.Code = "MDEwNDYwMDAwMDAwMDIzMDIxUzAwMDIzMB05M1RFU1Q=";

        FiscalLine fiscalLine31 = new FiscalLine();
        fiscalLine31.Name = "Молоко 1л.";
        fiscalLine31.Quantity = BigDecimal.ONE;
        fiscalLine31.Price = BigDecimal.ONE;
        fiscalLine31.Sum = new BigDecimal("1.0");
        fiscalLine31.Tax = "none";
        fiscalLine31.TaxSum = BigDecimal.ZERO;
        fiscalLine31.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine31.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine31.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine31.Marking = marking31;
        kkm.Positions.add(fiscalLine31);

        Marking marking32 = new Marking();
        marking32.Code = "MDEwNDYwMDAwMDAwMDIzMTIxUzAwMDIzMR05M1RFU1Q=";

        FiscalLine fiscalLine32 = new FiscalLine();
        fiscalLine32.Name = "Молоко 1л.";
        fiscalLine32.Quantity = BigDecimal.ONE;
        fiscalLine32.Price = BigDecimal.ONE;
        fiscalLine32.Sum = new BigDecimal("1.0");
        fiscalLine32.Tax = "none";
        fiscalLine32.TaxSum = BigDecimal.ZERO;
        fiscalLine32.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine32.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine32.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine32.Marking = marking32;
        kkm.Positions.add(fiscalLine32);

        Marking marking33 = new Marking();
        marking33.Code = "MDEwNDYwMDAwMDAwMDIzMjIxUzAwMDIzMh05M1RFU1Q=";

        FiscalLine fiscalLine33 = new FiscalLine();
        fiscalLine33.Name = "Молоко 1л.";
        fiscalLine33.Quantity = BigDecimal.ONE;
        fiscalLine33.Price = BigDecimal.ONE;
        fiscalLine33.Sum = new BigDecimal("1.0");
        fiscalLine33.Tax = "none";
        fiscalLine33.TaxSum = BigDecimal.ZERO;
        fiscalLine33.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine33.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine33.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine33.Marking = marking33;
        kkm.Positions.add(fiscalLine33);

        Marking marking34 = new Marking();
        marking34.Code = "MDEwNDYwMDAwMDAwMDIzMzIxUzAwMDIzMx05M1RFU1Q=";

        FiscalLine fiscalLine34 = new FiscalLine();
        fiscalLine34.Name = "Молоко 1л.";
        fiscalLine34.Quantity = BigDecimal.ONE;
        fiscalLine34.Price = BigDecimal.ONE;
        fiscalLine34.Sum = new BigDecimal("1.0");
        fiscalLine34.Tax = "none";
        fiscalLine34.TaxSum = BigDecimal.ZERO;
        fiscalLine34.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine34.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine34.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine34.Marking = marking34;
        kkm.Positions.add(fiscalLine34);

        Marking marking35 = new Marking();
        marking35.Code = "MDEwNDYwMDAwMDAwMDIzNDIxUzAwMDIzNB05M1RFU1Q=";

        FiscalLine fiscalLine35 = new FiscalLine();
        fiscalLine35.Name = "Молоко 1л.";
        fiscalLine35.Quantity = BigDecimal.ONE;
        fiscalLine35.Price = BigDecimal.ONE;
        fiscalLine35.Sum = new BigDecimal("1.0");
        fiscalLine35.Tax = "none";
        fiscalLine35.TaxSum = BigDecimal.ZERO;
        fiscalLine35.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine35.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine35.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine35.Marking = marking35;
        kkm.Positions.add(fiscalLine35);

        Marking marking36 = new Marking();
        marking36.Code = "MDEwNDYwMDAwMDAwMDIzNTIxUzAwMDIzNR05M1RFU1Q=";

        FiscalLine fiscalLine36 = new FiscalLine();
        fiscalLine36.Name = "Молоко 1л.";
        fiscalLine36.Quantity = BigDecimal.ONE;
        fiscalLine36.Price = BigDecimal.ONE;
        fiscalLine36.Sum = new BigDecimal("1.0");
        fiscalLine36.Tax = "none";
        fiscalLine36.TaxSum = BigDecimal.ZERO;
        fiscalLine36.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine36.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine36.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine36.Marking = marking36;
        kkm.Positions.add(fiscalLine36);

        Marking marking37 = new Marking();
        marking37.Code = "MDEwNDYwMDAwMDAwMDIzNjIxUzAwMDIzNh05M1RFU1Q=";

        FiscalLine fiscalLine37 = new FiscalLine();
        fiscalLine37.Name = "Молоко 1л.";
        fiscalLine37.Quantity = BigDecimal.ONE;
        fiscalLine37.Price = BigDecimal.ONE;
        fiscalLine37.Sum = new BigDecimal("1.0");
        fiscalLine37.Tax = "none";
        fiscalLine37.TaxSum = BigDecimal.ZERO;
        fiscalLine37.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine37.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine37.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine37.Marking = marking37;
        kkm.Positions.add(fiscalLine37);

        Marking marking38 = new Marking();
        marking38.Code = "MDEwNDYwMDAwMDAwMDIzNzIxUzAwMDIzNx05M1RFU1Q=";

        FiscalLine fiscalLine38 = new FiscalLine();
        fiscalLine38.Name = "Молоко 1л.";
        fiscalLine38.Quantity = BigDecimal.ONE;
        fiscalLine38.Price = BigDecimal.ONE;
        fiscalLine38.Sum = new BigDecimal("1.0");
        fiscalLine38.Tax = "none";
        fiscalLine38.TaxSum = BigDecimal.ZERO;
        fiscalLine38.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine38.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine38.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine38.Marking = marking38;
        kkm.Positions.add(fiscalLine38);

        Marking marking39 = new Marking();
        marking39.Code = "MDEwNDYwMDAwMDAwMDIzODIxUzAwMDIzOB05M1RFU1Q=";

        FiscalLine fiscalLine39 = new FiscalLine();
        fiscalLine39.Name = "Молоко 1л.";
        fiscalLine39.Quantity = BigDecimal.ONE;
        fiscalLine39.Price = BigDecimal.ONE;
        fiscalLine39.Sum = new BigDecimal("1.0");
        fiscalLine39.Tax = "none";
        fiscalLine39.TaxSum = BigDecimal.ZERO;
        fiscalLine39.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine39.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine39.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine39.Marking = marking39;
        kkm.Positions.add(fiscalLine39);

        Marking marking40 = new Marking();
        marking40.Code = "MDEwNDYwMDAwMDAwMDIzOTIxUzAwMDIzOR05M1RFU1Q=";

        FiscalLine fiscalLine40 = new FiscalLine();
        fiscalLine40.Name = "Молоко 1л.";
        fiscalLine40.Quantity = BigDecimal.ONE;
        fiscalLine40.Price = BigDecimal.ONE;
        fiscalLine40.Sum = new BigDecimal("1.0");
        fiscalLine40.Tax = "none";
        fiscalLine40.TaxSum = BigDecimal.ZERO;
        fiscalLine40.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine40.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine40.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine40.Marking = marking40;
        kkm.Positions.add(fiscalLine40);

        Marking marking41 = new Marking();
        marking41.Code = "MDEwNDYwMDAwMDAwMDI0MDIxUzAwMDI0MB05M1RFU1Q=";

        FiscalLine fiscalLine41 = new FiscalLine();
        fiscalLine41.Name = "Молоко 1л.";
        fiscalLine41.Quantity = BigDecimal.ONE;
        fiscalLine41.Price = BigDecimal.ONE;
        fiscalLine41.Sum = new BigDecimal("1.0");
        fiscalLine41.Tax = "none";
        fiscalLine41.TaxSum = BigDecimal.ZERO;
        fiscalLine41.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine41.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine41.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine41.Marking = marking41;
        kkm.Positions.add(fiscalLine41);

        Marking marking42 = new Marking();
        marking42.Code = "MDEwNDYwMDAwMDAwMDI0MTIxUzAwMDI0MR05M1RFU1Q=";

        FiscalLine fiscalLine42 = new FiscalLine();
        fiscalLine42.Name = "Молоко 1л.";
        fiscalLine42.Quantity = BigDecimal.ONE;
        fiscalLine42.Price = BigDecimal.ONE;
        fiscalLine42.Sum = new BigDecimal("1.0");
        fiscalLine42.Tax = "none";
        fiscalLine42.TaxSum = BigDecimal.ZERO;
        fiscalLine42.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine42.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine42.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine42.Marking = marking42;
        kkm.Positions.add(fiscalLine42);

        Marking marking43 = new Marking();
        marking43.Code = "MDEwNDYwMDAwMDAwMDI0MjIxUzAwMDI0Mh05M1RFU1Q=";

        FiscalLine fiscalLine43 = new FiscalLine();
        fiscalLine43.Name = "Молоко 1л.";
        fiscalLine43.Quantity = BigDecimal.ONE;
        fiscalLine43.Price = BigDecimal.ONE;
        fiscalLine43.Sum = new BigDecimal("1.0");
        fiscalLine43.Tax = "none";
        fiscalLine43.TaxSum = BigDecimal.ZERO;
        fiscalLine43.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine43.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine43.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine43.Marking = marking43;
        kkm.Positions.add(fiscalLine43);

        Marking marking44 = new Marking();
        marking44.Code = "MDEwNDYwMDAwMDAwMDI0MzIxUzAwMDI0Mx05M1RFU1Q=";

        FiscalLine fiscalLine44 = new FiscalLine();
        fiscalLine44.Name = "Молоко 1л.";
        fiscalLine44.Quantity = BigDecimal.ONE;
        fiscalLine44.Price = BigDecimal.ONE;
        fiscalLine44.Sum = new BigDecimal("1.0");
        fiscalLine44.Tax = "none";
        fiscalLine44.TaxSum = BigDecimal.ZERO;
        fiscalLine44.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine44.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine44.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine44.Marking = marking44;
        kkm.Positions.add(fiscalLine44);

        Marking marking45 = new Marking();
        marking45.Code = "MDEwNDYwMDAwMDAwMDI0NDIxUzAwMDI0NB05M1RFU1Q=";

        FiscalLine fiscalLine45 = new FiscalLine();
        fiscalLine45.Name = "Молоко 1л.";
        fiscalLine45.Quantity = BigDecimal.ONE;
        fiscalLine45.Price = BigDecimal.ONE;
        fiscalLine45.Sum = new BigDecimal("1.0");
        fiscalLine45.Tax = "none";
        fiscalLine45.TaxSum = BigDecimal.ZERO;
        fiscalLine45.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine45.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine45.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine45.Marking = marking45;
        kkm.Positions.add(fiscalLine45);

        Marking marking46 = new Marking();
        marking46.Code = "MDEwNDYwMDAwMDAwMDI0NTIxUzAwMDI0NR05M1RFU1Q=";

        FiscalLine fiscalLine46 = new FiscalLine();
        fiscalLine46.Name = "Молоко 1л.";
        fiscalLine46.Quantity = BigDecimal.ONE;
        fiscalLine46.Price = BigDecimal.ONE;
        fiscalLine46.Sum = new BigDecimal("1.0");
        fiscalLine46.Tax = "none";
        fiscalLine46.TaxSum = BigDecimal.ZERO;
        fiscalLine46.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine46.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine46.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine46.Marking = marking46;
        kkm.Positions.add(fiscalLine46);

        Marking marking47 = new Marking();
        marking47.Code = "MDEwNDYwMDAwMDAwMDI0NjIxUzAwMDI0Nh05M1RFU1Q=";

        FiscalLine fiscalLine47 = new FiscalLine();
        fiscalLine47.Name = "Молоко 1л.";
        fiscalLine47.Quantity = BigDecimal.ONE;
        fiscalLine47.Price = BigDecimal.ONE;
        fiscalLine47.Sum = new BigDecimal("1.0");
        fiscalLine47.Tax = "none";
        fiscalLine47.TaxSum = BigDecimal.ZERO;
        fiscalLine47.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine47.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine47.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine47.Marking = marking47;
        kkm.Positions.add(fiscalLine47);

        Marking marking48 = new Marking();
        marking48.Code = "MDEwNDYwMDAwMDAwMDI0NzIxUzAwMDI0Nx05M1RFU1Q=";

        FiscalLine fiscalLine48 = new FiscalLine();
        fiscalLine48.Name = "Молоко 1л.";
        fiscalLine48.Quantity = BigDecimal.ONE;
        fiscalLine48.Price = BigDecimal.ONE;
        fiscalLine48.Sum = new BigDecimal("1.0");
        fiscalLine48.Tax = "none";
        fiscalLine48.TaxSum = BigDecimal.ZERO;
        fiscalLine48.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine48.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine48.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine48.Marking = marking48;
        kkm.Positions.add(fiscalLine48);

        Marking marking49 = new Marking();
        marking49.Code = "MDEwNDYwMDAwMDAwMDI0ODIxUzAwMDI0OB05M1RFU1Q=";

        FiscalLine fiscalLine49 = new FiscalLine();
        fiscalLine49.Name = "Молоко 1л.";
        fiscalLine49.Quantity = BigDecimal.ONE;
        fiscalLine49.Price = BigDecimal.ONE;
        fiscalLine49.Sum = new BigDecimal("1.0");
        fiscalLine49.Tax = "none";
        fiscalLine49.TaxSum = BigDecimal.ZERO;
        fiscalLine49.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine49.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine49.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine49.Marking = marking49;
        kkm.Positions.add(fiscalLine49);

        Marking marking50 = new Marking();
        marking50.Code = "MDEwNDYwMDAwMDAwMDI0OTIxUzAwMDI0OR05M1RFU1Q=";

        FiscalLine fiscalLine50 = new FiscalLine();
        fiscalLine50.Name = "Молоко 1л.";
        fiscalLine50.Quantity = BigDecimal.ONE;
        fiscalLine50.Price = BigDecimal.ONE;
        fiscalLine50.Sum = new BigDecimal("1.0");
        fiscalLine50.Tax = "none";
        fiscalLine50.TaxSum = BigDecimal.ZERO;
        fiscalLine50.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine50.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine50.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine50.Marking = marking50;
        kkm.Positions.add(fiscalLine50);

        Marking marking51 = new Marking();
        marking51.Code = "MDEwNDYwMDAwMDAwMDI1MDIxUzAwMDI1MB05M1RFU1Q=";

        FiscalLine fiscalLine51 = new FiscalLine();
        fiscalLine51.Name = "Молоко 1л.";
        fiscalLine51.Quantity = BigDecimal.ONE;
        fiscalLine51.Price = BigDecimal.ONE;
        fiscalLine51.Sum = new BigDecimal("1.0");
        fiscalLine51.Tax = "none";
        fiscalLine51.TaxSum = BigDecimal.ZERO;
        fiscalLine51.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine51.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine51.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine51.Marking = marking51;
        kkm.Positions.add(fiscalLine51);

        Marking marking52 = new Marking();
        marking52.Code = "MDEwNDYwMDAwMDAwMDI1MTIxUzAwMDI1MR05M1RFU1Q=";

        FiscalLine fiscalLine52 = new FiscalLine();
        fiscalLine52.Name = "Молоко 1л.";
        fiscalLine52.Quantity = BigDecimal.ONE;
        fiscalLine52.Price = BigDecimal.ONE;
        fiscalLine52.Sum = new BigDecimal("1.0");
        fiscalLine52.Tax = "none";
        fiscalLine52.TaxSum = BigDecimal.ZERO;
        fiscalLine52.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine52.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine52.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine52.Marking = marking52;
        kkm.Positions.add(fiscalLine52);

        Marking marking53 = new Marking();
        marking53.Code = "MDEwNDYwMDAwMDAwMDI1MjIxUzAwMDI1Mh05M1RFU1Q=";

        FiscalLine fiscalLine53 = new FiscalLine();
        fiscalLine53.Name = "Молоко 1л.";
        fiscalLine53.Quantity = BigDecimal.ONE;
        fiscalLine53.Price = BigDecimal.ONE;
        fiscalLine53.Sum = new BigDecimal("1.0");
        fiscalLine53.Tax = "none";
        fiscalLine53.TaxSum = BigDecimal.ZERO;
        fiscalLine53.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine53.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine53.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine53.Marking = marking53;
        kkm.Positions.add(fiscalLine53);

        Marking marking54 = new Marking();
        marking54.Code = "MDEwNDYwMDAwMDAwMDI1MzIxUzAwMDI1Mx05M1RFU1Q=";

        FiscalLine fiscalLine54 = new FiscalLine();
        fiscalLine54.Name = "Молоко 1л.";
        fiscalLine54.Quantity = BigDecimal.ONE;
        fiscalLine54.Price = BigDecimal.ONE;
        fiscalLine54.Sum = new BigDecimal("1.0");
        fiscalLine54.Tax = "none";
        fiscalLine54.TaxSum = BigDecimal.ZERO;
        fiscalLine54.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine54.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine54.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine54.Marking = marking54;
        kkm.Positions.add(fiscalLine54);

        Marking marking55 = new Marking();
        marking55.Code = "MDEwNDYwMDAwMDAwMDI1NDIxUzAwMDI1NB05M1RFU1Q=";

        FiscalLine fiscalLine55 = new FiscalLine();
        fiscalLine55.Name = "Молоко 1л.";
        fiscalLine55.Quantity = BigDecimal.ONE;
        fiscalLine55.Price = BigDecimal.ONE;
        fiscalLine55.Sum = new BigDecimal("1.0");
        fiscalLine55.Tax = "none";
        fiscalLine55.TaxSum = BigDecimal.ZERO;
        fiscalLine55.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine55.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine55.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine55.Marking = marking55;
        kkm.Positions.add(fiscalLine55);

        Marking marking56 = new Marking();
        marking56.Code = "MDEwNDYwMDAwMDAwMDI1NTIxUzAwMDI1NR05M1RFU1Q=";

        FiscalLine fiscalLine56 = new FiscalLine();
        fiscalLine56.Name = "Молоко 1л.";
        fiscalLine56.Quantity = BigDecimal.ONE;
        fiscalLine56.Price = BigDecimal.ONE;
        fiscalLine56.Sum = new BigDecimal("1.0");
        fiscalLine56.Tax = "none";
        fiscalLine56.TaxSum = BigDecimal.ZERO;
        fiscalLine56.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine56.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine56.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine56.Marking = marking56;
        kkm.Positions.add(fiscalLine56);

        Marking marking57 = new Marking();
        marking57.Code = "MDEwNDYwMDAwMDAwMDI1NjIxUzAwMDI1Nh05M1RFU1Q=";

        FiscalLine fiscalLine57 = new FiscalLine();
        fiscalLine57.Name = "Молоко 1л.";
        fiscalLine57.Quantity = BigDecimal.ONE;
        fiscalLine57.Price = BigDecimal.ONE;
        fiscalLine57.Sum = new BigDecimal("1.0");
        fiscalLine57.Tax = "none";
        fiscalLine57.TaxSum = BigDecimal.ZERO;
        fiscalLine57.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine57.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine57.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine57.Marking = marking57;
        kkm.Positions.add(fiscalLine57);

        Marking marking58 = new Marking();
        marking58.Code = "MDEwNDYwMDAwMDAwMDI1NzIxUzAwMDI1Nx05M1RFU1Q=";

        FiscalLine fiscalLine58 = new FiscalLine();
        fiscalLine58.Name = "Молоко 1л.";
        fiscalLine58.Quantity = BigDecimal.ONE;
        fiscalLine58.Price = BigDecimal.ONE;
        fiscalLine58.Sum = new BigDecimal("1.0");
        fiscalLine58.Tax = "none";
        fiscalLine58.TaxSum = BigDecimal.ZERO;
        fiscalLine58.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine58.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine58.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine58.Marking = marking58;
        kkm.Positions.add(fiscalLine58);

        Marking marking59 = new Marking();
        marking59.Code = "MDEwNDYwMDAwMDAwMDI1ODIxUzAwMDI1OB05M1RFU1Q=";

        FiscalLine fiscalLine59 = new FiscalLine();
        fiscalLine59.Name = "Молоко 1л.";
        fiscalLine59.Quantity = BigDecimal.ONE;
        fiscalLine59.Price = BigDecimal.ONE;
        fiscalLine59.Sum = new BigDecimal("1.0");
        fiscalLine59.Tax = "none";
        fiscalLine59.TaxSum = BigDecimal.ZERO;
        fiscalLine59.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine59.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine59.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine59.Marking = marking59;
        kkm.Positions.add(fiscalLine59);

        Marking marking60 = new Marking();
        marking60.Code = "MDEwNDYwMDAwMDAwMDI1OTIxUzAwMDI1OR05M1RFU1Q=";

        FiscalLine fiscalLine60 = new FiscalLine();
        fiscalLine60.Name = "Молоко 1л.";
        fiscalLine60.Quantity = BigDecimal.ONE;
        fiscalLine60.Price = BigDecimal.ONE;
        fiscalLine60.Sum = new BigDecimal("1.0");
        fiscalLine60.Tax = "none";
        fiscalLine60.TaxSum = BigDecimal.ZERO;
        fiscalLine60.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine60.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine60.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine60.Marking = marking60;
        kkm.Positions.add(fiscalLine60);

        Marking marking61 = new Marking();
        marking61.Code = "MDEwNDYwMDAwMDAwMDI2MDIxUzAwMDI2MB05M1RFU1Q=";

        FiscalLine fiscalLine61 = new FiscalLine();
        fiscalLine61.Name = "Молоко 1л.";
        fiscalLine61.Quantity = BigDecimal.ONE;
        fiscalLine61.Price = BigDecimal.ONE;
        fiscalLine61.Sum = new BigDecimal("1.0");
        fiscalLine61.Tax = "none";
        fiscalLine61.TaxSum = BigDecimal.ZERO;
        fiscalLine61.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine61.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine61.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine61.Marking = marking61;
        kkm.Positions.add(fiscalLine61);

        Marking marking62 = new Marking();
        marking62.Code = "MDEwNDYwMDAwMDAwMDI2MTIxUzAwMDI2MR05M1RFU1Q=";

        FiscalLine fiscalLine62 = new FiscalLine();
        fiscalLine62.Name = "Молоко 1л.";
        fiscalLine62.Quantity = BigDecimal.ONE;
        fiscalLine62.Price = BigDecimal.ONE;
        fiscalLine62.Sum = new BigDecimal("1.0");
        fiscalLine62.Tax = "none";
        fiscalLine62.TaxSum = BigDecimal.ZERO;
        fiscalLine62.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine62.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine62.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine62.Marking = marking62;
        kkm.Positions.add(fiscalLine62);

        Marking marking63 = new Marking();
        marking63.Code = "MDEwNDYwMDAwMDAwMDI2MjIxUzAwMDI2Mh05M1RFU1Q=";

        FiscalLine fiscalLine63 = new FiscalLine();
        fiscalLine63.Name = "Молоко 1л.";
        fiscalLine63.Quantity = BigDecimal.ONE;
        fiscalLine63.Price = BigDecimal.ONE;
        fiscalLine63.Sum = new BigDecimal("1.0");
        fiscalLine63.Tax = "none";
        fiscalLine63.TaxSum = BigDecimal.ZERO;
        fiscalLine63.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine63.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine63.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine63.Marking = marking63;
        kkm.Positions.add(fiscalLine63);

        Marking marking64 = new Marking();
        marking64.Code = "MDEwNDYwMDAwMDAwMDI2MzIxUzAwMDI2Mx05M1RFU1Q=";

        FiscalLine fiscalLine64 = new FiscalLine();
        fiscalLine64.Name = "Молоко 1л.";
        fiscalLine64.Quantity = BigDecimal.ONE;
        fiscalLine64.Price = BigDecimal.ONE;
        fiscalLine64.Sum = new BigDecimal("1.0");
        fiscalLine64.Tax = "none";
        fiscalLine64.TaxSum = BigDecimal.ZERO;
        fiscalLine64.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine64.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine64.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine64.Marking = marking64;
        kkm.Positions.add(fiscalLine64);

        Marking marking65 = new Marking();
        marking65.Code = "MDEwNDYwMDAwMDAwMDI2NDIxUzAwMDI2NB05M1RFU1Q=";

        FiscalLine fiscalLine65 = new FiscalLine();
        fiscalLine65.Name = "Молоко 1л.";
        fiscalLine65.Quantity = BigDecimal.ONE;
        fiscalLine65.Price = BigDecimal.ONE;
        fiscalLine65.Sum = new BigDecimal("1.0");
        fiscalLine65.Tax = "none";
        fiscalLine65.TaxSum = BigDecimal.ZERO;
        fiscalLine65.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine65.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine65.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine65.Marking = marking65;
        kkm.Positions.add(fiscalLine65);

        Marking marking66 = new Marking();
        marking66.Code = "MDEwNDYwMDAwMDAwMDI2NTIxUzAwMDI2NR05M1RFU1Q=";

        FiscalLine fiscalLine66 = new FiscalLine();
        fiscalLine66.Name = "Молоко 1л.";
        fiscalLine66.Quantity = BigDecimal.ONE;
        fiscalLine66.Price = BigDecimal.ONE;
        fiscalLine66.Sum = new BigDecimal("1.0");
        fiscalLine66.Tax = "none";
        fiscalLine66.TaxSum = BigDecimal.ZERO;
        fiscalLine66.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine66.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine66.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine66.Marking = marking66;
        kkm.Positions.add(fiscalLine66);

        Marking marking67 = new Marking();
        marking67.Code = "MDEwNDYwMDAwMDAwMDI2NjIxUzAwMDI2Nh05M1RFU1Q=";

        FiscalLine fiscalLine67 = new FiscalLine();
        fiscalLine67.Name = "Молоко 1л.";
        fiscalLine67.Quantity = BigDecimal.ONE;
        fiscalLine67.Price = BigDecimal.ONE;
        fiscalLine67.Sum = new BigDecimal("1.0");
        fiscalLine67.Tax = "none";
        fiscalLine67.TaxSum = BigDecimal.ZERO;
        fiscalLine67.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine67.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine67.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine67.Marking = marking67;
        kkm.Positions.add(fiscalLine67);

        Marking marking68 = new Marking();
        marking68.Code = "MDEwNDYwMDAwMDAwMDI2NzIxUzAwMDI2Nx05M1RFU1Q=";

        FiscalLine fiscalLine68 = new FiscalLine();
        fiscalLine68.Name = "Молоко 1л.";
        fiscalLine68.Quantity = BigDecimal.ONE;
        fiscalLine68.Price = BigDecimal.ONE;
        fiscalLine68.Sum = new BigDecimal("1.0");
        fiscalLine68.Tax = "none";
        fiscalLine68.TaxSum = BigDecimal.ZERO;
        fiscalLine68.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine68.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine68.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine68.Marking = marking68;
        kkm.Positions.add(fiscalLine68);

        Marking marking69 = new Marking();
        marking69.Code = "MDEwNDYwMDAwMDAwMDI2ODIxUzAwMDI2OB05M1RFU1Q=";

        FiscalLine fiscalLine69 = new FiscalLine();
        fiscalLine69.Name = "Молоко 1л.";
        fiscalLine69.Quantity = BigDecimal.ONE;
        fiscalLine69.Price = BigDecimal.ONE;
        fiscalLine69.Sum = new BigDecimal("1.0");
        fiscalLine69.Tax = "none";
        fiscalLine69.TaxSum = BigDecimal.ZERO;
        fiscalLine69.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine69.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine69.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine69.Marking = marking69;
        kkm.Positions.add(fiscalLine69);

        Marking marking70 = new Marking();
        marking70.Code = "MDEwNDYwMDAwMDAwMDI2OTIxUzAwMDI2OR05M1RFU1Q=";

        FiscalLine fiscalLine70 = new FiscalLine();
        fiscalLine70.Name = "Молоко 1л.";
        fiscalLine70.Quantity = BigDecimal.ONE;
        fiscalLine70.Price = BigDecimal.ONE;
        fiscalLine70.Sum = new BigDecimal("1.0");
        fiscalLine70.Tax = "none";
        fiscalLine70.TaxSum = BigDecimal.ZERO;
        fiscalLine70.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine70.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine70.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine70.Marking = marking70;
        kkm.Positions.add(fiscalLine70);

        Marking marking71 = new Marking();
        marking71.Code = "MDEwNDYwMDAwMDAwMDI3MDIxUzAwMDI3MB05M1RFU1Q=";

        FiscalLine fiscalLine71 = new FiscalLine();
        fiscalLine71.Name = "Молоко 1л.";
        fiscalLine71.Quantity = BigDecimal.ONE;
        fiscalLine71.Price = BigDecimal.ONE;
        fiscalLine71.Sum = new BigDecimal("1.0");
        fiscalLine71.Tax = "none";
        fiscalLine71.TaxSum = BigDecimal.ZERO;
        fiscalLine71.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine71.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine71.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine71.Marking = marking71;
        kkm.Positions.add(fiscalLine71);

        Marking marking72 = new Marking();
        marking72.Code = "MDEwNDYwMDAwMDAwMDI3MTIxUzAwMDI3MR05M1RFU1Q=";

        FiscalLine fiscalLine72 = new FiscalLine();
        fiscalLine72.Name = "Молоко 1л.";
        fiscalLine72.Quantity = BigDecimal.ONE;
        fiscalLine72.Price = BigDecimal.ONE;
        fiscalLine72.Sum = new BigDecimal("1.0");
        fiscalLine72.Tax = "none";
        fiscalLine72.TaxSum = BigDecimal.ZERO;
        fiscalLine72.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine72.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine72.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine72.Marking = marking72;
        kkm.Positions.add(fiscalLine72);

        Marking marking73 = new Marking();
        marking73.Code = "MDEwNDYwMDAwMDAwMDI3MjIxUzAwMDI3Mh05M1RFU1Q=";

        FiscalLine fiscalLine73 = new FiscalLine();
        fiscalLine73.Name = "Молоко 1л.";
        fiscalLine73.Quantity = BigDecimal.ONE;
        fiscalLine73.Price = BigDecimal.ONE;
        fiscalLine73.Sum = new BigDecimal("1.0");
        fiscalLine73.Tax = "none";
        fiscalLine73.TaxSum = BigDecimal.ZERO;
        fiscalLine73.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine73.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine73.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine73.Marking = marking73;
        kkm.Positions.add(fiscalLine73);

        Marking marking74 = new Marking();
        marking74.Code = "MDEwNDYwMDAwMDAwMDI3MzIxUzAwMDI3Mx05M1RFU1Q=";

        FiscalLine fiscalLine74 = new FiscalLine();
        fiscalLine74.Name = "Молоко 1л.";
        fiscalLine74.Quantity = BigDecimal.ONE;
        fiscalLine74.Price = BigDecimal.ONE;
        fiscalLine74.Sum = new BigDecimal("1.0");
        fiscalLine74.Tax = "none";
        fiscalLine74.TaxSum = BigDecimal.ZERO;
        fiscalLine74.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine74.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine74.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine74.Marking = marking74;
        kkm.Positions.add(fiscalLine74);

        Marking marking75 = new Marking();
        marking75.Code = "MDEwNDYwMDAwMDAwMDI3NDIxUzAwMDI3NB05M1RFU1Q=";

        FiscalLine fiscalLine75 = new FiscalLine();
        fiscalLine75.Name = "Молоко 1л.";
        fiscalLine75.Quantity = BigDecimal.ONE;
        fiscalLine75.Price = BigDecimal.ONE;
        fiscalLine75.Sum = new BigDecimal("1.0");
        fiscalLine75.Tax = "none";
        fiscalLine75.TaxSum = BigDecimal.ZERO;
        fiscalLine75.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine75.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine75.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine75.Marking = marking75;
        kkm.Positions.add(fiscalLine75);

        Marking marking76 = new Marking();
        marking76.Code = "MDEwNDYwMDAwMDAwMDI3NTIxUzAwMDI3NR05M1RFU1Q=";

        FiscalLine fiscalLine76 = new FiscalLine();
        fiscalLine76.Name = "Молоко 1л.";
        fiscalLine76.Quantity = BigDecimal.ONE;
        fiscalLine76.Price = BigDecimal.ONE;
        fiscalLine76.Sum = new BigDecimal("1.0");
        fiscalLine76.Tax = "none";
        fiscalLine76.TaxSum = BigDecimal.ZERO;
        fiscalLine76.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine76.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine76.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine76.Marking = marking76;
        kkm.Positions.add(fiscalLine76);

        Marking marking77 = new Marking();
        marking77.Code = "MDEwNDYwMDAwMDAwMDI3NjIxUzAwMDI3Nh05M1RFU1Q=";

        FiscalLine fiscalLine77 = new FiscalLine();
        fiscalLine77.Name = "Молоко 1л.";
        fiscalLine77.Quantity = BigDecimal.ONE;
        fiscalLine77.Price = BigDecimal.ONE;
        fiscalLine77.Sum = new BigDecimal("1.0");
        fiscalLine77.Tax = "none";
        fiscalLine77.TaxSum = BigDecimal.ZERO;
        fiscalLine77.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine77.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine77.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine77.Marking = marking77;
        kkm.Positions.add(fiscalLine77);

        Marking marking78 = new Marking();
        marking78.Code = "MDEwNDYwMDAwMDAwMDI3NzIxUzAwMDI3Nx05M1RFU1Q=";

        FiscalLine fiscalLine78 = new FiscalLine();
        fiscalLine78.Name = "Молоко 1л.";
        fiscalLine78.Quantity = BigDecimal.ONE;
        fiscalLine78.Price = BigDecimal.ONE;
        fiscalLine78.Sum = new BigDecimal("1.0");
        fiscalLine78.Tax = "none";
        fiscalLine78.TaxSum = BigDecimal.ZERO;
        fiscalLine78.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine78.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine78.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine78.Marking = marking78;
        kkm.Positions.add(fiscalLine78);

        Marking marking79 = new Marking();
        marking79.Code = "MDEwNDYwMDAwMDAwMDI3ODIxUzAwMDI3OB05M1RFU1Q=";

        FiscalLine fiscalLine79 = new FiscalLine();
        fiscalLine79.Name = "Молоко 1л.";
        fiscalLine79.Quantity = BigDecimal.ONE;
        fiscalLine79.Price = BigDecimal.ONE;
        fiscalLine79.Sum = new BigDecimal("1.0");
        fiscalLine79.Tax = "none";
        fiscalLine79.TaxSum = BigDecimal.ZERO;
        fiscalLine79.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine79.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine79.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine79.Marking = marking79;
        kkm.Positions.add(fiscalLine79);

        Marking marking80 = new Marking();
        marking80.Code = "MDEwNDYwMDAwMDAwMDI3OTIxUzAwMDI3OR05M1RFU1Q=";

        FiscalLine fiscalLine80 = new FiscalLine();
        fiscalLine80.Name = "Молоко 1л.";
        fiscalLine80.Quantity = BigDecimal.ONE;
        fiscalLine80.Price = BigDecimal.ONE;
        fiscalLine80.Sum = new BigDecimal("1.0");
        fiscalLine80.Tax = "none";
        fiscalLine80.TaxSum = BigDecimal.ZERO;
        fiscalLine80.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine80.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine80.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine80.Marking = marking80;
        kkm.Positions.add(fiscalLine80);

        Marking marking81 = new Marking();
        marking81.Code = "MDEwNDYwMDAwMDAwMDI4MDIxUzAwMDI4MB05M1RFU1Q=";

        FiscalLine fiscalLine81 = new FiscalLine();
        fiscalLine81.Name = "Молоко 1л.";
        fiscalLine81.Quantity = BigDecimal.ONE;
        fiscalLine81.Price = BigDecimal.ONE;
        fiscalLine81.Sum = new BigDecimal("1.0");
        fiscalLine81.Tax = "none";
        fiscalLine81.TaxSum = BigDecimal.ZERO;
        fiscalLine81.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine81.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine81.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine81.Marking = marking81;
        kkm.Positions.add(fiscalLine81);

        Marking marking82 = new Marking();
        marking82.Code = "MDEwNDYwMDAwMDAwMDI4MTIxUzAwMDI4MR05M1RFU1Q=";

        FiscalLine fiscalLine82 = new FiscalLine();
        fiscalLine82.Name = "Молоко 1л.";
        fiscalLine82.Quantity = BigDecimal.ONE;
        fiscalLine82.Price = BigDecimal.ONE;
        fiscalLine82.Sum = new BigDecimal("1.0");
        fiscalLine82.Tax = "none";
        fiscalLine82.TaxSum = BigDecimal.ZERO;
        fiscalLine82.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine82.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine82.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine82.Marking = marking82;
        kkm.Positions.add(fiscalLine82);

        Marking marking83 = new Marking();
        marking83.Code = "MDEwNDYwMDAwMDAwMDI4MjIxUzAwMDI4Mh05M1RFU1Q=";

        FiscalLine fiscalLine83 = new FiscalLine();
        fiscalLine83.Name = "Молоко 1л.";
        fiscalLine83.Quantity = BigDecimal.ONE;
        fiscalLine83.Price = BigDecimal.ONE;
        fiscalLine83.Sum = new BigDecimal("1.0");
        fiscalLine83.Tax = "none";
        fiscalLine83.TaxSum = BigDecimal.ZERO;
        fiscalLine83.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine83.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine83.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine83.Marking = marking83;
        kkm.Positions.add(fiscalLine83);

        Marking marking84 = new Marking();
        marking84.Code = "MDEwNDYwMDAwMDAwMDI4MzIxUzAwMDI4Mx05M1RFU1Q=";

        FiscalLine fiscalLine84 = new FiscalLine();
        fiscalLine84.Name = "Молоко 1л.";
        fiscalLine84.Quantity = BigDecimal.ONE;
        fiscalLine84.Price = BigDecimal.ONE;
        fiscalLine84.Sum = new BigDecimal("1.0");
        fiscalLine84.Tax = "none";
        fiscalLine84.TaxSum = BigDecimal.ZERO;
        fiscalLine84.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine84.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine84.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine84.Marking = marking84;
        kkm.Positions.add(fiscalLine84);

        Marking marking85 = new Marking();
        marking85.Code = "MDEwNDYwMDAwMDAwMDI4NDIxUzAwMDI4NB05M1RFU1Q=";

        FiscalLine fiscalLine85 = new FiscalLine();
        fiscalLine85.Name = "Молоко 1л.";
        fiscalLine85.Quantity = BigDecimal.ONE;
        fiscalLine85.Price = BigDecimal.ONE;
        fiscalLine85.Sum = new BigDecimal("1.0");
        fiscalLine85.Tax = "none";
        fiscalLine85.TaxSum = BigDecimal.ZERO;
        fiscalLine85.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine85.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine85.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine85.Marking = marking85;
        kkm.Positions.add(fiscalLine85);

        Marking marking86 = new Marking();
        marking86.Code = "MDEwNDYwMDAwMDAwMDI4NTIxUzAwMDI4NR05M1RFU1Q=";

        FiscalLine fiscalLine86 = new FiscalLine();
        fiscalLine86.Name = "Молоко 1л.";
        fiscalLine86.Quantity = BigDecimal.ONE;
        fiscalLine86.Price = BigDecimal.ONE;
        fiscalLine86.Sum = new BigDecimal("1.0");
        fiscalLine86.Tax = "none";
        fiscalLine86.TaxSum = BigDecimal.ZERO;
        fiscalLine86.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine86.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine86.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine86.Marking = marking86;
        kkm.Positions.add(fiscalLine86);

        Marking marking87 = new Marking();
        marking87.Code = "MDEwNDYwMDAwMDAwMDI4NjIxUzAwMDI4Nh05M1RFU1Q=";

        FiscalLine fiscalLine87 = new FiscalLine();
        fiscalLine87.Name = "Молоко 1л.";
        fiscalLine87.Quantity = BigDecimal.ONE;
        fiscalLine87.Price = BigDecimal.ONE;
        fiscalLine87.Sum = new BigDecimal("1.0");
        fiscalLine87.Tax = "none";
        fiscalLine87.TaxSum = BigDecimal.ZERO;
        fiscalLine87.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine87.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine87.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine87.Marking = marking87;
        kkm.Positions.add(fiscalLine87);

        Marking marking88 = new Marking();
        marking88.Code = "MDEwNDYwMDAwMDAwMDI4NzIxUzAwMDI4Nx05M1RFU1Q=";

        FiscalLine fiscalLine88 = new FiscalLine();
        fiscalLine88.Name = "Молоко 1л.";
        fiscalLine88.Quantity = BigDecimal.ONE;
        fiscalLine88.Price = BigDecimal.ONE;
        fiscalLine88.Sum = new BigDecimal("1.0");
        fiscalLine88.Tax = "none";
        fiscalLine88.TaxSum = BigDecimal.ZERO;
        fiscalLine88.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine88.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine88.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine88.Marking = marking88;
        kkm.Positions.add(fiscalLine88);

        Marking marking89 = new Marking();
        marking89.Code = "MDEwNDYwMDAwMDAwMDI4ODIxUzAwMDI4OB05M1RFU1Q=";

        FiscalLine fiscalLine89 = new FiscalLine();
        fiscalLine89.Name = "Молоко 1л.";
        fiscalLine89.Quantity = BigDecimal.ONE;
        fiscalLine89.Price = BigDecimal.ONE;
        fiscalLine89.Sum = new BigDecimal("1.0");
        fiscalLine89.Tax = "none";
        fiscalLine89.TaxSum = BigDecimal.ZERO;
        fiscalLine89.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine89.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine89.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine89.Marking = marking89;
        kkm.Positions.add(fiscalLine89);

        Marking marking90 = new Marking();
        marking90.Code = "MDEwNDYwMDAwMDAwMDI4OTIxUzAwMDI4OR05M1RFU1Q=";

        FiscalLine fiscalLine90 = new FiscalLine();
        fiscalLine90.Name = "Молоко 1л.";
        fiscalLine90.Quantity = BigDecimal.ONE;
        fiscalLine90.Price = BigDecimal.ONE;
        fiscalLine90.Sum = new BigDecimal("1.0");
        fiscalLine90.Tax = "none";
        fiscalLine90.TaxSum = BigDecimal.ZERO;
        fiscalLine90.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine90.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine90.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine90.Marking = marking90;
        kkm.Positions.add(fiscalLine90);

        Marking marking91 = new Marking();
        marking91.Code = "MDEwNDYwMDAwMDAwMDI5MDIxUzAwMDI5MB05M1RFU1Q=";

        FiscalLine fiscalLine91 = new FiscalLine();
        fiscalLine91.Name = "Молоко 1л.";
        fiscalLine91.Quantity = BigDecimal.ONE;
        fiscalLine91.Price = BigDecimal.ONE;
        fiscalLine91.Sum = new BigDecimal("1.0");
        fiscalLine91.Tax = "none";
        fiscalLine91.TaxSum = BigDecimal.ZERO;
        fiscalLine91.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine91.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine91.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine91.Marking = marking91;
        kkm.Positions.add(fiscalLine91);

        Marking marking92 = new Marking();
        marking92.Code = "MDEwNDYwMDAwMDAwMDI5MTIxUzAwMDI5MR05M1RFU1Q=";

        FiscalLine fiscalLine92 = new FiscalLine();
        fiscalLine92.Name = "Молоко 1л.";
        fiscalLine92.Quantity = BigDecimal.ONE;
        fiscalLine92.Price = BigDecimal.ONE;
        fiscalLine92.Sum = new BigDecimal("1.0");
        fiscalLine92.Tax = "none";
        fiscalLine92.TaxSum = BigDecimal.ZERO;
        fiscalLine92.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine92.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine92.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine92.Marking = marking92;
        kkm.Positions.add(fiscalLine92);

        Marking marking93 = new Marking();
        marking93.Code = "MDEwNDYwMDAwMDAwMDI5MjIxUzAwMDI5Mh05M1RFU1Q=";

        FiscalLine fiscalLine93 = new FiscalLine();
        fiscalLine93.Name = "Молоко 1л.";
        fiscalLine93.Quantity = BigDecimal.ONE;
        fiscalLine93.Price = BigDecimal.ONE;
        fiscalLine93.Sum = new BigDecimal("1.0");
        fiscalLine93.Tax = "none";
        fiscalLine93.TaxSum = BigDecimal.ZERO;
        fiscalLine93.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine93.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine93.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine93.Marking = marking93;
        kkm.Positions.add(fiscalLine93);

        Marking marking94 = new Marking();
        marking94.Code = "MDEwNDYwMDAwMDAwMDI5MzIxUzAwMDI5Mx05M1RFU1Q=";

        FiscalLine fiscalLine94 = new FiscalLine();
        fiscalLine94.Name = "Молоко 1л.";
        fiscalLine94.Quantity = BigDecimal.ONE;
        fiscalLine94.Price = BigDecimal.ONE;
        fiscalLine94.Sum = new BigDecimal("1.0");
        fiscalLine94.Tax = "none";
        fiscalLine94.TaxSum = BigDecimal.ZERO;
        fiscalLine94.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine94.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine94.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine94.Marking = marking94;
        kkm.Positions.add(fiscalLine94);

        Marking marking95 = new Marking();
        marking95.Code = "MDEwNDYwMDAwMDAwMDI5NDIxUzAwMDI5NB05M1RFU1Q=";

        FiscalLine fiscalLine95 = new FiscalLine();
        fiscalLine95.Name = "Молоко 1л.";
        fiscalLine95.Quantity = BigDecimal.ONE;
        fiscalLine95.Price = BigDecimal.ONE;
        fiscalLine95.Sum = new BigDecimal("1.0");
        fiscalLine95.Tax = "none";
        fiscalLine95.TaxSum = BigDecimal.ZERO;
        fiscalLine95.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine95.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine95.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine95.Marking = marking95;
        kkm.Positions.add(fiscalLine95);

        Marking marking96 = new Marking();
        marking96.Code = "MDEwNDYwMDAwMDAwMDI5NTIxUzAwMDI5NR05M1RFU1Q=";

        FiscalLine fiscalLine96 = new FiscalLine();
        fiscalLine96.Name = "Молоко 1л.";
        fiscalLine96.Quantity = BigDecimal.ONE;
        fiscalLine96.Price = BigDecimal.ONE;
        fiscalLine96.Sum = new BigDecimal("1.0");
        fiscalLine96.Tax = "none";
        fiscalLine96.TaxSum = BigDecimal.ZERO;
        fiscalLine96.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine96.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine96.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine96.Marking = marking96;
        kkm.Positions.add(fiscalLine96);

        Marking marking97 = new Marking();
        marking97.Code = "MDEwNDYwMDAwMDAwMDI5NjIxUzAwMDI5Nh05M1RFU1Q=";

        FiscalLine fiscalLine97 = new FiscalLine();
        fiscalLine97.Name = "Молоко 1л.";
        fiscalLine97.Quantity = BigDecimal.ONE;
        fiscalLine97.Price = BigDecimal.ONE;
        fiscalLine97.Sum = new BigDecimal("1.0");
        fiscalLine97.Tax = "none";
        fiscalLine97.TaxSum = BigDecimal.ZERO;
        fiscalLine97.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine97.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine97.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine97.Marking = marking97;
        kkm.Positions.add(fiscalLine97);

        Marking marking98 = new Marking();
        marking98.Code = "MDEwNDYwMDAwMDAwMDI5NzIxUzAwMDI5Nx05M1RFU1Q=";

        FiscalLine fiscalLine98 = new FiscalLine();
        fiscalLine98.Name = "Молоко 1л.";
        fiscalLine98.Quantity = BigDecimal.ONE;
        fiscalLine98.Price = BigDecimal.ONE;
        fiscalLine98.Sum = new BigDecimal("1.0");
        fiscalLine98.Tax = "none";
        fiscalLine98.TaxSum = BigDecimal.ZERO;
        fiscalLine98.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine98.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine98.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine98.Marking = marking98;
        kkm.Positions.add(fiscalLine98);

        Marking marking99 = new Marking();
        marking99.Code = "MDEwNDYwMDAwMDAwMDI5ODIxUzAwMDI5OB05M1RFU1Q=";

        FiscalLine fiscalLine99 = new FiscalLine();
        fiscalLine99.Name = "Молоко 1л.";
        fiscalLine99.Quantity = BigDecimal.ONE;
        fiscalLine99.Price = BigDecimal.ONE;
        fiscalLine99.Sum = new BigDecimal("1.0");
        fiscalLine99.Tax = "none";
        fiscalLine99.TaxSum = BigDecimal.ZERO;
        fiscalLine99.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine99.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine99.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine99.Marking = marking99;
        kkm.Positions.add(fiscalLine99);

        Marking marking100 = new Marking();
        marking100.Code = "MDEwNDYwMDAwMDAwMDI5OTIxUzAwMDI5OR05M1RFU1Q=";

        FiscalLine fiscalLine100 = new FiscalLine();
        fiscalLine100.Name = "Молоко 1л.";
        fiscalLine100.Quantity = BigDecimal.ONE;
        fiscalLine100.Price = BigDecimal.ONE;
        fiscalLine100.Sum = new BigDecimal("1.0");
        fiscalLine100.Tax = "none";
        fiscalLine100.TaxSum = BigDecimal.ZERO;
        fiscalLine100.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine100.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine100.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine100.Marking = marking100;
        kkm.Positions.add(fiscalLine100);

        Marking marking101 = new Marking();
        marking101.Code = "MDEwNDYwMDAwMDAwMDMwMDIxUzAwMDMwMB05M1RFU1Q=";

        FiscalLine fiscalLine101 = new FiscalLine();
        fiscalLine101.Name = "Молоко 1л.";
        fiscalLine101.Quantity = BigDecimal.ONE;
        fiscalLine101.Price = BigDecimal.ONE;
        fiscalLine101.Sum = new BigDecimal("1.0");
        fiscalLine101.Tax = "none";
        fiscalLine101.TaxSum = BigDecimal.ZERO;
        fiscalLine101.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine101.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine101.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine101.Marking = marking101;
        kkm.Positions.add(fiscalLine101);

        Marking marking102 = new Marking();
        marking102.Code = "MDEwNDYwMDAwMDAwMDMwMTIxUzAwMDMwMR05M1RFU1Q=";

        FiscalLine fiscalLine102 = new FiscalLine();
        fiscalLine102.Name = "Молоко 1л.";
        fiscalLine102.Quantity = BigDecimal.ONE;
        fiscalLine102.Price = BigDecimal.ONE;
        fiscalLine102.Sum = new BigDecimal("1.0");
        fiscalLine102.Tax = "none";
        fiscalLine102.TaxSum = BigDecimal.ZERO;
        fiscalLine102.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine102.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine102.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine102.Marking = marking102;
        kkm.Positions.add(fiscalLine102);

        Marking marking103 = new Marking();
        marking103.Code = "MDEwNDYwMDAwMDAwMDMwMjIxUzAwMDMwMh05M1RFU1Q=";

        FiscalLine fiscalLine103 = new FiscalLine();
        fiscalLine103.Name = "Молоко 1л.";
        fiscalLine103.Quantity = BigDecimal.ONE;
        fiscalLine103.Price = BigDecimal.ONE;
        fiscalLine103.Sum = new BigDecimal("1.0");
        fiscalLine103.Tax = "none";
        fiscalLine103.TaxSum = BigDecimal.ZERO;
        fiscalLine103.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine103.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine103.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine103.Marking = marking103;
        kkm.Positions.add(fiscalLine103);

        Marking marking104 = new Marking();
        marking104.Code = "MDEwNDYwMDAwMDAwMDMwMzIxUzAwMDMwMx05M1RFU1Q=";

        FiscalLine fiscalLine104 = new FiscalLine();
        fiscalLine104.Name = "Молоко 1л.";
        fiscalLine104.Quantity = BigDecimal.ONE;
        fiscalLine104.Price = BigDecimal.ONE;
        fiscalLine104.Sum = new BigDecimal("1.0");
        fiscalLine104.Tax = "none";
        fiscalLine104.TaxSum = BigDecimal.ZERO;
        fiscalLine104.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine104.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine104.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine104.Marking = marking104;
        kkm.Positions.add(fiscalLine104);

        Marking marking105 = new Marking();
        marking105.Code = "MDEwNDYwMDAwMDAwMDMwNDIxUzAwMDMwNB05M1RFU1Q=";

        FiscalLine fiscalLine105 = new FiscalLine();
        fiscalLine105.Name = "Молоко 1л.";
        fiscalLine105.Quantity = BigDecimal.ONE;
        fiscalLine105.Price = BigDecimal.ONE;
        fiscalLine105.Sum = new BigDecimal("1.0");
        fiscalLine105.Tax = "none";
        fiscalLine105.TaxSum = BigDecimal.ZERO;
        fiscalLine105.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine105.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine105.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine105.Marking = marking105;
        kkm.Positions.add(fiscalLine105);

        Marking marking106 = new Marking();
        marking106.Code = "MDEwNDYwMDAwMDAwMDMwNTIxUzAwMDMwNR05M1RFU1Q=";

        FiscalLine fiscalLine106 = new FiscalLine();
        fiscalLine106.Name = "Молоко 1л.";
        fiscalLine106.Quantity = BigDecimal.ONE;
        fiscalLine106.Price = BigDecimal.ONE;
        fiscalLine106.Sum = new BigDecimal("1.0");
        fiscalLine106.Tax = "none";
        fiscalLine106.TaxSum = BigDecimal.ZERO;
        fiscalLine106.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine106.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine106.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine106.Marking = marking106;
        kkm.Positions.add(fiscalLine106);

        Marking marking107 = new Marking();
        marking107.Code = "MDEwNDYwMDAwMDAwMDMwNjIxUzAwMDMwNh05M1RFU1Q=";

        FiscalLine fiscalLine107 = new FiscalLine();
        fiscalLine107.Name = "Молоко 1л.";
        fiscalLine107.Quantity = BigDecimal.ONE;
        fiscalLine107.Price = BigDecimal.ONE;
        fiscalLine107.Sum = new BigDecimal("1.0");
        fiscalLine107.Tax = "none";
        fiscalLine107.TaxSum = BigDecimal.ZERO;
        fiscalLine107.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine107.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine107.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine107.Marking = marking107;
        kkm.Positions.add(fiscalLine107);

        Marking marking108 = new Marking();
        marking108.Code = "MDEwNDYwMDAwMDAwMDMwNzIxUzAwMDMwNx05M1RFU1Q=";

        FiscalLine fiscalLine108 = new FiscalLine();
        fiscalLine108.Name = "Молоко 1л.";
        fiscalLine108.Quantity = BigDecimal.ONE;
        fiscalLine108.Price = BigDecimal.ONE;
        fiscalLine108.Sum = new BigDecimal("1.0");
        fiscalLine108.Tax = "none";
        fiscalLine108.TaxSum = BigDecimal.ZERO;
        fiscalLine108.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine108.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine108.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine108.Marking = marking108;
        kkm.Positions.add(fiscalLine108);

        Marking marking109 = new Marking();
        marking109.Code = "MDEwNDYwMDAwMDAwMDMwODIxUzAwMDMwOB05M1RFU1Q=";

        FiscalLine fiscalLine109 = new FiscalLine();
        fiscalLine109.Name = "Молоко 1л.";
        fiscalLine109.Quantity = BigDecimal.ONE;
        fiscalLine109.Price = BigDecimal.ONE;
        fiscalLine109.Sum = new BigDecimal("1.0");
        fiscalLine109.Tax = "none";
        fiscalLine109.TaxSum = BigDecimal.ZERO;
        fiscalLine109.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine109.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine109.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine109.Marking = marking109;
        kkm.Positions.add(fiscalLine109);

        Marking marking110 = new Marking();
        marking110.Code = "MDEwNDYwMDAwMDAwMDMwOTIxUzAwMDMwOR05M1RFU1Q=";

        FiscalLine fiscalLine110 = new FiscalLine();
        fiscalLine110.Name = "Молоко 1л.";
        fiscalLine110.Quantity = BigDecimal.ONE;
        fiscalLine110.Price = BigDecimal.ONE;
        fiscalLine110.Sum = new BigDecimal("1.0");
        fiscalLine110.Tax = "none";
        fiscalLine110.TaxSum = BigDecimal.ZERO;
        fiscalLine110.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine110.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine110.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine110.Marking = marking110;
        kkm.Positions.add(fiscalLine110);

        Marking marking111 = new Marking();
        marking111.Code = "MDEwNDYwMDAwMDAwMDMxMDIxUzAwMDMxMB05M1RFU1Q=";

        FiscalLine fiscalLine111 = new FiscalLine();
        fiscalLine111.Name = "Молоко 1л.";
        fiscalLine111.Quantity = BigDecimal.ONE;
        fiscalLine111.Price = BigDecimal.ONE;
        fiscalLine111.Sum = new BigDecimal("1.0");
        fiscalLine111.Tax = "none";
        fiscalLine111.TaxSum = BigDecimal.ZERO;
        fiscalLine111.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine111.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine111.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine111.Marking = marking111;
        kkm.Positions.add(fiscalLine111);

        Marking marking112 = new Marking();
        marking112.Code = "MDEwNDYwMDAwMDAwMDMxMTIxUzAwMDMxMR05M1RFU1Q=";

        FiscalLine fiscalLine112 = new FiscalLine();
        fiscalLine112.Name = "Молоко 1л.";
        fiscalLine112.Quantity = BigDecimal.ONE;
        fiscalLine112.Price = BigDecimal.ONE;
        fiscalLine112.Sum = new BigDecimal("1.0");
        fiscalLine112.Tax = "none";
        fiscalLine112.TaxSum = BigDecimal.ZERO;
        fiscalLine112.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine112.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine112.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine112.Marking = marking112;
        kkm.Positions.add(fiscalLine112);

        Marking marking113 = new Marking();
        marking113.Code = "MDEwNDYwMDAwMDAwMDMxMjIxUzAwMDMxMh05M1RFU1Q=";

        FiscalLine fiscalLine113 = new FiscalLine();
        fiscalLine113.Name = "Молоко 1л.";
        fiscalLine113.Quantity = BigDecimal.ONE;
        fiscalLine113.Price = BigDecimal.ONE;
        fiscalLine113.Sum = new BigDecimal("1.0");
        fiscalLine113.Tax = "none";
        fiscalLine113.TaxSum = BigDecimal.ZERO;
        fiscalLine113.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine113.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine113.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine113.Marking = marking113;
        kkm.Positions.add(fiscalLine113);

        Marking marking114 = new Marking();
        marking114.Code = "MDEwNDYwMDAwMDAwMDMxMzIxUzAwMDMxMx05M1RFU1Q=";

        FiscalLine fiscalLine114 = new FiscalLine();
        fiscalLine114.Name = "Молоко 1л.";
        fiscalLine114.Quantity = BigDecimal.ONE;
        fiscalLine114.Price = BigDecimal.ONE;
        fiscalLine114.Sum = new BigDecimal("1.0");
        fiscalLine114.Tax = "none";
        fiscalLine114.TaxSum = BigDecimal.ZERO;
        fiscalLine114.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine114.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine114.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine114.Marking = marking114;
        kkm.Positions.add(fiscalLine114);

        Marking marking115 = new Marking();
        marking115.Code = "MDEwNDYwMDAwMDAwMDMxNDIxUzAwMDMxNB05M1RFU1Q=";

        FiscalLine fiscalLine115 = new FiscalLine();
        fiscalLine115.Name = "Молоко 1л.";
        fiscalLine115.Quantity = BigDecimal.ONE;
        fiscalLine115.Price = BigDecimal.ONE;
        fiscalLine115.Sum = new BigDecimal("1.0");
        fiscalLine115.Tax = "none";
        fiscalLine115.TaxSum = BigDecimal.ZERO;
        fiscalLine115.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine115.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine115.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine115.Marking = marking115;
        kkm.Positions.add(fiscalLine115);

        Marking marking116 = new Marking();
        marking116.Code = "MDEwNDYwMDAwMDAwMDMxNTIxUzAwMDMxNR05M1RFU1Q=";

        FiscalLine fiscalLine116 = new FiscalLine();
        fiscalLine116.Name = "Молоко 1л.";
        fiscalLine116.Quantity = BigDecimal.ONE;
        fiscalLine116.Price = BigDecimal.ONE;
        fiscalLine116.Sum = new BigDecimal("1.0");
        fiscalLine116.Tax = "none";
        fiscalLine116.TaxSum = BigDecimal.ZERO;
        fiscalLine116.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine116.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine116.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine116.Marking = marking116;
        kkm.Positions.add(fiscalLine116);

        Marking marking117 = new Marking();
        marking117.Code = "MDEwNDYwMDAwMDAwMDMxNjIxUzAwMDMxNh05M1RFU1Q=";

        FiscalLine fiscalLine117 = new FiscalLine();
        fiscalLine117.Name = "Молоко 1л.";
        fiscalLine117.Quantity = BigDecimal.ONE;
        fiscalLine117.Price = BigDecimal.ONE;
        fiscalLine117.Sum = new BigDecimal("1.0");
        fiscalLine117.Tax = "none";
        fiscalLine117.TaxSum = BigDecimal.ZERO;
        fiscalLine117.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine117.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine117.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine117.Marking = marking117;
        kkm.Positions.add(fiscalLine117);

        Marking marking118 = new Marking();
        marking118.Code = "MDEwNDYwMDAwMDAwMDMxNzIxUzAwMDMxNx05M1RFU1Q=";

        FiscalLine fiscalLine118 = new FiscalLine();
        fiscalLine118.Name = "Молоко 1л.";
        fiscalLine118.Quantity = BigDecimal.ONE;
        fiscalLine118.Price = BigDecimal.ONE;
        fiscalLine118.Sum = new BigDecimal("1.0");
        fiscalLine118.Tax = "none";
        fiscalLine118.TaxSum = BigDecimal.ZERO;
        fiscalLine118.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine118.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine118.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine118.Marking = marking118;
        kkm.Positions.add(fiscalLine118);

        Marking marking119 = new Marking();
        marking119.Code = "MDEwNDYwMDAwMDAwMDMxODIxUzAwMDMxOB05M1RFU1Q=";

        FiscalLine fiscalLine119 = new FiscalLine();
        fiscalLine119.Name = "Молоко 1л.";
        fiscalLine119.Quantity = BigDecimal.ONE;
        fiscalLine119.Price = BigDecimal.ONE;
        fiscalLine119.Sum = new BigDecimal("1.0");
        fiscalLine119.Tax = "none";
        fiscalLine119.TaxSum = BigDecimal.ZERO;
        fiscalLine119.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine119.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine119.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine119.Marking = marking119;
        kkm.Positions.add(fiscalLine119);

        Marking marking120 = new Marking();
        marking120.Code = "MDEwNDYwMDAwMDAwMDMxOTIxUzAwMDMxOR05M1RFU1Q=";

        FiscalLine fiscalLine120 = new FiscalLine();
        fiscalLine120.Name = "Молоко 1л.";
        fiscalLine120.Quantity = BigDecimal.ONE;
        fiscalLine120.Price = BigDecimal.ONE;
        fiscalLine120.Sum = new BigDecimal("1.0");
        fiscalLine120.Tax = "none";
        fiscalLine120.TaxSum = BigDecimal.ZERO;
        fiscalLine120.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine120.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine120.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine120.Marking = marking120;
        kkm.Positions.add(fiscalLine120);

        Marking marking121 = new Marking();
        marking121.Code = "MDEwNDYwMDAwMDAwMDMyMDIxUzAwMDMyMB05M1RFU1Q=";

        FiscalLine fiscalLine121 = new FiscalLine();
        fiscalLine121.Name = "Молоко 1л.";
        fiscalLine121.Quantity = BigDecimal.ONE;
        fiscalLine121.Price = BigDecimal.ONE;
        fiscalLine121.Sum = new BigDecimal("1.0");
        fiscalLine121.Tax = "none";
        fiscalLine121.TaxSum = BigDecimal.ZERO;
        fiscalLine121.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine121.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine121.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine121.Marking = marking121;
        kkm.Positions.add(fiscalLine121);

        Marking marking122 = new Marking();
        marking122.Code = "MDEwNDYwMDAwMDAwMDMyMTIxUzAwMDMyMR05M1RFU1Q=";

        FiscalLine fiscalLine122 = new FiscalLine();
        fiscalLine122.Name = "Молоко 1л.";
        fiscalLine122.Quantity = BigDecimal.ONE;
        fiscalLine122.Price = BigDecimal.ONE;
        fiscalLine122.Sum = new BigDecimal("1.0");
        fiscalLine122.Tax = "none";
        fiscalLine122.TaxSum = BigDecimal.ZERO;
        fiscalLine122.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine122.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine122.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine122.Marking = marking122;
        kkm.Positions.add(fiscalLine122);

        Marking marking123 = new Marking();
        marking123.Code = "MDEwNDYwMDAwMDAwMDMyMjIxUzAwMDMyMh05M1RFU1Q=";

        FiscalLine fiscalLine123 = new FiscalLine();
        fiscalLine123.Name = "Молоко 1л.";
        fiscalLine123.Quantity = BigDecimal.ONE;
        fiscalLine123.Price = BigDecimal.ONE;
        fiscalLine123.Sum = new BigDecimal("1.0");
        fiscalLine123.Tax = "none";
        fiscalLine123.TaxSum = BigDecimal.ZERO;
        fiscalLine123.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine123.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine123.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine123.Marking = marking123;
        kkm.Positions.add(fiscalLine123);

        Marking marking124 = new Marking();
        marking124.Code = "MDEwNDYwMDAwMDAwMDMyMzIxUzAwMDMyMx05M1RFU1Q=";

        FiscalLine fiscalLine124 = new FiscalLine();
        fiscalLine124.Name = "Молоко 1л.";
        fiscalLine124.Quantity = BigDecimal.ONE;
        fiscalLine124.Price = BigDecimal.ONE;
        fiscalLine124.Sum = new BigDecimal("1.0");
        fiscalLine124.Tax = "none";
        fiscalLine124.TaxSum = BigDecimal.ZERO;
        fiscalLine124.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine124.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine124.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine124.Marking = marking124;
        kkm.Positions.add(fiscalLine124);

        Marking marking125 = new Marking();
        marking125.Code = "MDEwNDYwMDAwMDAwMDMyNDIxUzAwMDMyNB05M1RFU1Q=";

        FiscalLine fiscalLine125 = new FiscalLine();
        fiscalLine125.Name = "Молоко 1л.";
        fiscalLine125.Quantity = BigDecimal.ONE;
        fiscalLine125.Price = BigDecimal.ONE;
        fiscalLine125.Sum = new BigDecimal("1.0");
        fiscalLine125.Tax = "none";
        fiscalLine125.TaxSum = BigDecimal.ZERO;
        fiscalLine125.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine125.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine125.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine125.Marking = marking125;
        kkm.Positions.add(fiscalLine125);

        Marking marking126 = new Marking();
        marking126.Code = "MDEwNDYwMDAwMDAwMDMyNTIxUzAwMDMyNR05M1RFU1Q=";

        FiscalLine fiscalLine126 = new FiscalLine();
        fiscalLine126.Name = "Молоко 1л.";
        fiscalLine126.Quantity = BigDecimal.ONE;
        fiscalLine126.Price = BigDecimal.ONE;
        fiscalLine126.Sum = new BigDecimal("1.0");
        fiscalLine126.Tax = "none";
        fiscalLine126.TaxSum = BigDecimal.ZERO;
        fiscalLine126.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine126.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine126.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine126.Marking = marking126;
        kkm.Positions.add(fiscalLine126);

        Marking marking127 = new Marking();
        marking127.Code = "MDEwNDYwMDAwMDAwMDMyNjIxUzAwMDMyNh05M1RFU1Q=";

        FiscalLine fiscalLine127 = new FiscalLine();
        fiscalLine127.Name = "Молоко 1л.";
        fiscalLine127.Quantity = BigDecimal.ONE;
        fiscalLine127.Price = BigDecimal.ONE;
        fiscalLine127.Sum = new BigDecimal("1.0");
        fiscalLine127.Tax = "none";
        fiscalLine127.TaxSum = BigDecimal.ZERO;
        fiscalLine127.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine127.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine127.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine127.Marking = marking127;
        kkm.Positions.add(fiscalLine127);

        Marking marking128 = new Marking();
        marking128.Code = "MDEwNDYwMDAwMDAwMDMyNzIxUzAwMDMyNx05M1RFU1Q=";

        FiscalLine fiscalLine128 = new FiscalLine();
        fiscalLine128.Name = "Молоко 1л.";
        fiscalLine128.Quantity = BigDecimal.ONE;
        fiscalLine128.Price = BigDecimal.ONE;
        fiscalLine128.Sum = new BigDecimal("1.0");
        fiscalLine128.Tax = "none";
        fiscalLine128.TaxSum = BigDecimal.ZERO;
        fiscalLine128.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine128.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine128.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine128.Marking = marking128;
        kkm.Positions.add(fiscalLine128);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("128.0");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
