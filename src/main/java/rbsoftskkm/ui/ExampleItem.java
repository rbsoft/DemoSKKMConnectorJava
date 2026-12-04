package rbsoftskkm.ui;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.examples.Sample;

public final class ExampleItem {
    public String[] GroupPath = new String[0];
    public String Title = "";
    public String MethodName = "";
    public boolean DocumentIdOptional;
    public boolean GuidOptional;
    public int SortOrder;
    public Set<String> Fields = new HashSet<>();
    public Sample Instance;
    public Method Method;

    public boolean Uses(String field) {
        return Fields.contains(field);
    }

    public SkkmConnector Run() throws Exception {
        try {
            return (SkkmConnector) Method.invoke(Instance);
        } catch (InvocationTargetException e) {
            if (e.getCause() instanceof Exception cause)
                throw cause;
            throw e;
        }
    }
}
