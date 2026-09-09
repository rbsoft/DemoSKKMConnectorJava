package rbsoftskkm.ui;

import rbsoftskkm.ConnectionSettings;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.examples.Sample;

import java.lang.reflect.InvocationTargetException;

/**
 * Одна сессия коннектора на все примеры.
 */
public final class ExampleRunner {

    public static final SkkmConnector Session = new SkkmConnector();

    private ExampleRunner() {
    }

    public static void ApplyConnection(Sample sample, ConnectionSettings connection) {
        Session.Host = connection.Host.trim();
        Session.Port = connection.Port;
        Session.Token = connection.Token.trim();
        sample.kkm = Session;
        sample.deviceName = connection.Device.trim();
        sample.cashierName = connection.Cashier.trim();
        sample.cashierVatin = connection.CashierVatin.trim();
        sample.documentId = connection.DocumentId.trim();
        sample.fromDate = connection.getFrom();
        sample.toDate = connection.getTo();
        Session.ShiftsFrom = connection.getFrom();
        Session.ShiftsTo = connection.getTo();
    }

    public static SkkmConnector Invoke(ExampleItem example) {
        try {
            return (SkkmConnector) example.Method.invoke(example.Instance);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause() == null ? e : e.getCause();
            throw cause instanceof RuntimeException runtime ? runtime : new RuntimeException(cause);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
