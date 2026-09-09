package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class VerifyMarking extends Sample {

    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Проверка КМ (verify)";

    public SkkmConnector PostVerifyMarking() {
        kkm.DeviceName = deviceName;
        kkm.MarkingCodes.clear();
        kkm.MarkingCodes.add("0104670540176099215'W9Um93dGVz");
        kkm.VerifyMarking();

        return kkm;
    }
}
