package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetKktInfo extends Sample {
    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Информация о ККТ";
    public static final int SortOrder = 2;

    public SkkmConnector GetConnect() {
        // Имя ККТ:
        connector.DeviceName = deviceName;

        // Получаем данные ККТ:
        if (connector.GetKktInfo().join()) {
            System.out.println("Версия ФФД: " + connector.DeviceFfdVersion);
            System.out.println("Версия ФФД ФН: " + connector.DeviceFnFfdVersion);
            System.out.println("Часовая зона: " + connector.DeviceTimeZone);
            System.out.println("Фискальный режим: " + connector.DeviceIsFiscal);
            System.out.println("Ширина чековой ленты: " + connector.DeviceLineLength);
            System.out.println("Ширина чековой ленты в пикселях: " + connector.DeviceLineLengthPixels);
            System.out.println("Тип устройства: " + connector.DeviceClass);
            System.out.println("Заводской номер ККТ: " + connector.DeviceSerialNumber);
            System.out.println("Версия прошивки: " + connector.DeviceFirmwareVersion);
            System.out.println("Версия конфигурации прошивки устройства: " + connector.DeviceConfigurationVersion);
            for (var license : connector.KktLicenses)
                System.out.println("Лицензия: " + license.Name + " №" + license.Number + " с " + license.ValidFrom + " по " + license.ValidUntil + " версия " + license.UnitVersion + " " + license.Description + " активна: " + license.IsActive);
            System.out.println("Тип драйвера: " + connector.DriverType);
            System.out.println("Версия драйвера: " + connector.DriverVendor);
            System.out.println("Данные поставщика: " + connector.DriverVersion);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);


        return connector;
    }
}
