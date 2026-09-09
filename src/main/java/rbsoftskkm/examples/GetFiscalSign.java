package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetFiscalSign extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков";
    public static final String Title = "Фискальный признак";
    public static final int SortOrder = 6;

    public SkkmConnector GetFiscalSignByDocNumber() {
        kkm.DeviceName = deviceName;
        kkm.CheckNumber = 1;
        kkm.GetFiscalSign();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
