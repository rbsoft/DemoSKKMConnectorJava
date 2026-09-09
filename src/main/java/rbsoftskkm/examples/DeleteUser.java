package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class DeleteUser extends Sample {

    public static final String GroupPath = "Авторизация";
    public static final String Title = "Удаление пользователя";
    public static final int SortOrder = 3;

    public SkkmConnector DeleteDeleteUser() {
        kkm.UserId = "83f43a79-027c-449e-ab97-c3f2a4b6e81c";
        kkm.DeleteUser();

        return kkm;
    }
}
