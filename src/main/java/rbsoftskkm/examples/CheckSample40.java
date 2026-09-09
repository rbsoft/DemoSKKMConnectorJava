package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample40 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Все виды штрихкода";

    public SkkmConnector PostCheckSample40() {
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
        fiscalLine.MeasurementUnit = "шт";
        kkm.Positions.add(fiscalLine);

        BarcodeLine barcodeLine = new BarcodeLine();
        barcodeLine.Type = "QR";
        barcodeLine.Barcode = "https://shop.ru/check";
        barcodeLine.Alignment = "center";
        kkm.Positions.add(barcodeLine);

        BarcodeLine barcodeLine2 = new BarcodeLine();
        barcodeLine2.Type = "EAN13";
        barcodeLine2.Barcode = "4601234567893";
        barcodeLine2.Alignment = "center";
        kkm.Positions.add(barcodeLine2);

        BarcodeLine barcodeLine3 = new BarcodeLine();
        barcodeLine3.Type = "EAN8";
        barcodeLine3.Barcode = "96385074";
        barcodeLine3.Alignment = "center";
        kkm.Positions.add(barcodeLine3);

        BarcodeLine barcodeLine4 = new BarcodeLine();
        barcodeLine4.Type = "CODE128";
        barcodeLine4.Barcode = "ABC-12345";
        barcodeLine4.Alignment = "center";
        kkm.Positions.add(barcodeLine4);

        BarcodeLine barcodeLine5 = new BarcodeLine();
        barcodeLine5.Type = "CODE39";
        barcodeLine5.Barcode = "CODE39-TEST";
        barcodeLine5.Alignment = "center";
        kkm.Positions.add(barcodeLine5);

        BarcodeLine barcodeLine6 = new BarcodeLine();
        barcodeLine6.Type = "CODE93";
        barcodeLine6.Barcode = "CODE93";
        barcodeLine6.Alignment = "center";
        kkm.Positions.add(barcodeLine6);

        BarcodeLine barcodeLine7 = new BarcodeLine();
        barcodeLine7.Type = "PDF417";
        barcodeLine7.Barcode = "pdf417-payload";
        barcodeLine7.Alignment = "center";
        kkm.Positions.add(barcodeLine7);

        BarcodeLine barcodeLine8 = new BarcodeLine();
        barcodeLine8.Type = "UPCA";
        barcodeLine8.Barcode = "012345678905";
        barcodeLine8.Alignment = "center";
        kkm.Positions.add(barcodeLine8);

        BarcodeLine barcodeLine9 = new BarcodeLine();
        barcodeLine9.Type = "UPCE";
        barcodeLine9.Barcode = "04252614";
        barcodeLine9.Alignment = "center";
        kkm.Positions.add(barcodeLine9);

        BarcodeLine barcodeLine10 = new BarcodeLine();
        barcodeLine10.Type = "ITF";
        barcodeLine10.Barcode = "1234567890";
        barcodeLine10.Alignment = "center";
        kkm.Positions.add(barcodeLine10);

        BarcodeLine barcodeLine11 = new BarcodeLine();
        barcodeLine11.Type = "CODABAR";
        barcodeLine11.Barcode = "A123456A";
        barcodeLine11.Alignment = "center";
        kkm.Positions.add(barcodeLine11);

        BarcodeLine barcodeLine12 = new BarcodeLine();
        barcodeLine12.Type = "CODE32";
        barcodeLine12.Barcode = "01234567";
        barcodeLine12.Alignment = "center";
        kkm.Positions.add(barcodeLine12);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("10.0");
        kkm.Payments = payments;

        kkm.PrintCheck();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
