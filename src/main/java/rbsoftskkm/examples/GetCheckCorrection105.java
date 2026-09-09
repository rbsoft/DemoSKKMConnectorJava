package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetCheckCorrection105 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Корректировочные чеки|Корректировки ФФД 1.0.5";
    public static final String Title = "Получение чека коррекции 1.0.5";
    public static final boolean NeedDocumentId = true;

    public SkkmConnector GetCheckCorrection105ById() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.GetCorrection105();

        return kkm;
    }
}
