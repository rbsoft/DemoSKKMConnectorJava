package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.admin.*;
import rbsoftskkm.dto.enums.*;

public class AddUser extends Sample {

    public static final String GroupPath = "Авторизация";
    public static final String Title = "Добавление пользователя";
    public static final int SortOrder = 2;

    public SkkmConnector PostAddUser() {
        ServiceUser serviceUser = new ServiceUser();
        serviceUser.UserName = "Alex";
        serviceUser.FullName = "Алексей Петров";
        serviceUser.Password = "Admin";
        serviceUser.Vatin = "222222";
        serviceUser.Role = ServiceUserRole.Employee;
        kkm.ServiceUser = serviceUser;

        kkm.AddUser();

        return kkm;
    }
}
