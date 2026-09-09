package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetSlipList extends Sample {

    public static final String GroupPath = "Работа с ККМ|Нефискальные чеки";
    public static final String Title = "Список нефискальных документов";
    public static final int SortOrder = 2;

    public SkkmConnector GetGetSlipList() {
        kkm.DeviceName = deviceName;
        kkm.GetSlipList();

        return kkm;
    }
}
