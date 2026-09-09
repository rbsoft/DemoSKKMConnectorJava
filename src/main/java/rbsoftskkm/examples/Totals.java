package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class Totals extends Sample {

    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Итоги смены";
    public static final int SortOrder = 9;

    public SkkmConnector GetTotals() {
        kkm.DeviceName = deviceName;
        kkm.GetTotals();

        return kkm;
    }
}
