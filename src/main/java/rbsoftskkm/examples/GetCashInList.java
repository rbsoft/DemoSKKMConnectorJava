package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetCashInList extends Sample {

    public static final String GroupPath = "Работа с ККМ|Денежный ящик";
    public static final String Title = "Список внесений";
    public static final int SortOrder = 4;

    public SkkmConnector GetCashInListByDevice() {
        kkm.DeviceName = deviceName;
        kkm.GetCashInList();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
