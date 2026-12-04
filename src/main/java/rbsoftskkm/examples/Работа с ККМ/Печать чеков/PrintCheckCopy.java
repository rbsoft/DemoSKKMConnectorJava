package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class PrintCheckCopy extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков";
    public static final String Title = "Копия чека по id";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 2;

    public SkkmConnector PostPrintCheckCopy() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира (необязательно):
        connector.CashierVatin = cashierVatin;
        // DocId ранее пробитого чека (PrintCheck*, GetCheckList или панель) — по нему печатают копию на ленте:
        connector.setDocId(documentId);
        if (connector.PrintCheckCopy().join()) {
            System.out.println("Копия распечатана!");




        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
