package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetOperationHistory extends Sample {

    public static final String GroupPath = "Работа с ККМ|Операции";
    public static final String Title = "История операции";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 2;

    public SkkmConnector GetGetOperationHistory() {
        kkm.DocumentId = documentId;
        kkm.GetOperationHistory();

        return kkm;
    }
}
