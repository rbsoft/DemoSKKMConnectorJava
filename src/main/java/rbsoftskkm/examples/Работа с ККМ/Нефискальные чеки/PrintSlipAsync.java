package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class PrintSlipAsync extends Sample {
    public static final String GroupPath = "Работа с ККМ|Нефискальные чеки";
    public static final String Title = "Асинхронная печать нефискального документа";
    public static final int SortOrder = 1;

    public SkkmConnector PostPrintSlipAsync() {
        // Имя ККТ:
        connector.DeviceName = deviceName;

        // Текст слипа целиком — строки нефискальной ленты с разметкой [center], [bold], [QR], [line]:
        connector.Text =
            "[center,bold]РБ-Софт: Сервер ККМ\n" +
            "[center]Нефискальный документ\n" +
            "[line]\n" +
            "Обычная строка текста\n" +
            "[QR,center]https://www.rbsoft.ru\n" +
            "[center,small]Спасибо за покупку!";
        if (connector.PrintSlipAsync().join()) {
            System.out.println("Идентификатор документа: " + connector.getDocId());
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
