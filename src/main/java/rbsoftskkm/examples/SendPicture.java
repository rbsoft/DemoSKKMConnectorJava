package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;

public class SendPicture extends Sample {

    public static final String GroupPath = "Работа с ККМ|Нефискальные чеки|Работа с картинками";
    public static final String Title = "Загрузить картинку";
    public static final int SortOrder = 0;

    public SkkmConnector PostSendPicture() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.PictureName = "demo.png";
        kkm.PictureAlignment = PictureAlignment.Center;
        kkm.PictureBase64 = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mP8z8BQDwAEhQGAhKmMIQAAAABJRU5ErkJggg==";
        kkm.SendPicture();

        return kkm;
    }
}
