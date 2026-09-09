package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetFiscalization extends Sample {

    public static final String GroupPath = "Работа с ККМ|Фискализация";
    public static final String Title = "Результат фискализации";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 2;

    public SkkmConnector GetGetFiscalization() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.GetFiscalization();

        return kkm;
    }
}
