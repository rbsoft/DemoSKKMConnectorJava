package rbsoftskkm.examples;

import java.math.BigDecimal;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

/** Банковский платёжный агент в заголовке (AgentSign = 0) + оператор перевода — как в демо 1С. */
public class CheckSampleBankAgent extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Банковский агент";
    public static final int SortOrder = 16;

    public SkkmConnector PostCheckSampleBankAgent() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира (необязательно):
        connector.CashierVatin = cashierVatin;
        // NewCheck — очищает предыдущий чек и задаёт тип операции, систему налогообложения
        connector.NewCheck(CheckType.Sale, TaxSystem.Osn);

        // 0 — банковский платёжный агент; признак на весь чек
        connector.AgentSign = AgentType.BankPaymentAgent;
        connector.VendorDataName = "ООО Ромашка";
        connector.VendorDataPhones = new String[] { "+79001234567" };
        connector.VendorDataVatin = "7701234560";
        connector.PayingAgentOperation = "Приём платежей";
        connector.PayingAgentPhone = new String[] { "+79001234567" };
        connector.ReceivePaymentsOperatorPhone = new String[] { "+79001234567" };
        connector.MoneyTransferOperatorPhone = new String[] { "+79001234567" };
        connector.MoneyTransferOperatorName = "ООО Рога и копыта";
        connector.MoneyTransferOperatorAddress = "г. Москва, ул. Ленина, д. 1";
        connector.MoneyTransferOperatorVatin = "7701234560";

        connector.AddPosition("Вода 1л.", new BigDecimal("1"), new BigDecimal("60"), new BigDecimal("60"), TaxRate.None, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.Cash = new BigDecimal("60");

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
