package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetOperationRelated extends Sample {

    public static final String GroupPath = "Работа с ККМ|Операции";
    public static final String Title = "Связанные операции";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 5;

    public SkkmConnector GetGetOperationRelated() {
        kkm.DocumentId = documentId;
        kkm.GetOperationRelated();

        return kkm;
    }
}
