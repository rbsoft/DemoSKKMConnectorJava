package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class CancelQueueTask extends Sample {

    public static final String GroupPath = "Работа с ККМ|Очередь";
    public static final String Title = "Удаление задания из очереди";
    public static final boolean NeedDocumentId = true;

    public SkkmConnector DeleteCancelQueueTask() {
        kkm.QueueTaskId = documentId;
        kkm.CancelQueueTask();

        return kkm;
    }
}
