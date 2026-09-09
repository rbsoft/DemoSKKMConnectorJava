package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import java.math.BigDecimal;

public class CashIn extends Sample {

    public static final String GroupPath = "Работа с ККМ|Денежный ящик";
    public static final String Title = "Внесение";
    public static final int SortOrder = 2;

    public SkkmConnector PostCashIn() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.CashAmount = new BigDecimal("1000");
        kkm.CashIn();

        return kkm;
    }
}
