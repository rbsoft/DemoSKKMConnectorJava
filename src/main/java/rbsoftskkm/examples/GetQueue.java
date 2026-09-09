package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;

public class GetQueue extends Sample {

    public static final String GroupPath = "Работа с ККМ|Очередь";
    public static final String Title = "Состояние очереди";
    public static final boolean NeedDevice = false;

    public SkkmConnector GetGetQueue() {
        kkm.GetQueue();

        return kkm;
    }
}
