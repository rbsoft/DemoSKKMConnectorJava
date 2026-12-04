package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class DeviceList extends Sample {
    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Список ККМ";
    public static final int SortOrder = 0;

    public SkkmConnector GetDeviceList() {
        if (connector.GetDeviceList().join()) {
            for (var kkt : connector.DeviceList)
                System.out.println("Имя ККТ: " + kkt.DeviceName + " Драйвер: " + kkt.Driver + " Статус: " + kkt.DeviceStatusDescription);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
