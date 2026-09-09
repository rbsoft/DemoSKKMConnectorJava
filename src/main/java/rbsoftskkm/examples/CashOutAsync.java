package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import java.math.BigDecimal;

public class CashOutAsync extends Sample {

    public static final String GroupPath = "Работа с ККМ|Денежный ящик";
    public static final String Title = "Асинхронная выемка наличных";
    public static final int SortOrder = 7;

    public SkkmConnector PostCashOutAsync() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.CashAmount = new BigDecimal("500");
        kkm.CashOutAsync();

        return kkm;
    }
}
