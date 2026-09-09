package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class ShiftStatus extends Sample {

    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Статус смены";
    public static final int SortOrder = 8;

    public SkkmConnector GetShiftStatus() {
        kkm.DeviceName = deviceName;
        kkm.GetShiftStatus();

        return kkm;
    }
}
