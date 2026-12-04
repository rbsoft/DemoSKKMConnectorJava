package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class ReportSettlementAsync extends Sample {
    public static final String GroupPath = "Работа с ККМ|Отчеты";
    public static final String Title = "Асинхронный отчёт о расчётах";
    public static final int SortOrder = 1;

    public SkkmConnector PostReportSettlementAsync() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира:
        connector.CashierVatin = cashierVatin;
        if (connector.ReportSettlementAsync().join()) {
            System.out.println("Идентификатор документа: " + connector.getDocId());
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
