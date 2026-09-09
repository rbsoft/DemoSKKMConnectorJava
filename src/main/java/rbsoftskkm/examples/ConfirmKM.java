package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

public class ConfirmKM extends Sample {

    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Подтвердить КМ";

    public SkkmConnector PostConfirmKM() {
        kkm.DeviceName = deviceName;
        kkm.RequestKmGuid = "guid-из-проверки-КМ";
        kkm.ConfirmationType = KmConfirmationType.Included;
        kkm.ConfirmKM();

        return kkm;
    }
}
