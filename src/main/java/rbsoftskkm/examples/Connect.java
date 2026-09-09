package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class Connect extends Sample {

    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Информация о ККТ";
    public static final int SortOrder = 2;

    public SkkmConnector GetConnect() {
        kkm.DeviceName = deviceName;
        kkm.Connect();

        return kkm;
    }
}
