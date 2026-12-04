package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class Status extends Sample {
    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Статус ККМ";
    public static final int SortOrder = 7;

    public SkkmConnector GetStatus() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        if (connector.GetStatus().join()) {
            System.out.println("Фискальный режим: " + connector.DeviceIsFiscal);
            System.out.println("Не доступна информационная система маркировки: " + connector.IsIsmDisconnected);
            System.out.println("Не доступен оператор информационной системы маркировки, оператор фискальных данн: " + connector.IsOfdDisconnected);
            System.out.println("Находится ли фискальный накопитель в состоянии ошибки: " + connector.IsFnError);
            System.out.println("Номер чека: " + connector.CheckNumber);
            System.out.println("Сумма выручки: " + connector.TotalSum);
            System.out.println("Время открытия кассовой смены: " + connector.OpenShiftDate);
            System.out.println("Смена открыта: " + connector.IsShiftOpened);
            System.out.println("Смена истекла: " + connector.IsShiftExpired);
            System.out.println("Код ошибки: " + connector.ErrorCode);
            System.out.println("Описание ошибки устройства по данным драйвера: " + connector.ErrorCodeDescription);
            System.out.println("Ширина чековой ленты в символах: " + connector.DeviceLineLength);
            System.out.println("Статус лицензии Сервера ККМ: " + connector.LicenseStatus);
            System.out.println("Состояние смены: " + connector.ShiftState);
            System.out.println("Сумма наличных в денежном ящике: " + connector.CashBalance);
            System.out.println("Номер смены: " + connector.ShiftNumber);
            System.out.println("Присутствует ли фискальный накопитель: " + connector.IsFnPresent);
            System.out.println("Открыт денежный ящик: " + connector.IsDrawerOpened);
            System.out.println("Наличие чековой ленты: " + connector.IsCheckPaperPresent);
            System.out.println("Наличие контрольной ленты: " + connector.IsControlPaperPresent);
            System.out.println("Критическая ошибка ФН: " + connector.FnWarningsIsCriticalError);
            System.out.println("Память ФН переполнена: " + connector.FnWarningsIsMemoryOverflow);
            System.out.println("Исчерпан ресурс ФН: " + connector.FnWarningsIsResourceExhausted);
            System.out.println("Требуется срочная замена ФН: " + connector.FnWarningsIsNeedReplacement);
            System.out.println("Превышено время ожидания ответа от ОФД: " + connector.FnWarningsIsOfdTimeout);
            System.out.println("Время получения данных, время на Сервере ККМ: " + connector.ServerTime);
            System.out.println("Время в часах устройства: " + connector.DeviceTime);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
