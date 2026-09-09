package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample63 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Заполненный goodCodeData";

    public SkkmConnector PostCheckSample63() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        Marking marking = new Marking();
        marking.Gtin = "04670540176099";
        marking.StampType = "05";
        marking.Stamp = "RU-ABC/1234567890123456";
        marking.SerialNumber = "5kX9mP2vQ7nR";
        marking.Code = "MDEwNDYwNzAxMDM1MDI0NjIxNURzPkpSak5FIWpaIR05M2RHVno=";
        marking.Barcode = "4670540176099";
        marking.Ean13 = "NDY3MDU0MDE3NjA5OQ==";
        marking.Gs1m = "MDEwNDYwNzAxMDM1MDI0NjIxNURzPkpSak5FIWpaIR05M2RHVno=";

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Молоко 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("40");
        fiscalLine.Sum = new BigDecimal("40.0");
        fiscalLine.Tax = "none";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine.Marking = marking;
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("40.0");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
