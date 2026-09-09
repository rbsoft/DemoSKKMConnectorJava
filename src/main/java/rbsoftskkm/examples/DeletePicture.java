package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class DeletePicture extends Sample {

    public static final String GroupPath = "Работа с ККМ|Нефискальные чеки|Работа с картинками";
    public static final String Title = "Удаление изображения";
    public static final int SortOrder = 3;

    public SkkmConnector DeleteDeletePicture() {
        kkm.DeviceName = deviceName;
        kkm.PictureId = "demo.bmp";
        kkm.DeletePicture();

        return kkm;
    }
}
