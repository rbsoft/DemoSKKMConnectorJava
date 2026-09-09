package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;

public class OpenShiftAsync extends Sample {

    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Открыть смену (async)";
    public static final int SortOrder = 3;

    public SkkmConnector PostOpenShiftAsync() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.OpenShiftAsync();

        return kkm;
    }
}
