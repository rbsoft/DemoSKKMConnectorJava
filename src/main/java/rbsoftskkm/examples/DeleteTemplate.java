package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class DeleteTemplate extends Sample {

    public static final String GroupPath = "Работа с ККМ|Нефискальные чеки|Рекламные чеки";
    public static final String Title = "Удаление шаблона печати";
    public static final int SortOrder = 2;

    public SkkmConnector DeleteDeleteTemplate() {
        kkm.TemplateName = "name1221212121220";
        kkm.DeleteTemplate();

        return kkm;
    }
}
