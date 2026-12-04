package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class CloseSessionRegistrationKM extends Sample {
    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Закрыть сессию КМ";
    public static final int SortOrder = 2;

    public SkkmConnector PostCloseSessionRegistrationKM() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        if (connector.CloseSessionRegistrationKM().join())
            System.out.println("Сессия регистрации КМ открыта");
        else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
