package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetReportZ extends Sample {

    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Результат закрытия смены";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 6;

    public SkkmConnector GetGetReportZ() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.GetReportZ();

        return kkm;
    }
}
