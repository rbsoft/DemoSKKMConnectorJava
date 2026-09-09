package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

public class GetOperationLast extends Sample {

    public static final String GroupPath = "Работа с ККМ|Операции";
    public static final String Title = "Последняя операция";
    public static final int SortOrder = 0;

    public SkkmConnector GetGetOperationLast() {
        kkm.PaymentType = CheckType.Sale;
        kkm.IsProcessed = true;
        kkm.GetOperationLast();

        return kkm;
    }
}
