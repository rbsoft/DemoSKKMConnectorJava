package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetPoolList extends Sample {

    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Список пулов";
    public static final int SortOrder = 12;

    public SkkmConnector GetGetPoolList() {
        kkm.GetPoolList();

        return kkm;
    }
}
