package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetUserList extends Sample {

    public static final String GroupPath = "Авторизация";
    public static final String Title = "Список пользователей";
    public static final int SortOrder = 1;

    public SkkmConnector GetGetUserList() {
        kkm.GetUserList();

        return kkm;
    }
}
