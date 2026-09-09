package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class ShiftList extends Sample {

    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Список закрытий смен";
    public static final int SortOrder = 7;

    public SkkmConnector GetShiftList() {
        kkm.DeviceName = deviceName;
        kkm.ShiftsFrom = fromDate;
        kkm.ShiftsTo = toDate;
        kkm.GetShiftList();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
