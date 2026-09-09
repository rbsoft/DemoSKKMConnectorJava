package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample22 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Данные платёжного агента и поставщика в заголовке";

    public SkkmConnector PostCheckSample22() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;
        kkm.AgentSign = AgentType.PaymentAgent;

        Agent agent = new Agent();
        agent.PayingAgentOperation = "Приём платежей";
        agent.PayingAgentPhone = new String[] { "+79001234567" };
        agent.ReceivePaymentsOperatorPhone = new String[] { "+79001234567" };
        kkm.Agent = agent;

        Vendor vendor = new Vendor();
        vendor.Name = "ООО Ромашка";
        vendor.Phones = new String[] { "+79001234567" };
        vendor.Vatin = "7701234560";
        kkm.Vendor = vendor;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Услуга";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("90");
        fiscalLine.Sum = new BigDecimal("90.0");
        fiscalLine.Tax = "none";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Service;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine.AgentSign = AgentType.PaymentAgent;
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("90.0");
        kkm.Payments = payments;

        kkm.PrintCheck();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
