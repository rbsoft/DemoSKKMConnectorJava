package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;

public class OpenShift extends Sample {

    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Открыть смену";
    public static final int SortOrder = 0;

    public SkkmConnector PostOpenShift() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.OpenShift();

        return kkm;
    }
}
