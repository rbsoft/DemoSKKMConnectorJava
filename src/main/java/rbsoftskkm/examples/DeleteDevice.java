package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class DeleteDevice extends Sample {

    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Удаление ККТ";
    public static final int SortOrder = 4;

    public SkkmConnector DeleteDeleteDevice() {
        kkm.DeviceName = deviceName;
        kkm.DeleteDevice();

        return kkm;
    }
}
