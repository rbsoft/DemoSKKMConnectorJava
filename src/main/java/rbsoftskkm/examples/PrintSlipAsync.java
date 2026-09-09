package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;

public class PrintSlipAsync extends Sample {

    public static final String GroupPath = "Работа с ККМ|Нефискальные чеки";
    public static final String Title = "Асинхронная печать нефискального документа";
    public static final int SortOrder = 1;

    public SkkmConnector PostPrintSlipAsync() {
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
        kkm.PrintSlipAsync();

        return kkm;
    }
}
