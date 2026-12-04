package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetVersion extends Sample {
    public static final String GroupPath = "Служебные";
    public static final String Title = "Текущая версия сервера";
    public static final int SortOrder = 1;

    public SkkmConnector GetGetVersion() {
        if (connector.GetVersion().join()) {
            System.out.println("Версия Сервера ККМ: " + connector.ServerVersion);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
