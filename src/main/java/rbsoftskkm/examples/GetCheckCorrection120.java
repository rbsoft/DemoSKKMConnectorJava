package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetCheckCorrection120 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Корректировочные чеки|Корректировки ФФД 1.2";
    public static final String Title = "Получение чека коррекции 1.2";
    public static final boolean NeedDocumentId = true;

    public SkkmConnector GetCheckCorrection120ById() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.GetCorrection120();

        return kkm;
    }
}
