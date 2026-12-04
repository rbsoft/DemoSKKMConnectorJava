package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetQueueTask extends Sample {
    public static final String GroupPath = "Работа с ККМ|Очередь";
    public static final String Title = "Актуальный статус задачи";
    public static final boolean NeedDocumentId = true;

    public SkkmConnector GetGetQueueTask() {
        // Идентификатор документа
        connector.setDocId(documentId);

        if (connector.GetQueueTask().join()) {
            System.out.println("Идентификатор документа: " + connector.getDocId());
            for (var report : connector.ReportValues)
                System.out.println(report.Key + ": " + report.Value + " — " + report.Description);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);



        return connector;
    }
}
