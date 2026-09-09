package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetDeviceListByPool extends Sample {

    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Список ККТ по пулу";
    public static final int SortOrder = 1;

    public SkkmConnector GetGetDeviceListByPool() {
        kkm.PoolName = "pool";
        kkm.GetDeviceListByPool();

        return kkm;
    }
}
