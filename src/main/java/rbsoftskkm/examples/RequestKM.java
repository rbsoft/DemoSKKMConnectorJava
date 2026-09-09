package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;
import java.math.BigDecimal;

public class RequestKM extends Sample {

    public static final String GroupPath = "Работа с ККМ|Работа с маркировкой";
    public static final String Title = "Проверка КМ";

    public SkkmConnector PostRequestKM() {
        kkm.DeviceName = deviceName;
        kkm.MarkingCode = "MDEwNDYwNzAxMDM1MDI0NjIxNURzPkpSak5FIWpaIR05M2RHVno=";
        kkm.PlannedStatus = MarkingPlannedStatus.Sold;
        kkm.MarkingQuantity = BigDecimal.ONE;
        kkm.WaitForResult = true;
        kkm.RequestKM();

        return kkm;
    }
}
