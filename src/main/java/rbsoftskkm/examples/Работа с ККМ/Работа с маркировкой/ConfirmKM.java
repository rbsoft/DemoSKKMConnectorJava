package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class ConfirmKM extends Sample {
    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Подтвердить КМ";
    public static final int SortOrder = 5;

    public SkkmConnector PostConfirmKM() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // Guid запроса
        connector.Guid = guid;
        // Тип подтверждения
        connector.ConfirmationType = confirmationType;
        if (connector.ConfirmKM().join())
            System.out.println("КМ подтвержден");
        else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
