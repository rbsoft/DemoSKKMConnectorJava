package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class Check extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков";
    public static final String Title = "Чек по id";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 4;

    public SkkmConnector GetCheck() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.GetCheck();

        return kkm;
    }
}
