package rbsoftskkm.ui;

import rbsoftskkm.examples.Sample;

import java.lang.reflect.Method;

/**
 * Один пример: где лежит в дереве, как называется и какой метод вызывать.
 */
public class ExampleItem {

    public String[] GroupPath = new String[0];
    public String Title = "";
    public boolean NeedDocumentId;
    public int SortOrder;
    public Sample Instance;
    public Method Method;

    @Override
    public String toString() {
        return Title;
    }

    /** Метод HTTP выводится из имени метода примера, как в оригинале. */
    public String HttpMethod() {
        String name = Method.getName();
        if (name.startsWith("Get")) {
            return "GET";
        }
        if (name.startsWith("Delete")) {
            return "DELETE";
        }
        if (name.startsWith("Put")) {
            return "PUT";
        }
        return "POST";
    }
}
