package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetOperation extends Sample {

    public static final String GroupPath = "Работа с ККМ|Операции";
    public static final String Title = "Операция по id";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 1;

    public SkkmConnector GetGetOperation() {
        kkm.DocumentId = documentId;
        kkm.GetOperation();

        return kkm;
    }
}
