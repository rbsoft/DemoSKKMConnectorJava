package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetVersion extends Sample {

    public static final String GroupPath = "Служебные";
    public static final String Title = "Текущая версия сервера";
    public static final int SortOrder = 1;

    public SkkmConnector GetGetVersion() {
        kkm.GetVersion();

        return kkm;
    }
}
