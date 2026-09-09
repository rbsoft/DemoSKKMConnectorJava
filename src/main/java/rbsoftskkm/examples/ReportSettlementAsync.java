package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;

public class ReportSettlementAsync extends Sample {

    public static final String GroupPath = "Работа с ККМ|Отчеты";
    public static final String Title = "Асинхронный отчёт о расчётах";
    public static final int SortOrder = 1;

    public SkkmConnector PostReportSettlementAsync() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.ReportSettlementAsync();

        return kkm;
    }
}
