package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetReportXResult extends Sample {
    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    public static final String Title = "Результат X-отчёта";
    public static final boolean NeedDocumentId = true;
    public static final int SortOrder = 10;

    public SkkmConnector GetGetReportX() {
        // Идентификатор документа X-отчёта:
        connector.setDocId(documentId);
        if (connector.GetReportXResult().join()) {
            System.out.println("Идентификатор документа: " + connector.getDocId());
            System.out.println("Тип документа (чека): " + connector.TaskType);
            System.out.println("Время на сервере ККМ: " + connector.ServerTime);
            System.out.println("Дата и время документа по часам ФН: " + connector.FiscalDatetime);
            System.out.println("Номер смены: " + connector.ShiftNumber);
            System.out.println("Номер чека: " + connector.CheckNumber);
            System.out.println("Номер чека за смену: " + connector.CheckNumberInShift);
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
            System.out.println("Имя устройства: " + connector.DeviceName);
            System.out.println("Идентификатор рабочего места (терминала): " + connector.TerminalId);
            System.out.println("Идентификатор пула: " + connector.PoolId);
            System.out.println("Код результата: " + connector.ResultCode);
            System.out.println("Описание результата: " + connector.ResultDescription);
            System.out.println("Признак успешного завершения операции: " + connector.IsProcessed);
            System.out.println("Версия Сервера ККМ: " + connector.ServerVersion);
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
            System.out.println("Ширина строки чека (в пикселях): " + connector.DeviceLineLengthPixels);
            System.out.println("Состояние смены: " + connector.ShiftState);
            System.out.println("Количество кассовых чеков за смену: " + connector.NumberOfChecks);
            System.out.println("Количество общее ФД за смену: " + connector.NumberOfDocuments);
            System.out.println("Срок действия ключей фискального признака в днях: " + connector.ResourcesFn);
            System.out.println("Номер последнего фискального документа: " + connector.LastCheckNumber);
            System.out.println("Номер последнего чека за смену: " + connector.ShiftClosingCheckNumber);
            System.out.println("Дата и время формирования фискального документа: " + connector.DateTime);
            System.out.println("Остаток наличных денежных средств в денежном ящике: " + connector.CashBalance);
            System.out.println("Срок действия ФН: " + connector.FnValidityDate);
            System.out.println("Количество чеков и чеков коррекции со всеми признаками расчётов: " + connector.DocumentsCounter);
            System.out.println("Количество непереданных документов: " + connector.BacklogDocumentsCounter);
            System.out.println("Номер первого непереданного документа: " + connector.BacklogDocumentFirstNumber);
            System.out.println("Дата и время первого из непереданных документов: " + connector.BacklogDocumentFirstDateTime);
            System.out.println("Критическая ошибка ФН: " + connector.FnWarningsIsCriticalError);
            System.out.println("Память ФН переполнена: " + connector.FnWarningsIsMemoryOverflow);
            System.out.println("Требуется срочная замена ФН: " + connector.FnWarningsIsNeedReplacement);
            System.out.println("Превышено время ожидания ответа от ОФД: " + connector.FnWarningsIsOfdTimeout);
            System.out.println("Исчерпан ресурс ФН: " + connector.FnWarningsIsResourceExhausted);

        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);


        return connector;
    }
}
