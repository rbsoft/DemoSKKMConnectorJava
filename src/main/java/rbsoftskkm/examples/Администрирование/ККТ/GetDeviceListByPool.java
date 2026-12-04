package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetDeviceListByPool extends Sample {
    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Список ККТ по пулу";
    public static final int SortOrder = 1;

    public SkkmConnector GetGetDeviceListByPool() {
        // Имя пула ККТ на сервере СККМ:
        connector.Pool = pool;
        if (connector.GetDeviceListByPool().join()) {
            for (var kkt : connector.DeviceList)
                System.out.println("Имя ККТ: " + kkt.DeviceName + " Драйвер: " + kkt.Driver + " Статус: " + kkt.DeviceStatusDescription);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
