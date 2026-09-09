package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetOpenShift extends Sample {

    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Результат открытия смены";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 1;

    public SkkmConnector GetOpenShiftById() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.GetOpenShift();

        return kkm;
    }
}
