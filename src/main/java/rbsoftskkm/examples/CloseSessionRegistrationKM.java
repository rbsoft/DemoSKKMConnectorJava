package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class CloseSessionRegistrationKM extends Sample {

    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Закрыть сессию КМ";

    public SkkmConnector PostCloseSessionRegistrationKM() {
        kkm.DeviceName = deviceName;
        kkm.CloseSessionRegistrationKM();

        return kkm;
    }
}
