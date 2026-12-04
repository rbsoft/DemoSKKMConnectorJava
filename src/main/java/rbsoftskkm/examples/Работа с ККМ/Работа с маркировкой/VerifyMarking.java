package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class VerifyMarking extends Sample {
    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Проверка КМ";
    public static final int SortOrder = 6;

    public SkkmConnector PostVerifyMarking() {
        // Имя ККТ:
        connector.DeviceName = deviceName;

        // Список КМ (Cis/DataMatrix), несколько КМ перечисляем через запятую:
        connector.Codes = codes;
        if (connector.VerifyMarking().join()) {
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
