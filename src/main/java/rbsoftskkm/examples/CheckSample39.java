package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample39 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Электронный чек";

    public SkkmConnector PostCheckSample39() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;
        kkm.TimeZone = CheckTimeZone.Msk;
        kkm.Electronically = true;
        kkm.OperationOnline = true;
        kkm.SenderEmail = "ivanov@mail.ru";
        kkm.SaleAddress = "г. Москва, ул. Ленина, д. 1";
        kkm.SaleLocation = "https://shop.ru";
        kkm.AdditionalAttribute = "6702704322";
        kkm.TextBefore = "Текст до товаров";
        kkm.TextAfter = "Текст после товаров";

        Customer customer = new Customer();
        customer.Info = "Иванов И. И.";
        customer.Vatin = "500100732259";
        customer.Email = "ivanov@mail.ru";
        customer.Phone = "+79001234567";
        customer.DateOfBirth = "01.01.1990";
        customer.Citizenship = "643";
        customer.DocumentTypeCode = "21";
        customer.DocumentData = "4509 123456";
        customer.Address = "г. Москва, ул. Ленина, д. 1";
        kkm.Customer = customer;

        Industry industry = new Industry();
        industry.IdentifierFoiv = "030";
        industry.DocumentDate = "21.11.2023";
        industry.DocumentNumber = "1944";
        industry.AttributeValue = "UUID=8f3a9d1c-7e2b-4a5f-9c8d-1e2f3a4b5c6d&Time=1746530733410";
        kkm.IndustryAttribute = industry;

        UserAttribute userAttribute = new UserAttribute();
        userAttribute.Name = "НомерЗаказа";
        userAttribute.Value = "42";
        kkm.UserAttribute = userAttribute;

        OperationalAttribute operationalAttribute = new OperationalAttribute();
        operationalAttribute.DateTime = "03.07.2026";
        operationalAttribute.OperationId = 1;
        operationalAttribute.OperationData = "Оплата по договору";
        kkm.OperationalAttribute = operationalAttribute;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Услуга";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("250");
        fiscalLine.Sum = new BigDecimal("250.0");
        fiscalLine.Tax = "20";
        fiscalLine.TaxSum = new BigDecimal("41.67");
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Service;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("250.0");
        kkm.Payments = payments;

        kkm.PrintCheck();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
