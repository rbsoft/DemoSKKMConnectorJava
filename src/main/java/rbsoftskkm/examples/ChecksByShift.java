package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class ChecksByShift extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков";
    public static final String Title = "Чеки за смену";
    public static final int SortOrder = 7;

    public SkkmConnector GetChecksByShift() {
        kkm.DeviceName = deviceName;
        kkm.ShiftNumber = 1;
        kkm.GetChecksByShift();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
