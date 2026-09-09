package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import java.math.BigDecimal;

public class CashOut extends Sample {

    public static final String GroupPath = "Работа с ККМ|Денежный ящик";
    public static final String Title = "Выемка";
    public static final int SortOrder = 6;

    public SkkmConnector PostCashOut() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.CashAmount = new BigDecimal("500");
        kkm.CashOut();

        return kkm;
    }
}
