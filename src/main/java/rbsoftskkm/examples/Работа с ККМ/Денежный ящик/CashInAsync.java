package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class CashInAsync extends Sample {
    public static final String GroupPath = "Работа с ККМ|Денежный ящик";
    public static final String Title = "Асинхронное внесение наличных";
    public static final int SortOrder = 3;

    public SkkmConnector PostCashInAsync() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира:
        connector.CashierVatin = cashierVatin;
        // Сумма внесения наличных в денежный ящик (руб.):
        connector.CashAmount = cashAmount;
        if (connector.CashInAsync().join()) {
            System.out.println("Идентификатор документа: " + connector.getDocId());
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
