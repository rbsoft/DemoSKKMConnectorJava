package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetQueueTaskHistory extends Sample {

    public static final String GroupPath = "Работа с ККМ|Очередь";
    public static final String Title = "История обработки задания";
    public static final boolean NeedDocumentId = true;

    public SkkmConnector GetGetQueueTaskHistory() {
        kkm.QueueTaskId = documentId;
        kkm.GetQueueTaskHistory();

        return kkm;
    }
}
