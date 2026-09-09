package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class OverAll extends Sample {

    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Общие счётчики";
    public static final int SortOrder = 13;

    public SkkmConnector GetOverAll() {
        kkm.DeviceName = deviceName;
        kkm.GetOverAll();

        return kkm;
    }
}
