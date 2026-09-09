package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;

public class PrintCheckCopy extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков";
    public static final String Title = "Копия последнего чека";
    public static final int SortOrder = 2;

    public SkkmConnector PostPrintCheckCopy() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        return kkm;
    }
}
