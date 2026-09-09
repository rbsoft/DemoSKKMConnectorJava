package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample42 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Чек с нефискальными строками";

    public SkkmConnector PostCheckSample42() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        TextLine textLine = new TextLine();
        textLine.Text = "Заголовок чека";
        textLine.Font = "H1";
        textLine.Alignment = "center";
        kkm.Positions.add(textLine);

        SeparatorLine separatorLine = new SeparatorLine();
        separatorLine.LineStyle = LineStyle.Solid;
        kkm.Positions.add(separatorLine);

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Вода 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("50");
        fiscalLine.Sum = new BigDecimal("50.0");
        fiscalLine.Tax = "20";
        fiscalLine.TaxSum = new BigDecimal("8.33");
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine);

        TextLine textLine2 = new TextLine();
        textLine2.Text = "Спасибо за покупку";
        textLine2.Font = "Small";
        textLine2.Alignment = "center";
        kkm.Positions.add(textLine2);

        BarcodeLine barcodeLine = new BarcodeLine();
        barcodeLine.Type = "QR";
        barcodeLine.Barcode = "https://shop.ru/loyalty";
        barcodeLine.Alignment = "center";
        kkm.Positions.add(barcodeLine);

        BarcodeLine barcodeLine2 = new BarcodeLine();
        barcodeLine2.Type = "EAN13";
        barcodeLine2.Barcode = "4601234567890";
        barcodeLine2.Alignment = "left";
        kkm.Positions.add(barcodeLine2);

        PictureLine pictureLine = new PictureLine();
        pictureLine.Value = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNk+M9QDwADhgGAWjR9awAAAABJRU5ErkJggg==";
        pictureLine.Alignment = PictureAlignment.Center;
        pictureLine.Width = 1;
        pictureLine.Height = 1;
        kkm.Positions.add(pictureLine);

        SeparatorLine separatorLine2 = new SeparatorLine();
        separatorLine2.LineStyle = LineStyle.Bold;
        kkm.Positions.add(separatorLine2);

        SeparatorLine separatorLine3 = new SeparatorLine();
        separatorLine3.LineStyle = LineStyle.Dashed;
        kkm.Positions.add(separatorLine3);

        SeparatorLine separatorLine4 = new SeparatorLine();
        separatorLine4.LineStyle = LineStyle.Dotted;
        kkm.Positions.add(separatorLine4);

        SeparatorLine separatorLine5 = new SeparatorLine();
        separatorLine5.LineStyle = LineStyle.Double;
        kkm.Positions.add(separatorLine5);

        TextLine textLine3 = new TextLine();
        textLine3.Text = "https://nalog.gov.ru";
        kkm.Positions.add(textLine3);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("50.0");
        kkm.Payments = payments;

        kkm.PrintCheck();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
