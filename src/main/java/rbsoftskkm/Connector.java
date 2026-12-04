package rbsoftskkm;

import rbsoftskkm.core.SkkmConnector;

/** Экземпляр коннектора демо-приложения. */
public final class Connector {
    public static final SkkmConnector Instance = new SkkmConnector();

    private Connector() {
    }
}
