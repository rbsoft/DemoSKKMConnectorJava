package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetOperationList extends Sample {

    public static final String GroupPath = "Работа с ККМ|Операции";
    public static final String Title = "Список операций";
    public static final int SortOrder = 6;

    public SkkmConnector GetGetOperationList() {
        kkm.ShiftsFrom = fromDate;
        kkm.ShiftsTo = toDate;
        kkm.GetOperationList();

        return kkm;
    }
}
