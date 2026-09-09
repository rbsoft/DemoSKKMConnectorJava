package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class DeviceList extends Sample {

    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Список ККМ";
    public static final int SortOrder = 0;

    public SkkmConnector GetDeviceList() {
        kkm.GetDeviceList();

        return kkm;
    }
}
