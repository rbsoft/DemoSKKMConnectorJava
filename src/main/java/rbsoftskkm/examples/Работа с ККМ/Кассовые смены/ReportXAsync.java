package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class ReportXAsync extends Sample {
    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Асинхронное получение X-отчёта";
    public static final int SortOrder = 9;

    public SkkmConnector PostReportXAsync() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира:
        connector.CashierVatin = cashierVatin;
        if (connector.ReportXAsync().join())
            System.out.println("Идентификатор документа: " + connector.getDocId());
        else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
