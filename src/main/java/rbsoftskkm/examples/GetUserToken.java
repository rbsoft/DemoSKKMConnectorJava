package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetUserToken extends Sample {

    public static final String GroupPath = "Авторизация";
    public static final String Title = "Получение токена";
    public static final int SortOrder = 0;

    public SkkmConnector GetGetUserToken() {
        kkm.AuthUserName = "Admin";
        kkm.AuthPassword = "Admin";
        kkm.GetUserToken();

        return kkm;
    }
}
