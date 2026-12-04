package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class ShiftStatus extends Sample {
    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Статус смены";
    public static final int SortOrder = 8;

    public SkkmConnector GetShiftStatus() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        if (connector.GetShiftStatus().join()) {
            System.out.println("Номер чека: " + connector.CheckNumber);
            System.out.println("Номер смены: " + connector.ShiftNumber);
            System.out.println("Состояние смены: " + connector.ShiftState);
            System.out.println("Количество непереданных документов: " + connector.BacklogDocumentsCounter);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
