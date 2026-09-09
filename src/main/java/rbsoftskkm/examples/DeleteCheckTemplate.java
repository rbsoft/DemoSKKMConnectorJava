package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class DeleteCheckTemplate extends Sample {

    public static final String GroupPath = "Работа с ККМ|Шаблоны чека";
    public static final String Title = "Удаление шаблона чека";

    public SkkmConnector DeleteDeleteCheckTemplate() {
        kkm.TemplateName = "sale_template_01";
        kkm.DeleteCheckTemplate();

        return kkm;
    }
}
