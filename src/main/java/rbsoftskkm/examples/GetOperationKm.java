package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetOperationKm extends Sample {

    public static final String GroupPath = "Работа с ККМ|Операции";
    public static final String Title = "Коды маркировки операции";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 4;

    public SkkmConnector GetGetOperationKm() {
        kkm.DocumentId = documentId;
        kkm.GetOperationKm();

        return kkm;
    }
}
