package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetCheckTemplateList extends Sample {

    public static final String GroupPath = "Работа с ККМ|Шаблоны чека";
    public static final String Title = "Список шаблонов чека";

    public SkkmConnector GetGetCheckTemplateList() {
        kkm.GetCheckTemplateList();

        return kkm;
    }
}
