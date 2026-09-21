package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample64 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Комплексный чек: заголовочные реквизиты и атрибуты";

    public SkkmConnector PostCheckSample64() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;
        kkm.TimeZone = CheckTimeZone.MskPlus5;
        kkm.Electronically = true;
        kkm.OperationOnline = true;
        kkm.SenderEmail = "ivanov@mail.ru";
        kkm.SaleAddress = "г. Москва, ул. Ленина, д. 1";
        kkm.SaleLocation = "https://shop.ru";
        kkm.AdditionalAttribute = "fp-src";
        kkm.TextBefore = "before";
        kkm.TextAfter = "after";

        Customer customer = new Customer();
        customer.Info = "ООО Ромашка";
        customer.Vatin = "7701234560";
        customer.Email = "ivanov@mail.ru";
        customer.Phone = "+79001234567";
        kkm.Customer = customer;

        Industry industryAttribute = new Industry();
        industryAttribute.IdentifierFoiv = "030";
        industryAttribute.DocumentDate = "21.11.2023";
        industryAttribute.DocumentNumber = "1944";
        industryAttribute.AttributeValue = "UUID=8f3a9d1c-7e2b-4a5f-9c8d-1e2f3a4b5c6d&Time=1746530733410";
        kkm.IndustryAttribute = industryAttribute;

        UserAttribute userAttribute = new UserAttribute();
        userAttribute.Name = "НомерЗаказа";
        userAttribute.Value = "42";
        kkm.UserAttribute = userAttribute;

        OperationalAttribute operationalAttribute = new OperationalAttribute();
        operationalAttribute.DateTime = "19.08.2026";
        operationalAttribute.OperationId = 42;
        operationalAttribute.OperationData = "Оплата по договору";
        kkm.OperationalAttribute = operationalAttribute;

        ElectronicPayment electronicPayment = new ElectronicPayment();
        electronicPayment.Amount = new BigDecimal("100");
        electronicPayment.PaymentMethod = ElectronicPaymentMethod.FullPayment;
        electronicPayment.Identifiers = "RRN=1";
        electronicPayment.AdditionalInformation = "Карта *1234";
        kkm.ElectronicPayments.add(electronicPayment);

        TextLine textLine = new TextLine();
        textLine.Text = "Комплексный чек";
        textLine.Font = "Big";
        textLine.Alignment = "center";
        kkm.Positions.add(textLine);

        Vendor vendor = new Vendor();
        vendor.Name = "ООО Ромашка";
        vendor.Phones = new String[] { "+79001234567" };
        vendor.Vatin = "7701234560";

        Marking marking = new Marking();
        marking.Code = "MDEwNDYwNzAxMDM1MDI0NjIxNURzPkpSak5FIWpaIR05M2RHVno=";

        Industry industry = new Industry();
        industry.IdentifierFoiv = "030";
        industry.DocumentDate = "21.11.2023";
        industry.DocumentNumber = "1944";
        industry.AttributeValue = "UUID=8f3a9d1c-7e2b-4a5f-9c8d-1e2f3a4b5c6d&Time=1746530733410";

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Сыр";
        fiscalLine.Quantity = new BigDecimal("0.5");
        fiscalLine.Price = new BigDecimal("200");
        fiscalLine.Sum = new BigDecimal("100");
        fiscalLine.Tax = "10";
        fiscalLine.TaxSum = new BigDecimal("9.09");
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine.MeasurementUnit = "11";
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Kilogram;
        fiscalLine.AgentSign = AgentType.Agent;
        fiscalLine.Vendor = vendor;
        fiscalLine.Marking = marking;
        fiscalLine.Industry = industry;
        kkm.Positions.add(fiscalLine);

        FractionalQuantity fractional = new FractionalQuantity();
        fractional.Numerator = 1;
        fractional.Denominator = 4;

        FiscalLine fiscalLine2 = new FiscalLine();
        fiscalLine2.Name = "Молоко 1л.";
        fiscalLine2.Quantity = BigDecimal.ONE;
        fiscalLine2.Price = new BigDecimal("80");
        fiscalLine2.Sum = new BigDecimal("80");
        fiscalLine2.Tax = "20";
        fiscalLine2.TaxSum = BigDecimal.ZERO;
        fiscalLine2.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine2.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine2.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine2.Fractional = fractional;
        kkm.Positions.add(fiscalLine2);

        FiscalLine fiscalLine3 = new FiscalLine();
        fiscalLine3.Name = "Молоко 1л.";
        fiscalLine3.Quantity = new BigDecimal("2");
        fiscalLine3.Price = new BigDecimal("15");
        fiscalLine3.Sum = new BigDecimal("30");
        fiscalLine3.Tax = "22";
        fiscalLine3.TaxSum = new BigDecimal("5.41");
        fiscalLine3.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine3.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine3.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine3);

        BarcodeLine barcodeLine = new BarcodeLine();
        barcodeLine.Type = "QR";
        barcodeLine.Barcode = "https://shop.ru";
        barcodeLine.Alignment = "center";
        kkm.Positions.add(barcodeLine);

        PictureLine pictureLine = new PictureLine();
        pictureLine.Value = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNk+M9QDwADhgGAWjR9awAAAABJRU5ErkJggg==";
        pictureLine.Alignment = PictureAlignment.Right;
        kkm.Positions.add(pictureLine);

        SeparatorLine separatorLine = new SeparatorLine();
        separatorLine.LineStyle = LineStyle.Double;
        kkm.Positions.add(separatorLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("50");
        payments.ElectronicPayment = new BigDecimal("100");
        payments.AdvancePayment = new BigDecimal("50");
        payments.Credit = new BigDecimal("80");
        payments.CashProvision = new BigDecimal("65");
        kkm.Payments = payments;

        kkm.PrintCheck();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
