package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class LineLength extends Sample {
    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Ширина строки";
    public static final int SortOrder = 6;

    public SkkmConnector GetLineLength() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        if (connector.GetLineLength().join()) {
            System.out.println("Ширина строки в символах: " + connector.DeviceLineLength);
            System.out.println("Ширина строки в пикселях: " + connector.DeviceLineLengthPixels);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
