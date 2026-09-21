package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSampleComplex extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Комплексный чек: товар, скидка, маркировка, частичное выбытие, подарочная карта, комиссия";

    public SkkmConnector PostCheckSampleComplex() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        Customer customer = new Customer();
        customer.Info = "ООО 'Рога и Копыта'";
        customer.Vatin = "500100732259";
        customer.Email = "kuznicov@mail.ru";
        kkm.Customer = customer;

        // 1. Простой товар — без скидок, маркировки, агента.
        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Батарейка АА, уп. 2шт.";
        fiscalLine.Quantity = new BigDecimal("2");
        fiscalLine.Price = new BigDecimal("50");
        fiscalLine.Sum = new BigDecimal("100");
        fiscalLine.Tax = "20";
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        kkm.Positions.add(fiscalLine);

        // 2. Строка со скидкой — DiscountSum заполнен, Sum меньше Price * Quantity.
        FiscalLine fiscalLine2 = new FiscalLine();
        fiscalLine2.Name = "Кофе в зёрнах, 1кг";
        fiscalLine2.Quantity = BigDecimal.ONE;
        fiscalLine2.Price = new BigDecimal("800");
        fiscalLine2.DiscountSum = new BigDecimal("50");
        fiscalLine2.Sum = new BigDecimal("750");
        fiscalLine2.Tax = "20";
        fiscalLine2.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine2.SignCalculationObject = SignCalculationObject.Goods;
        kkm.Positions.add(fiscalLine2);

        // 3. Маркированный, не подакцизный товар.
        Marking marking = new Marking();
        marking.Gs1m = "MDEwNDYwNzAxMDM1MDI0NjIxNURzPkpSak5FIWpaIR05M2RHVno=";

        FiscalLine fiscalLine3 = new FiscalLine();
        fiscalLine3.Name = "Футболка хлопковая, р.M";
        fiscalLine3.Quantity = BigDecimal.ONE;
        fiscalLine3.Price = new BigDecimal("1200");
        fiscalLine3.Sum = new BigDecimal("1200");
        fiscalLine3.Tax = "20";
        fiscalLine3.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine3.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine3.MeasurementUnit = "0";
        fiscalLine3.Marking = marking;
        fiscalLine3.MarkingCode = "MDEwNDYwNzAxMDM1MDI0NjIxNURzPkpSak5FIWpaIR05M2RHVno=";
        kkm.Positions.add(fiscalLine3);

        // 4. Частичное выбытие маркированной единицы: отрез 2 м из рулона 50 м.
        Marking marking2 = new Marking();
        marking2.Gs1m = "0104607010350246215Ds>JRjNE!jZ! 93dGVz";

        FractionalQuantity fractional = new FractionalQuantity();
        fractional.Numerator = 2;
        fractional.Denominator = 50;

        FiscalLine fiscalLine4 = new FiscalLine();
        fiscalLine4.Name = "Ткань костюмная (рулон 50м)";
        fiscalLine4.Quantity = new BigDecimal("2");
        fiscalLine4.Price = new BigDecimal("100");
        fiscalLine4.Sum = new BigDecimal("200");
        fiscalLine4.Tax = "20";
        fiscalLine4.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine4.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine4.MeasurementUnit = "0";
        fiscalLine4.Marking = marking2;
        fiscalLine4.MarkingCode = "0104607010350246215Ds>JRjNE!jZ! 93dGVz";
        fiscalLine4.Fractional = fractional;
        kkm.Positions.add(fiscalLine4);

        // 5. Подарочная карта — по 54-ФЗ это аванс, а не товар.
        FiscalLine fiscalLine5 = new FiscalLine();
        fiscalLine5.Name = "Подарочная карта номиналом 1000 руб.";
        fiscalLine5.Quantity = BigDecimal.ONE;
        fiscalLine5.Price = new BigDecimal("1000");
        fiscalLine5.Sum = new BigDecimal("1000");
        fiscalLine5.Tax = "20";
        fiscalLine5.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine5.SignCalculationObject = SignCalculationObject.Advance;
        kkm.Positions.add(fiscalLine5);

        // 6. Комиссионный товар: признак агента и данные комитента.
        Vendor vendor = new Vendor();
        vendor.Name = "ИП Сидоров Сидор Сидорович";
        vendor.Vatin = "500100732200";
        vendor.Phones = new String[] { "+79001234567" };

        FiscalLine fiscalLine6 = new FiscalLine();
        fiscalLine6.Name = "Часы наручные (комиссионный товар)";
        fiscalLine6.Quantity = BigDecimal.ONE;
        fiscalLine6.Price = new BigDecimal("3500");
        fiscalLine6.Sum = new BigDecimal("3500");
        fiscalLine6.Tax = "20";
        fiscalLine6.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine6.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine6.AgentSign = AgentType.Commissioner;
        fiscalLine6.Vendor = vendor;
        kkm.Positions.add(fiscalLine6);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("3750");
        payments.ElectronicPayment = new BigDecimal("3000");
        kkm.Payments = payments;

        kkm.PrintCheck();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
