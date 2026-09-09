package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetReportSettlementList extends Sample {

    public static final String GroupPath = "Работа с ККМ|Отчеты";
    public static final String Title = "Список отчётов расчётов";
    public static final int SortOrder = 3;

    public SkkmConnector GetReportSettlementListByPeriod() {
        kkm.DeviceName = deviceName;
        kkm.ShiftsFrom = fromDate;
        kkm.ShiftsTo = toDate;
        kkm.GetReportSettlementList();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
