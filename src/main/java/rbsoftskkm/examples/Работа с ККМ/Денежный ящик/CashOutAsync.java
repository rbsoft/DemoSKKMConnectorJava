package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class CashOutAsync extends Sample {
    public static final String GroupPath = "Работа с ККМ|Денежный ящик";
    public static final String Title = "Асинхронная выемка наличных";
    public static final int SortOrder = 7;

    public SkkmConnector PostCashOutAsync() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира:
        connector.CashierVatin = cashierVatin;
        // Сумма выемки наличных из денежного ящика (руб.):
        connector.CashAmount = cashAmount;
        if (connector.CashOutAsync().join()) {
            System.out.println("Идентификатор документа: " + connector.getDocId());
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
