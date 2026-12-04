package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class OpenSessionRegistrationKM extends Sample {
    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Открыть сессию КМ";
    public static final int SortOrder = 1;

    public SkkmConnector PostOpenSessionRegistrationKM() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        if (connector.OpenSessionRegistrationKM().join())
            System.out.println("Сессия регистрации КМ открыта");
        else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
