package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetProcessingKMResult extends Sample {
    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Результат ОИСМ";
    public static final int SortOrder = 4;

    public SkkmConnector GetGetProcessingKMResult() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        if (connector.GetProcessingKMResult().join()) {
            System.out.println("Уникальный идентификатор запроса: " + connector.Guid);
            System.out.println("Итог проверки кода маркировки в ОИСМ: " + connector.KmResult);
            System.out.println("Код результата: " + connector.ResultCode);
            System.out.println("Статус информации о коде маркировки (тег 2109): " + connector.StatusInfo);
            System.out.println("Код обработки запроса (тег 2105): " + connector.HandleCode);
            System.out.println("Статус получения результата от ОИСМ: " + connector.RequestStatus);
            if (connector.CodeMarkInfo != null) {
                System.out.println("КИ/КиЗ: " + connector.CodeMarkInfo.Cis);
                System.out.println("Структура КИ/КиЗ валидна: " + connector.CodeMarkInfo.Valid);
                System.out.println("Криптопроверка пройдена: " + connector.CodeMarkInfo.Verified);
                System.out.println("КМ найден: " + connector.CodeMarkInfo.Found);
                System.out.println("GTIN: " + connector.CodeMarkInfo.Gtin);
                System.out.println("Товар продан: " + connector.CodeMarkInfo.Sold);
                System.out.println("КМ заблокирован: " + connector.CodeMarkInfo.IsBlocked);
                System.out.println("Текст ошибки: " + connector.CodeMarkInfo.Message);
            }

        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
