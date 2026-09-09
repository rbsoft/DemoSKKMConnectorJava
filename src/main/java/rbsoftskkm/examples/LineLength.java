package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class LineLength extends Sample {

    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Ширина строки";
    public static final int SortOrder = 6;

    public SkkmConnector GetLineLength() {
        kkm.DeviceName = deviceName;
        kkm.GetLineLength();

        return kkm;
    }
}
