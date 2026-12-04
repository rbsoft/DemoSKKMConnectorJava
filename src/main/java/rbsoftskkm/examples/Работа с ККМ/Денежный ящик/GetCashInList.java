package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetCashInList extends Sample {
    public static final String GroupPath = "Работа с ККМ|Денежный ящик";
    public static final String Title = "Список внесений";
    public static final int SortOrder = 4;

    public SkkmConnector GetGetCashInList() {
        // Имя ККТ:
        connector.DeviceName = deviceName;

        // Период необязателен (пусто в панели — from/to не уходят):
        connector.FromDate = fromDate;
        connector.ToDate = toDate;
        // Смена и признак обработки необязательны:
        connector.ShiftNumber = shiftNumber;
        connector.IsProcessed = isProcessed;

        if (connector.GetCashInList().join()) {
            for (var report : connector.ReportValues)
                System.out.println(report.Key + ": " + report.Value + " — " + report.Description);


        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
