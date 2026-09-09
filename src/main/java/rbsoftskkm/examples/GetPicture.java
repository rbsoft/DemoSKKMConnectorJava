package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetPicture extends Sample {

    public static final String GroupPath = "Работа с ККМ|Нефискальные чеки|Работа с картинками";
    public static final String Title = "Получение изображения";
    public static final int SortOrder = 1;

    public SkkmConnector GetGetPicture() {
        kkm.DeviceName = deviceName;
        kkm.PictureId = "demo.bmp";
        kkm.GetPicture();

        return kkm;
    }
}
