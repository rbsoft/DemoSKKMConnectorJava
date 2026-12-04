package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetCorrection105 extends Sample {
    public static final String GroupPath = "Работа с ККМ|Корректировочные чеки|Корректировки ФФД 1.0.5";
    public static final String Title = "Получение чека коррекции 1.0.5";
    public static final boolean NeedDocumentId = true;

    public SkkmConnector GetCheckCorrection105ById() {
        // DocId чека коррекции:
        connector.setDocId(documentId);
        if (connector.GetCorrection105().join()) {
            System.out.println("Идентификатор документа: " + connector.getDocId());
            System.out.println("Тип документа (чека): " + connector.TaskType);
            System.out.println("Время на сервере ККМ: " + connector.ServerTime);
            System.out.println("Дата и время документа по часам ФН: " + connector.FiscalDatetime);
            System.out.println("Номер смены: " + connector.ShiftNumber);
            System.out.println("Номер чека: " + connector.CheckNumber);
            System.out.println("Номер чека за смену: " + connector.CheckNumberInShift);
            System.out.println("Фискальный признак чека: " + connector.FiscalSign);
            System.out.println("Серийный номер фискального накопителя: " + connector.FnSerialNumber);
            System.out.println("Версия ФФД документа: " + connector.FnFFDVersion);
            System.out.println("Адрес проведения расчётов: " + connector.FnSaleAddress);
            System.out.println("Место проведения расчётов: " + connector.FnSaleLocation);
            System.out.println("Организация: " + connector.OrganizationInfo);
            System.out.println("ИНН организации: " + connector.FnVatin);
            System.out.println("Регистрационный номер ККТ: " + connector.RnNumber);
            System.out.println("Адрес сайта уполномоченного органа (ФНС) в сети «Интернет»: " + connector.FnFnsUrl);
            System.out.println("Наименование провайдера ОФД: " + connector.FnOfdName);
            System.out.println("ИНН провайдера ОФД: " + connector.FnOfdVatin);
            System.out.println("ФИО кассира: " + connector.CashierName);
            System.out.println("ИНН кассира: " + connector.CashierVatin);
            System.out.println("Имя устройства: " + connector.DeviceName);
            System.out.println("Идентификатор рабочего места (терминала): " + connector.TerminalId);
            System.out.println("Идентификатор пула: " + connector.PoolId);
            System.out.println("Код результата: " + connector.ResultCode);
            System.out.println("Описание результата: " + connector.ResultDescription);
            System.out.println("Признак успешного завершения операции: " + connector.IsProcessed);
            System.out.println("Версия Сервера ККМ: " + connector.ServerVersion);
            System.out.println("Признак электронного чека (без печати на бумаге): " + connector.IsElectronically);
            System.out.println("Система налогообложения: " + connector.TaxVariant);
            System.out.println("Сумма оплаты наличными: " + connector.Cash);
            System.out.println("Сумма оплаты безналичными: " + connector.ElectronicPayment);
            System.out.println("Сумма оплаты авансом: " + connector.AdvancePayment);
            System.out.println("Сумма оплаты в кредит: " + connector.Credit);
            System.out.println("Сумма оплаты встречным предоставлением: " + connector.CashProvision);
            System.out.println("Название модели ККТ: " + connector.DeviceModel);
            System.out.println("Заводской номер ККТ: " + connector.DeviceSerialNumber);
            System.out.println("Версия прошивки: " + connector.DeviceFirmwareVersion);
            System.out.println("Версия конфигурации прошивки устройства: " + connector.DeviceConfigurationVersion);
            System.out.println("Версия ФФД ККТ: " + connector.DeviceFfdVersion);
            System.out.println("Версия ФФД ФН: " + connector.DeviceFnFfdVersion);
            System.out.println("Тип устройства: " + connector.DeviceClass);
            System.out.println("Часовая зона ККТ: " + connector.DeviceTimeZone);
            System.out.println("Фискальный режим: " + connector.DeviceIsFiscal);
            System.out.println("Ширина строки чека (в символах): " + connector.DeviceLineLength);
            System.out.println("Тип корректировки: " + connector.CorrectionDataType);
            System.out.println("Описание (основание) коррекции: " + connector.CorrectionDataDescription);
            System.out.println("Дата совершения корректируемого расчёта: " + connector.CorrectionDataDate);
            System.out.println("Номер предписания налогового органа: " + connector.CorrectionDataNumber);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
