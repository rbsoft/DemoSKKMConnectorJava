package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetTemplate extends Sample {

    public static final String GroupPath = "Работа с ККМ|Нефискальные чеки|Рекламные чеки";
    public static final String Title = "Получение шаблона печати";
    public static final int SortOrder = 4;

    public SkkmConnector GetGetTemplate() {
        kkm.TemplateName = "Template32";
        kkm.GetTemplate();

        return kkm;
    }
}
