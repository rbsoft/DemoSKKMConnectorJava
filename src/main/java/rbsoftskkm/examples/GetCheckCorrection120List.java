package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetCheckCorrection120List extends Sample {

    public static final String GroupPath = "Работа с ККМ|Корректировочные чеки|Корректировки ФФД 1.2";
    public static final String Title = "Список чеков коррекции 1.2";

    public SkkmConnector GetCheckCorrection120ListItems() {
        kkm.DeviceName = deviceName;
        kkm.GetCorrection120List();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
