package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class OpenShift extends Sample {
    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Открыть смену";
    public static final int SortOrder = 0;

    public SkkmConnector PostOpenShift() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира:
        connector.CashierVatin = cashierVatin;
        if (connector.OpenShift().join()) {
            System.out.println("Идентификатор документа: " + connector.getDocId());
            System.out.println("Адрес сайта уполномоченного органа(ФНС) в сети «Интернет»: " + connector.FnFnsUrl);
            System.out.println("Серийный номер фискального накопителя: " + connector.FnSerialNumber);
            System.out.println("Регистрационный номер ККТ: " + connector.RnNumber);
            System.out.println("Номер смены: " + connector.ShiftNumber);
            System.out.println("Время на сервере ККМ: " + connector.ServerTime);
            System.out.println("Дата и время документа по часам ФН: " + connector.FiscalDatetime);
            System.out.println("Версия ФФД: " + connector.DeviceFfdVersion);
            System.out.println("Версия ФФД ФН: " + connector.DeviceFnFfdVersion);
            System.out.println("Часовая зона: " + connector.DeviceTimeZone);
            System.out.println("Фискальный режим: " + connector.DeviceIsFiscal);
            System.out.println("Ширина чековой ленты: " + connector.DeviceLineLength);
            System.out.println("Ширина чековой ленты в пикселях: " + connector.DeviceLineLengthPixels);
            System.out.println("Тип устройства: " + connector.DeviceClass);
            System.out.println("Название модели ККТ: " + connector.DeviceModel);
            System.out.println("Заводской номер ККТ: " + connector.DeviceSerialNumber);
            System.out.println("Версия прошивки: " + connector.DeviceFirmwareVersion);
            System.out.println("Версия конфигурации прошивки устройства: " + connector.DeviceConfigurationVersion);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
