package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class VerifyMarkingTsPiot extends Sample {

    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Проверка КМ через ТС ПИоТ";

    public SkkmConnector PostVerifyMarkingTsPiot() {
        kkm.DeviceName = deviceName;
        kkm.MarkingCodes.clear();
        kkm.MarkingCodes.add("MDEwNDY3MDU0MDE3NjA5OTIxNSdXOVVtHTkzZEdWeg==");
        kkm.VerifyMarkingTsPiot();

        return kkm;
    }
}
