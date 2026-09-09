package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetOperationTlv extends Sample {

    public static final String GroupPath = "Работа с ККМ|Операции";
    public static final String Title = "TLV операции";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 3;

    public SkkmConnector GetGetOperationTlv() {
        kkm.DocumentId = documentId;
        kkm.GetOperationTlv();

        return kkm;
    }
}
