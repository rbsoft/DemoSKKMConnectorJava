package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetTaskStatus extends Sample {
    public static final String GroupPath = "Служебные";
    public static final String Title = "Статус задания";
    public static final int SortOrder = 2;
    public static final boolean NeedDocumentId = true;

    public SkkmConnector GetGetTaskStatus() {
        // DocId задания
        connector.setDocId(documentId);

        if (connector.GetTaskStatus().join()) {
            System.out.println("Имя устройства: " + connector.DeviceName);
            System.out.println("Идентификатор документа: " + connector.getDocId());
            System.out.println("Дата и время постановки задания в обработку: " + connector.DateTime);
            System.out.println("Статус отправки: " + connector.SentToPrint);
            System.out.println("Позиция задания в очереди на момент запроса: " + connector.NumberInQueue);
            System.out.println("Размер очереди: " + connector.QueueSize);
            System.out.println("Идентификатор пула: " + connector.PoolId);
            System.out.println("Номер смены: " + connector.ShiftNumber);
            System.out.println("Номер чека: " + connector.CheckNumber);
            System.out.println("Тип чека: " + connector.TaskType);
            System.out.println("Фискальный признак чека: " + connector.FiscalSign);
            System.out.println("Название организации: " + connector.OrganizationInfo);
            System.out.println("Заводской номер ККТ: " + connector.DeviceSerialNumber);
            System.out.println("ИНН организации: " + connector.FnVatin);
            System.out.println("ФИО кассира: " + connector.CashierName);
            System.out.println("Регистрационный номер ККТ: " + connector.RnNumber);
            System.out.println("Фискальный накопитель: " + connector.FnSerialNumber);
            System.out.println("Адрес сайта уполномоченного органа (ФНС) в сети «Интернет»: " + connector.FnFnsUrl);
            System.out.println("Наименование провайдера ОФД: " + connector.FnOfdName);
            System.out.println("ИНН провайдера ОФД: " + connector.FnOfdVatin);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);


        return connector;
    }
}
