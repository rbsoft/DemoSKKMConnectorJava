package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetTemplateList extends Sample {

    public static final String GroupPath = "Работа с ККМ|Нефискальные чеки|Рекламные чеки";
    public static final String Title = "Список шаблонов печати";
    public static final int SortOrder = 3;

    public SkkmConnector GetGetTemplateList() {
        kkm.GetTemplateList();

        return kkm;
    }
}
