package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.admin.*;

public class SetDeviceFont extends Sample {

    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Настройки шрифта шаблона";
    public static final int SortOrder = 11;

    public SkkmConnector PostSetDeviceFont() {
        kkm.DeviceName = deviceName;

        DeviceSettings deviceSettings = new DeviceSettings();
        deviceSettings.TemplateSettingH1 = "1";
        deviceSettings.TemplateSettingH2 = "1";
        deviceSettings.TemplateSettingH3 = "2";
        deviceSettings.TemplateSettingH4 = "2";
        deviceSettings.TemplateSettingH5 = "2";
        kkm.DeviceSettings = deviceSettings;

        kkm.SetDeviceFont();

        return kkm;
    }
}
