package rbsoftskkm.examples;

import java.math.BigDecimal;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

/** Агент и поставщик указаны в реквизитах позиции (не в заголовке чека). */
public class CheckSample13 extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Агент в позиции";
    public static final int SortOrder = 23;

    public SkkmConnector PostCheckSample13() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира (необязательно):
        connector.CashierVatin = cashierVatin;
        // NewCheck — очищает предыдущий чек и задаёт тип операции, систему налогообложения
        // CheckType.Sale задаёт чеку тип операции «приход».
        // TaxSystem.Osn задаёт чеку систему налогообложения ОСН (общая).
        connector.NewCheck(CheckType.Sale, TaxSystem.Osn);
        // Добавляем позицию в чек (агент и поставщик задаются ниже по строке, не в заголовке):
        var line1 = connector.AddPosition("Вода 1л.",
            new BigDecimal("1"),
            new BigDecimal("65"),
            new BigDecimal("65"),
            TaxRate.None, // без НДС
            SignCalculationObject.Goods, // предмет расчёта — товар
            SignMethodCalculation.FullPayment, // полный расчёт
            MeasureOfQuantity.Piece); // штуки
        // Агент в позиции (реквизиты агента по строке, не в заголовке чека):
        line1.SignSubjectCalculationAgent = AgentType.Agent; // признак агента по строке
        line1.PayingAgentOperation = "Приём платежей"; // наименование операции агента
        line1.PayingAgentPhone = new String[] { "+79001234567" }; // телефон платёжного агента
        line1.ReceivePaymentsOperatorPhone = new String[] { "+79001234567" }; // телефон оператора по приёму платежей
        // Поставщик в позиции
        line1.VendorDataName = "ООО Ромашка"; // наименование поставщика
        line1.VendorDataPhones = new String[] { "+79001234567" }; // телефон поставщика
        line1.VendorDataVatin = "7701234560"; // ИНН поставщика
        connector.Cash = new BigDecimal("65"); // сумма наличными
        if (connector.PrintCheck().join()) {

            System.out.println("Идентификатор документа: " + connector.getDocId());
            System.out.println("Время операции: " + connector.ServerTime);
            System.out.println("Адрес сайта уполномоченного органа(ФНС) в сети «Интернет»: " + connector.FnFnsUrl);
            System.out.println("Серийный номер фискального накопителя: " + connector.FnSerialNumber);
            System.out.println("Регистрационный номер ККТ: " + connector.RnNumber);
            System.out.println("Номер смены: " + connector.ShiftNumber);
            System.out.println("Номер чека: " + connector.CheckNumber);
            System.out.println("Дата и время документа по часам ФН: " + connector.FiscalDatetime);
            System.out.println("ФП чека: " + connector.FiscalSign);



        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
