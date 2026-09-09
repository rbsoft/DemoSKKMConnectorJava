package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class Ping extends Sample {

    public static final String GroupPath = "Служебные";
    public static final String Title = "Проверка доступности сервера";
    public static final int SortOrder = 0;

    public SkkmConnector GetPing() {
        kkm.Ping();

        return kkm;
    }
}
