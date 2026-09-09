package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;

public class ReportSettlement extends Sample {

    public static final String GroupPath = "Работа с ККМ|Отчеты";
    public static final String Title = "Отчёт расчётов";
    public static final int SortOrder = 0;

    public SkkmConnector PostReportSettlement() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.ReportSettlement();

        return kkm;
    }
}
