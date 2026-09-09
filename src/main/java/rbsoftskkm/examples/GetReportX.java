package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetReportX extends Sample {

    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Результат X-отчёта";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 10;

    public SkkmConnector GetGetReportX() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.GetReportX();

        return kkm;
    }
}
