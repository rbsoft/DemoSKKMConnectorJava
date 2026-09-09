package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample37 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Все значения мер количества";

    public SkkmConnector PostCheckSample37() {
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
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("10");
        fiscalLine.Sum = new BigDecimal("10.0");
        fiscalLine.Tax = "none";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine);

        FiscalLine fiscalLine2 = new FiscalLine();
        fiscalLine2.Name = "Сахар 500г.";
        fiscalLine2.Quantity = new BigDecimal("0.5");
        fiscalLine2.Price = new BigDecimal("10");
        fiscalLine2.Sum = new BigDecimal("5.0");
        fiscalLine2.Tax = "none";
        fiscalLine2.TaxSum = BigDecimal.ZERO;
        fiscalLine2.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine2.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine2.MeasurementUnit = "10";
        fiscalLine2.MeasureOfQuantity = MeasureOfQuantity.Gram;
        kkm.Positions.add(fiscalLine2);

        FiscalLine fiscalLine3 = new FiscalLine();
        fiscalLine3.Name = "Мука 0.5кг.";
        fiscalLine3.Quantity = new BigDecimal("0.5");
        fiscalLine3.Price = new BigDecimal("10");
        fiscalLine3.Sum = new BigDecimal("5.0");
        fiscalLine3.Tax = "none";
        fiscalLine3.TaxSum = BigDecimal.ZERO;
        fiscalLine3.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine3.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine3.MeasurementUnit = "11";
        fiscalLine3.MeasureOfQuantity = MeasureOfQuantity.Kilogram;
        kkm.Positions.add(fiscalLine3);

        FiscalLine fiscalLine4 = new FiscalLine();
        fiscalLine4.Name = "Песок 0.5т.";
        fiscalLine4.Quantity = new BigDecimal("0.5");
        fiscalLine4.Price = new BigDecimal("10");
        fiscalLine4.Sum = new BigDecimal("5.0");
        fiscalLine4.Tax = "none";
        fiscalLine4.TaxSum = BigDecimal.ZERO;
        fiscalLine4.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine4.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine4.MeasurementUnit = "12";
        fiscalLine4.MeasureOfQuantity = MeasureOfQuantity.Tonne;
        kkm.Positions.add(fiscalLine4);

        FiscalLine fiscalLine5 = new FiscalLine();
        fiscalLine5.Name = "Ткань 0.5см.";
        fiscalLine5.Quantity = new BigDecimal("0.5");
        fiscalLine5.Price = new BigDecimal("10");
        fiscalLine5.Sum = new BigDecimal("5.0");
        fiscalLine5.Tax = "none";
        fiscalLine5.TaxSum = BigDecimal.ZERO;
        fiscalLine5.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine5.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine5.MeasurementUnit = "20";
        fiscalLine5.MeasureOfQuantity = MeasureOfQuantity.Centimeter;
        kkm.Positions.add(fiscalLine5);

        FiscalLine fiscalLine6 = new FiscalLine();
        fiscalLine6.Name = "Ткань 0.5дм.";
        fiscalLine6.Quantity = new BigDecimal("0.5");
        fiscalLine6.Price = new BigDecimal("10");
        fiscalLine6.Sum = new BigDecimal("5.0");
        fiscalLine6.Tax = "none";
        fiscalLine6.TaxSum = BigDecimal.ZERO;
        fiscalLine6.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine6.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine6.MeasurementUnit = "21";
        fiscalLine6.MeasureOfQuantity = MeasureOfQuantity.Decimeter;
        kkm.Positions.add(fiscalLine6);

        FiscalLine fiscalLine7 = new FiscalLine();
        fiscalLine7.Name = "Ткань 0.5м.";
        fiscalLine7.Quantity = new BigDecimal("0.5");
        fiscalLine7.Price = new BigDecimal("10");
        fiscalLine7.Sum = new BigDecimal("5.0");
        fiscalLine7.Tax = "none";
        fiscalLine7.TaxSum = BigDecimal.ZERO;
        fiscalLine7.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine7.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine7.MeasurementUnit = "22";
        fiscalLine7.MeasureOfQuantity = MeasureOfQuantity.Meter;
        kkm.Positions.add(fiscalLine7);

        FiscalLine fiscalLine8 = new FiscalLine();
        fiscalLine8.Name = "Плитка 0.5кв.см";
        fiscalLine8.Quantity = new BigDecimal("0.5");
        fiscalLine8.Price = new BigDecimal("10");
        fiscalLine8.Sum = new BigDecimal("5.0");
        fiscalLine8.Tax = "none";
        fiscalLine8.TaxSum = BigDecimal.ZERO;
        fiscalLine8.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine8.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine8.MeasurementUnit = "30";
        fiscalLine8.MeasureOfQuantity = MeasureOfQuantity.SquareCentimeter;
        kkm.Positions.add(fiscalLine8);

        FiscalLine fiscalLine9 = new FiscalLine();
        fiscalLine9.Name = "Плитка 0.5кв.дм";
        fiscalLine9.Quantity = new BigDecimal("0.5");
        fiscalLine9.Price = new BigDecimal("10");
        fiscalLine9.Sum = new BigDecimal("5.0");
        fiscalLine9.Tax = "none";
        fiscalLine9.TaxSum = BigDecimal.ZERO;
        fiscalLine9.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine9.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine9.MeasurementUnit = "31";
        fiscalLine9.MeasureOfQuantity = MeasureOfQuantity.SquareDecimeter;
        kkm.Positions.add(fiscalLine9);

        FiscalLine fiscalLine10 = new FiscalLine();
        fiscalLine10.Name = "Плитка 0.5кв.м";
        fiscalLine10.Quantity = new BigDecimal("0.5");
        fiscalLine10.Price = new BigDecimal("10");
        fiscalLine10.Sum = new BigDecimal("5.0");
        fiscalLine10.Tax = "none";
        fiscalLine10.TaxSum = BigDecimal.ZERO;
        fiscalLine10.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine10.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine10.MeasurementUnit = "32";
        fiscalLine10.MeasureOfQuantity = MeasureOfQuantity.SquareMeter;
        kkm.Positions.add(fiscalLine10);

        FiscalLine fiscalLine11 = new FiscalLine();
        fiscalLine11.Name = "Масло 0.5мл.";
        fiscalLine11.Quantity = new BigDecimal("0.5");
        fiscalLine11.Price = new BigDecimal("10");
        fiscalLine11.Sum = new BigDecimal("5.0");
        fiscalLine11.Tax = "none";
        fiscalLine11.TaxSum = BigDecimal.ZERO;
        fiscalLine11.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine11.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine11.MeasurementUnit = "40";
        fiscalLine11.MeasureOfQuantity = MeasureOfQuantity.Milliliter;
        kkm.Positions.add(fiscalLine11);

        FiscalLine fiscalLine12 = new FiscalLine();
        fiscalLine12.Name = "Молоко 0.5л.";
        fiscalLine12.Quantity = new BigDecimal("0.5");
        fiscalLine12.Price = new BigDecimal("10");
        fiscalLine12.Sum = new BigDecimal("5.0");
        fiscalLine12.Tax = "none";
        fiscalLine12.TaxSum = BigDecimal.ZERO;
        fiscalLine12.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine12.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine12.MeasurementUnit = "41";
        fiscalLine12.MeasureOfQuantity = MeasureOfQuantity.Liter;
        kkm.Positions.add(fiscalLine12);

        FiscalLine fiscalLine13 = new FiscalLine();
        fiscalLine13.Name = "Газ 0.5м3";
        fiscalLine13.Quantity = new BigDecimal("0.5");
        fiscalLine13.Price = new BigDecimal("10");
        fiscalLine13.Sum = new BigDecimal("5.0");
        fiscalLine13.Tax = "none";
        fiscalLine13.TaxSum = BigDecimal.ZERO;
        fiscalLine13.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine13.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine13.MeasurementUnit = "42";
        fiscalLine13.MeasureOfQuantity = MeasureOfQuantity.CubicMeter;
        kkm.Positions.add(fiscalLine13);

        FiscalLine fiscalLine14 = new FiscalLine();
        fiscalLine14.Name = "Электроэнергия";
        fiscalLine14.Quantity = new BigDecimal("0.5");
        fiscalLine14.Price = new BigDecimal("10");
        fiscalLine14.Sum = new BigDecimal("5.0");
        fiscalLine14.Tax = "none";
        fiscalLine14.TaxSum = BigDecimal.ZERO;
        fiscalLine14.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine14.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine14.MeasurementUnit = "50";
        fiscalLine14.MeasureOfQuantity = MeasureOfQuantity.KilowattHour;
        kkm.Positions.add(fiscalLine14);

        FiscalLine fiscalLine15 = new FiscalLine();
        fiscalLine15.Name = "Тепло";
        fiscalLine15.Quantity = new BigDecimal("0.5");
        fiscalLine15.Price = new BigDecimal("10");
        fiscalLine15.Sum = new BigDecimal("5.0");
        fiscalLine15.Tax = "none";
        fiscalLine15.TaxSum = BigDecimal.ZERO;
        fiscalLine15.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine15.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine15.MeasurementUnit = "51";
        fiscalLine15.MeasureOfQuantity = MeasureOfQuantity.Gigacalorie;
        kkm.Positions.add(fiscalLine15);

        FiscalLine fiscalLine16 = new FiscalLine();
        fiscalLine16.Name = "Аренда, сутки";
        fiscalLine16.Quantity = new BigDecimal("0.5");
        fiscalLine16.Price = new BigDecimal("10");
        fiscalLine16.Sum = new BigDecimal("5.0");
        fiscalLine16.Tax = "none";
        fiscalLine16.TaxSum = BigDecimal.ZERO;
        fiscalLine16.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine16.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine16.MeasurementUnit = "70";
        fiscalLine16.MeasureOfQuantity = MeasureOfQuantity.Day;
        kkm.Positions.add(fiscalLine16);

        FiscalLine fiscalLine17 = new FiscalLine();
        fiscalLine17.Name = "Аренда, час";
        fiscalLine17.Quantity = new BigDecimal("0.5");
        fiscalLine17.Price = new BigDecimal("10");
        fiscalLine17.Sum = new BigDecimal("5.0");
        fiscalLine17.Tax = "none";
        fiscalLine17.TaxSum = BigDecimal.ZERO;
        fiscalLine17.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine17.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine17.MeasurementUnit = "71";
        fiscalLine17.MeasureOfQuantity = MeasureOfQuantity.Hour;
        kkm.Positions.add(fiscalLine17);

        FiscalLine fiscalLine18 = new FiscalLine();
        fiscalLine18.Name = "Аренда, мин.";
        fiscalLine18.Quantity = new BigDecimal("0.5");
        fiscalLine18.Price = new BigDecimal("10");
        fiscalLine18.Sum = new BigDecimal("5.0");
        fiscalLine18.Tax = "none";
        fiscalLine18.TaxSum = BigDecimal.ZERO;
        fiscalLine18.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine18.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine18.MeasurementUnit = "72";
        fiscalLine18.MeasureOfQuantity = MeasureOfQuantity.Minute;
        kkm.Positions.add(fiscalLine18);

        FiscalLine fiscalLine19 = new FiscalLine();
        fiscalLine19.Name = "Аренда, сек.";
        fiscalLine19.Quantity = new BigDecimal("0.5");
        fiscalLine19.Price = new BigDecimal("10");
        fiscalLine19.Sum = new BigDecimal("5.0");
        fiscalLine19.Tax = "none";
        fiscalLine19.TaxSum = BigDecimal.ZERO;
        fiscalLine19.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine19.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine19.MeasurementUnit = "73";
        fiscalLine19.MeasureOfQuantity = MeasureOfQuantity.Second;
        kkm.Positions.add(fiscalLine19);

        FiscalLine fiscalLine20 = new FiscalLine();
        fiscalLine20.Name = "Файл, КБ";
        fiscalLine20.Quantity = new BigDecimal("0.5");
        fiscalLine20.Price = new BigDecimal("10");
        fiscalLine20.Sum = new BigDecimal("5.0");
        fiscalLine20.Tax = "none";
        fiscalLine20.TaxSum = BigDecimal.ZERO;
        fiscalLine20.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine20.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine20.MeasurementUnit = "80";
        fiscalLine20.MeasureOfQuantity = MeasureOfQuantity.Kilobyte;
        kkm.Positions.add(fiscalLine20);

        FiscalLine fiscalLine21 = new FiscalLine();
        fiscalLine21.Name = "Файл, МБ";
        fiscalLine21.Quantity = new BigDecimal("0.5");
        fiscalLine21.Price = new BigDecimal("10");
        fiscalLine21.Sum = new BigDecimal("5.0");
        fiscalLine21.Tax = "none";
        fiscalLine21.TaxSum = BigDecimal.ZERO;
        fiscalLine21.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine21.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine21.MeasurementUnit = "81";
        fiscalLine21.MeasureOfQuantity = MeasureOfQuantity.Megabyte;
        kkm.Positions.add(fiscalLine21);

        FiscalLine fiscalLine22 = new FiscalLine();
        fiscalLine22.Name = "Файл, ГБ";
        fiscalLine22.Quantity = new BigDecimal("0.5");
        fiscalLine22.Price = new BigDecimal("10");
        fiscalLine22.Sum = new BigDecimal("5.0");
        fiscalLine22.Tax = "none";
        fiscalLine22.TaxSum = BigDecimal.ZERO;
        fiscalLine22.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine22.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine22.MeasurementUnit = "82";
        fiscalLine22.MeasureOfQuantity = MeasureOfQuantity.Gigabyte;
        kkm.Positions.add(fiscalLine22);

        FiscalLine fiscalLine23 = new FiscalLine();
        fiscalLine23.Name = "Файл, ТБ";
        fiscalLine23.Quantity = new BigDecimal("0.5");
        fiscalLine23.Price = new BigDecimal("10");
        fiscalLine23.Sum = new BigDecimal("5.0");
        fiscalLine23.Tax = "none";
        fiscalLine23.TaxSum = BigDecimal.ZERO;
        fiscalLine23.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine23.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine23.MeasurementUnit = "83";
        fiscalLine23.MeasureOfQuantity = MeasureOfQuantity.Terabyte;
        kkm.Positions.add(fiscalLine23);

        FiscalLine fiscalLine24 = new FiscalLine();
        fiscalLine24.Name = "Прочее";
        fiscalLine24.Quantity = new BigDecimal("0.5");
        fiscalLine24.Price = new BigDecimal("10");
        fiscalLine24.Sum = new BigDecimal("5.0");
        fiscalLine24.Tax = "none";
        fiscalLine24.TaxSum = BigDecimal.ZERO;
        fiscalLine24.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine24.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine24.MeasurementUnit = "255";
        fiscalLine24.MeasureOfQuantity = MeasureOfQuantity.Other;
        kkm.Positions.add(fiscalLine24);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("125.0");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
