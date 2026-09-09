package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetReportSettlement extends Sample {

    public static final String GroupPath = "Работа с ККМ|Отчеты";
    public static final String Title = "Отчёт расчётов по id";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 2;

    public SkkmConnector GetReportSettlementById() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.GetReportSettlement();

        return kkm;
    }
}
