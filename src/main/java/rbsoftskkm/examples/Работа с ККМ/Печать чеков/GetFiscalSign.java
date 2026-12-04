package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetFiscalSign extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков";
    public static final String Title = "Фискальный признак";
    public static final int SortOrder = 6;

    public SkkmConnector GetFiscalSignByDocNumber() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // Номер фискального документа (ФД):
        connector.CheckNumber = checkNumber;
        if (connector.GetFiscalSign().join()) {
            System.out.println("Фискальный признак чека: " + connector.FiscalSign);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
