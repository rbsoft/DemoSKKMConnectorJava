package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.admin.*;
import rbsoftskkm.dto.enums.*;

public class UpdateUser extends Sample {

    public static final String GroupPath = "Авторизация";
    public static final String Title = "Редактирование пользователя";
    public static final int SortOrder = 4;

    public SkkmConnector PutUpdateUser() {
        kkm.UserId = "83f43a79-027c-449e-ab97-c3f2a4b6e81c";

        ServiceUser serviceUser = new ServiceUser();
        serviceUser.UserName = "artyom";
        serviceUser.Password = "Admin21";
        serviceUser.FullName = "Челпанов Артем";
        serviceUser.Vatin = "221431";
        serviceUser.Role = ServiceUserRole.Employee;
        kkm.ServiceUser = serviceUser;

        kkm.UpdateUser();

        return kkm;
    }
}
