package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class VerifyMarkingLmcz extends Sample {
    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Проверка КМ ЛМ ЧЗ";
    public static final int SortOrder = 8;

    public SkkmConnector PostVerifyMarkingLmcz() {
        // Имя ККТ:
        connector.DeviceName = deviceName;

        // Список КМ (Cis/DataMatrix), несколько КМ перечисляем через запятую:
        connector.Codes = codes;
        if (connector.VerifyMarkingLmcz().join()) {
            for (var report : connector.ReportValues) {
                System.out.println((report.Description == null || report.Description.isEmpty())
                    ? report.Key + ": " + report.Value
                    : report.Key + ": " + report.Value + " — " + report.Description);
            }
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
