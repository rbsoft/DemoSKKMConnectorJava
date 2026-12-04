package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class CloseShiftAsync extends Sample {
    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Асинхронное закрытие смены";
    public static final int SortOrder = 5;

    public SkkmConnector PostCloseShiftAsync() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира:
        connector.CashierVatin = cashierVatin;
        if (connector.CloseShiftAsync().join())
            System.out.println("Идентификатор документа: " + connector.getDocId());
        else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
