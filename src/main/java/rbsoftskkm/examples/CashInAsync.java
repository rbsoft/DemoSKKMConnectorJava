package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import java.math.BigDecimal;

public class CashInAsync extends Sample {

    public static final String GroupPath = "Работа с ККМ|Денежный ящик";
    public static final String Title = "Асинхронное внесение наличных";
    public static final int SortOrder = 3;

    public SkkmConnector PostCashInAsync() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.CashAmount = new BigDecimal("1000");
        kkm.CashInAsync();

        return kkm;
    }
}
