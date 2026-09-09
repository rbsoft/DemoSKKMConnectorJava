package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetCheckTemplate extends Sample {

    public static final String GroupPath = "Работа с ККМ|Шаблоны чека";
    public static final String Title = "Получение шаблона чека";

    public SkkmConnector GetGetCheckTemplate() {
        kkm.TemplateName = "piot_test_classic_5.1";
        kkm.GetCheckTemplate();

        return kkm;
    }
}
