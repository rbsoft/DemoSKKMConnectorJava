package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetCheckList extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков";
    public static final String Title = "Список чеков за период";
    public static final int SortOrder = 5;

    public SkkmConnector GetGetCheckList() {
        kkm.DeviceName = deviceName;
        kkm.ShiftsFrom = fromDate;
        kkm.ShiftsTo = toDate;
        kkm.GetCheckList();

        return kkm;
    }
}
