package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetSlip extends Sample {

    public static final String GroupPath = "Работа с ККМ|Нефискальные чеки";
    public static final String Title = "Получение нефискального документа";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 3;

    public SkkmConnector GetGetSlip() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.GetSlip();

        return kkm;
    }
}
