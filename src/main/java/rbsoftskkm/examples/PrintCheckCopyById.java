package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class PrintCheckCopyById extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков";
    public static final String Title = "Копия чека по идентификатору";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 3;

    public SkkmConnector PostPrintCheckCopyById() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.PrintCheckCopy();

        return kkm;
    }
}
