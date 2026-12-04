package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetCorrection105List extends Sample {
    public static final String GroupPath = "Работа с ККМ|Корректировочные чеки|Корректировки ФФД 1.0.5";
    public static final String Title = "Список чеков коррекции 1.0.5";

    public SkkmConnector GetCheckCorrection105ListItems() {
        // Имя ККТ:
        connector.DeviceName = deviceName;

        // Период необязателен (пусто в панели — from/to не уходят):
        connector.FromDate = fromDate;
        connector.ToDate = toDate;
        // Смена и признак обработки необязательны:
        connector.ShiftNumber = shiftNumber;
        connector.IsProcessed = isProcessed;

        if (connector.GetCorrection105List().join()) {
            for (var report : connector.ReportValues)
                System.out.println(report.Key + ": " + report.Value + " — " + report.Description);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
