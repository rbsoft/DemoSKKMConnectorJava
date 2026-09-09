package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class PictureList extends Sample {

    public static final String GroupPath = "Работа с ККМ|Нефискальные чеки|Работа с картинками";
    public static final String Title = "Список картинок";
    public static final int SortOrder = 2;

    public SkkmConnector GetPictureList() {
        kkm.DeviceName = deviceName;
        kkm.GetPictureList();

        return kkm;
    }
}
