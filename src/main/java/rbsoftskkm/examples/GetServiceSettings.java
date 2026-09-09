package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetServiceSettings extends Sample {

    public static final String GroupPath = "Администрирование|Служба";
    public static final String Title = "Получение настроек службы";
    public static final int SortOrder = 0;

    public SkkmConnector GetGetServiceSettings() {
        kkm.GetServiceSettings();

        return kkm;
    }
}
