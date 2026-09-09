package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetCashIn extends Sample {

    public static final String GroupPath = "Работа с ККМ|Денежный ящик";
    public static final String Title = "Внесение по id";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 5;

    public SkkmConnector GetCashInById() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.GetCashIn();

        return kkm;
    }
}
