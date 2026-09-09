package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class PrintForm extends Sample {

    public static final String GroupPath = "Служебные";
    public static final String Title = "Печатная форма чека";
    public static final int SortOrder = 3;
    public static final boolean NeedDocumentId = true;

    public SkkmConnector GetPrintForm() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.GetPrintForm();

        return kkm;
    }
}
