package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetCheckCorrection105List extends Sample {

    public static final String GroupPath = "Работа с ККМ|Корректировочные чеки|Корректировки ФФД 1.0.5";
    public static final String Title = "Список чеков коррекции 1.0.5";

    public SkkmConnector GetCheckCorrection105ListItems() {
        kkm.DeviceName = deviceName;
        kkm.GetCorrection105List();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
