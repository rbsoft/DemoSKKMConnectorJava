package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class RebootDevice extends Sample {

    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Перезапуск ККТ";
    public static final int SortOrder = 10;

    public SkkmConnector PostRebootDevice() {
        kkm.DeviceName = deviceName;
        kkm.RebootDevice();

        return kkm;
    }
}
