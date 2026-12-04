package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class Ping extends Sample {
    public static final String GroupPath = "Служебные";
    public static final String Title = "Проверка доступности сервера";
    public static final int SortOrder = 0;

    public SkkmConnector GetPing() {
        if (connector.Ping().join()) {
            System.out.println("Название продукта: " + connector.Product);
            System.out.println("Версия Сервера ККМ: " + connector.ServerVersion);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
