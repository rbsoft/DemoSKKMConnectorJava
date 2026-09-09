package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetFiscalizationList extends Sample {

    public static final String GroupPath = "Работа с ККМ|Фискализация";
    public static final String Title = "Список фискализаций";
    public static final int SortOrder = 3;

    public SkkmConnector GetGetFiscalizationList() {
        kkm.DeviceName = deviceName;
        kkm.GetFiscalizationList();

        return kkm;
    }
}
