package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class OpenSessionRegistrationKM extends Sample {

    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Открыть сессию КМ";

    public SkkmConnector PostOpenSessionRegistrationKM() {
        kkm.DeviceName = deviceName;
        kkm.OpenSessionRegistrationKM();

        return kkm;
    }
}
