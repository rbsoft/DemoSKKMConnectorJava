package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class OpenShiftAsync extends Sample {
    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Открыть смену (async)";
    public static final int SortOrder = 3;

    public SkkmConnector PostOpenShiftAsync() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира:
        connector.CashierVatin = cashierVatin;
        if (connector.OpenShiftAsync().join())
            System.out.println("Идентификатор документа: " + connector.getDocId());
        else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
