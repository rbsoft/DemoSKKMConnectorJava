package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class ProcessingKMResult extends Sample {

    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Результат ОИСМ";

    public SkkmConnector GetProcessingKMResult() {
        kkm.DeviceName = deviceName;
        kkm.GetProcessingKMResult();

        return kkm;
    }
}
