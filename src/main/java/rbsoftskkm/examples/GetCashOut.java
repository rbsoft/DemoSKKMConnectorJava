package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetCashOut extends Sample {

    public static final String GroupPath = "Работа с ККМ|Денежный ящик";
    public static final String Title = "Выемка по id";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 8;

    public SkkmConnector GetCashOutById() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.GetCashOut();

        return kkm;
    }
}
