package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class VerifyMarkingLmcz extends Sample {

    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Проверка КМ через ЛМ ЧЗ";
    public static final int SortOrder = 7;

    public SkkmConnector PostVerifyMarkingLmcz() {
        kkm.DeviceName = deviceName;
        kkm.MarkingCodes.clear();
        kkm.MarkingCodes.add("MDEwNDY3MDU0MDE3NjA5OTIxNSdXOVVtHTkzZEdWeg==");
        kkm.VerifyMarkingLmcz();

        return kkm;
    }
}
