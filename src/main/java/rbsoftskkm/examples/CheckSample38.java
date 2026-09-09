package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample38 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Сведения об оплате безналичными";

    public SkkmConnector PostCheckSample38() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        ElectronicPayment electronicPayment = new ElectronicPayment();
        electronicPayment.Amount = new BigDecimal("60");
        electronicPayment.PaymentMethod = ElectronicPaymentMethod.FullPayment;
        electronicPayment.Identifiers = "RRN=123456789012";
        electronicPayment.AdditionalInformation = "Карта *1234";
        kkm.ElectronicPayments.add(electronicPayment);

        ElectronicPayment electronicPayment2 = new ElectronicPayment();
        electronicPayment2.Amount = new BigDecimal("40");
        electronicPayment2.PaymentMethod = ElectronicPaymentMethod.FullPayment;
        electronicPayment2.Identifiers = "RRN=987654321000";
        electronicPayment2.AdditionalInformation = "СБП";
        kkm.ElectronicPayments.add(electronicPayment2);

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Вода 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("100");
        fiscalLine.Sum = new BigDecimal("100.0");
        fiscalLine.Tax = "none";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.ElectronicPayment = new BigDecimal("100");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
