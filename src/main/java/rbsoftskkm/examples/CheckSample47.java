package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample47 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Все способы электронной оплаты (0-6)";

    public SkkmConnector PostCheckSample47() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        ElectronicPayment electronicPayment = new ElectronicPayment();
        electronicPayment.Amount = new BigDecimal("10");
        electronicPayment.PaymentMethod = ElectronicPaymentMethod.FullPrepayment;
        electronicPayment.Identifiers = "M=0";
        electronicPayment.AdditionalInformation = "Способ 0";
        kkm.ElectronicPayments.add(electronicPayment);

        ElectronicPayment electronicPayment2 = new ElectronicPayment();
        electronicPayment2.Amount = new BigDecimal("10");
        electronicPayment2.PaymentMethod = ElectronicPaymentMethod.PartialPrepayment;
        electronicPayment2.Identifiers = "M=1";
        electronicPayment2.AdditionalInformation = "Способ 1";
        kkm.ElectronicPayments.add(electronicPayment2);

        ElectronicPayment electronicPayment3 = new ElectronicPayment();
        electronicPayment3.Amount = new BigDecimal("10");
        electronicPayment3.PaymentMethod = ElectronicPaymentMethod.Advance;
        electronicPayment3.Identifiers = "M=2";
        electronicPayment3.AdditionalInformation = "Способ 2";
        kkm.ElectronicPayments.add(electronicPayment3);

        ElectronicPayment electronicPayment4 = new ElectronicPayment();
        electronicPayment4.Amount = new BigDecimal("10");
        electronicPayment4.PaymentMethod = ElectronicPaymentMethod.FullPayment;
        electronicPayment4.Identifiers = "M=3";
        electronicPayment4.AdditionalInformation = "Способ 3";
        kkm.ElectronicPayments.add(electronicPayment4);

        ElectronicPayment electronicPayment5 = new ElectronicPayment();
        electronicPayment5.Amount = new BigDecimal("10");
        electronicPayment5.PaymentMethod = ElectronicPaymentMethod.PartialPaymentAndCredit;
        electronicPayment5.Identifiers = "M=4";
        electronicPayment5.AdditionalInformation = "Способ 4";
        kkm.ElectronicPayments.add(electronicPayment5);

        ElectronicPayment electronicPayment6 = new ElectronicPayment();
        electronicPayment6.Amount = new BigDecimal("10");
        electronicPayment6.PaymentMethod = ElectronicPaymentMethod.CreditTransfer;
        electronicPayment6.Identifiers = "M=5";
        electronicPayment6.AdditionalInformation = "Способ 5";
        kkm.ElectronicPayments.add(electronicPayment6);

        ElectronicPayment electronicPayment7 = new ElectronicPayment();
        electronicPayment7.Amount = new BigDecimal("10");
        electronicPayment7.PaymentMethod = ElectronicPaymentMethod.CreditPayment;
        electronicPayment7.Identifiers = "M=6";
        electronicPayment7.AdditionalInformation = "Способ 6";
        kkm.ElectronicPayments.add(electronicPayment7);

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Вода 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("70");
        fiscalLine.Sum = new BigDecimal("70.0");
        fiscalLine.Tax = "none";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.ElectronicPayment = new BigDecimal("70");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
