package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class Status extends Sample {

    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Статус ККМ";
    public static final int SortOrder = 7;

    public SkkmConnector GetStatus() {
        kkm.DeviceName = deviceName;
        kkm.GetStatus();

        return kkm;
    }
}
