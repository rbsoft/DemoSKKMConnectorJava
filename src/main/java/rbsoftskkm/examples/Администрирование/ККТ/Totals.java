package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class Totals extends Sample {
    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Итоги смены";
    public static final int SortOrder = 9;

    public SkkmConnector GetTotals() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        if (connector.GetTotals().join()) {
            System.out.println("Имя устройства: " + connector.ShiftNumber);
            System.out.println("Сумма наличных в денежном ящике: " + connector.CashBalance);
            System.out.println("Сумма внесений: " + connector.ShiftIncomeSum);
            System.out.println("Кол-во внесений: " + connector.ShiftIncomeCount);
            System.out.println("Сумма выемок: " + connector.ShiftOutcomeSum);
            System.out.println("Кол-во выемок: " + connector.ShiftOutcomeCount);
            for (var counter : connector.Counter)
                System.out.println("Операция: " + counter.Operation + " кол-во: " + counter.Count + " сумма: " + counter.Sum + " корр. кол-во: " + counter.SalesCorrectionCount + " корр. сумма: " + counter.SalesCorrectionSum + " наличные: " + counter.Cash + " безнал: " + counter.Electronically + " аванс: " + counter.Prepaid + " кредит: " + counter.Credit + " бартер: " + counter.Barter + " скидка сумма: " + counter.DiscountSum + " скидка кол-во: " + counter.DiscountCount + " надбавка сумма: " + counter.AddingSum + " надбавка кол-во: " + counter.AddingCount);
        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
