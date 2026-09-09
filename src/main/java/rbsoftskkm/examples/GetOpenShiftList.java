package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetOpenShiftList extends Sample {

    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Список открытий смен";
    public static final int SortOrder = 2;

    public SkkmConnector GetOpenShiftListByPeriod() {
        kkm.DeviceName = deviceName;
        kkm.ShiftsFrom = fromDate;
        kkm.ShiftsTo = toDate;
        kkm.GetOpenShiftList();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
