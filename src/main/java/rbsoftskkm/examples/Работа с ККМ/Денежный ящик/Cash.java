package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class Cash extends Sample {
    public static final String GroupPath = "Работа с ККМ|Денежный ящик";
    public static final String Title = "Остаток в ящике";
    public static final int SortOrder = 1;

    public SkkmConnector GetCash() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        if (connector.GetCash().join()) {
            System.out.println("Остаток наличных в денежном ящике: " + connector.CashBalance);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
