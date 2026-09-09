package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.admin.*;

public class SaveServiceSettings extends Sample {

    public static final String GroupPath = "Администрирование|Служба";
    public static final String Title = "Сохранение настроек службы";
    public static final int SortOrder = 1;

    public SkkmConnector PostSaveServiceSettings() {
        ProxyConfig proxyConfig = new ProxyConfig();
        proxyConfig.IsUseProxy = false;
        proxyConfig.IpAddress = "";
        proxyConfig.Port = 0;
        proxyConfig.Name = "";
        proxyConfig.Password = "";

        ServiceSettings serviceSettings = new ServiceSettings();
        serviceSettings.WcfServicePort = 4398;
        serviceSettings.WebServicePort = 8888;
        serviceSettings.ServiceTimeOut = "00:00:15";
        serviceSettings.ProxyServerSettings = proxyConfig;
        serviceSettings.MaxQueueSize = 100;
        serviceSettings.RepeatPrintingOnError = false;
        kkm.ServiceSettings = serviceSettings;

        kkm.SaveServiceSettings();

        return kkm;
    }
}
