package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;

public class PrintSlip extends Sample {

    public static final String GroupPath = "Работа с ККМ|Нефискальные чеки";
    public static final String Title = "Печать нефискального документа";
    public static final int SortOrder = 0;

    public SkkmConnector PostPrintSlip() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.TextForPrint =
            "[center,bold]РБ-Софт: Сервер ККМ\n" +
            "[center]Нефискальный документ\n" +
            "[line]\n" +
            "Обычная строка текста\n" +
            "[QR,center]https://www.rbsoft.ru\n" +
            "[center,small]Спасибо за покупку!";
        kkm.PrintSlip();

        return kkm;
    }
}
