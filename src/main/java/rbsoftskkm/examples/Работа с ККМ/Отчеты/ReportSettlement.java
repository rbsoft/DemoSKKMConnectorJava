package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class ReportSettlement extends Sample {
    public static final String GroupPath = "Работа с ККМ|Отчеты";
    public static final String Title = "Отчёт расчётов";
    public static final int SortOrder = 0;

    public SkkmConnector PostReportSettlement() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира :
        connector.CashierName = cashierName;
        // ИНН кассира:
        connector.CashierVatin = cashierVatin;
        if (connector.ReportSettlement().join()) {
            System.out.println("Идентификатор документа: " + connector.getDocId());
            System.out.println("Время на сервере ККМ: " + connector.ServerTime);
            System.out.println("Адрес сайта уполномоченного органа(ФНС) в сети «Интернет»: " + connector.FnFnsUrl);
            System.out.println("Серийный номер фискального накопителя: " + connector.FnSerialNumber);
            System.out.println("Регистрационный номер ККТ: " + connector.RnNumber);
            System.out.println("Дата и время документа по часам ФН: " + connector.FiscalDatetime);
            System.out.println("Номер смены: " + connector.ShiftNumber);
            System.out.println("Количество кассовых чеков за смену: " + connector.NumberOfChecks);
            System.out.println("Количество общее ФД за смену: " + connector.NumberOfDocuments);
            System.out.println("Срок действия ключей фискального признака в днях: " + connector.ResourcesFn);
            System.out.println("Номер последнего фискального документа: " + connector.CheckNumber);
            System.out.println("Номер последнего чека за смену: " + connector.ShiftClosingCheckNumber);
            System.out.println("Дата и время формирования фискального документа: " + connector.DateTime);
            System.out.println("Состояние смены: " + connector.ShiftState);
            System.out.println("Остаток наличных денежных средств в денежном ящике: " + connector.CashBalance);
            System.out.println("Срок действия ФН: " + connector.FnValidityDate);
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
