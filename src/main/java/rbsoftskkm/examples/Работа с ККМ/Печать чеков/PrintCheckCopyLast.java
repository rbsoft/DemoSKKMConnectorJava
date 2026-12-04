package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class PrintCheckCopyLast extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков";
    public static final String Title = "Копия последнего чека";
    public static final int SortOrder = 3;

    public SkkmConnector PostPrintCheckCopyLast() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        if (connector.PrintCheckCopyLast().join())
            System.out.println("Копия последнего чека распечатана!");
        else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
