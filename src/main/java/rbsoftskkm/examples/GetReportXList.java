package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetReportXList extends Sample {

    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Список X-отчётов";
    public static final int SortOrder = 11;

    public SkkmConnector GetReportXListByPeriod() {
        kkm.DeviceName = deviceName;
        kkm.ShiftsFrom = fromDate;
        kkm.ShiftsTo = toDate;
        kkm.GetReportXList();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
