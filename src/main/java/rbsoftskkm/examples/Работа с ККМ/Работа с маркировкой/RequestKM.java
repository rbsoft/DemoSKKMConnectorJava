package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class RequestKM extends Sample {
    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Проверка КМ";
    public static final boolean NeedGuid = true;
    public static final boolean GuidOptional = true;
    public static final int SortOrder = 3;

    public SkkmConnector PostRequestKM() {
        // Имя ККТ:
        connector.DeviceName = deviceName;

        // Уникальный код запроса (Guid) коннектор генерирует сам
        // он понадобится для ConfirmKM. Заданный в поле Guid не используется.
        connector.NotSendToServer = notSendToServer;
        // Ждать ответ ОИСМ в этом же вызове:
        connector.WaitForResult = waitForResult;
        // КМ в Base64 (как в DataMatrix) для RequestKM:
        connector.MarkingCode = markingCode;
        // Планируемый статус товара (таблица 105 ФФД) при продаже/возврате:
        connector.PlannedStatus = plannedStatus;
        // Количество маркированного товара:
        connector.Quantity = markingQuantity;
        // Единица измерения количества:
        connector.MeasureOfQuantity = measureOfQuantity;
        // Числитель дробного количества (весовой товар):
        connector.FractionalQuantityNumerator = fractionalQuantityNumerator;
        // Знаменатель дробного количества:
        connector.FractionalQuantityDenominator = fractionalQuantityDenominator;
        if (connector.RequestKM().join()) {
            System.out.println("Связь с ОИСМ: " + connector.IsmConnected);
            System.out.println("Проверка формата кода: " + connector.FormatChecking);
            System.out.println("Проверка кода маркировки: " + connector.Checking);
            System.out.println("Результат проверки: " + connector.CheckingResult);
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
