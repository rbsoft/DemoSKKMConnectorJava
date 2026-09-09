package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;

public class CloseShift extends Sample {

    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Закрыть смену";
    public static final int SortOrder = 4;

    public SkkmConnector PostCloseShift() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.CloseShift();

        return kkm;
    }
}
