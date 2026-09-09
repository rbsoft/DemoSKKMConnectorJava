package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class TaskStatus extends Sample {

    public static final String GroupPath = "Служебные";
    public static final String Title = "Статус задания";
    public static final int SortOrder = 2;
    public static final boolean NeedDocumentId = true;

    public SkkmConnector GetTaskStatus() {
        kkm.DeviceName = deviceName;
        kkm.DocumentId = documentId;
        kkm.GetTaskStatus();

        return kkm;
    }
}
