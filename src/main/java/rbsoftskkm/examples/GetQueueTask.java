package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetQueueTask extends Sample {

    public static final String GroupPath = "Работа с ККМ|Очередь";
    public static final String Title = "Актуальный статус задачи";
    public static final boolean NeedDocumentId = true;

    public SkkmConnector GetGetQueueTask() {
        kkm.QueueTaskId = documentId;
        kkm.GetQueueTask();

        return kkm;
    }
}
