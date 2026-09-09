package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class Cash extends Sample {

    public static final String GroupPath = "Работа с ККМ|Денежный ящик";
    public static final String Title = "Остаток в ящике";
    public static final int SortOrder = 1;

    public SkkmConnector GetCash() {
        kkm.DeviceName = deviceName;
        kkm.GetCash();

        return kkm;
    }
}
