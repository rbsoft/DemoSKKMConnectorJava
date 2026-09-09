package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.admin.*;
import rbsoftskkm.dto.enums.*;

public class UpdateDevice extends Sample {

    public static final String GroupPath = "Администрирование|ККТ";
    public static final String Title = "Редактирование ККТ";
    public static final int SortOrder = 5;

    public SkkmConnector PutUpdateDevice() {
        kkm.DeviceName = deviceName;

        DeviceSettings deviceSettings = new DeviceSettings();
        deviceSettings.DeviceName = deviceName;
        deviceSettings.DeviceType = DeviceType.Shtrih;
        deviceSettings.Available = true;
        deviceSettings.MethodConnection = ConnectionMethod.Com;
        deviceSettings.PortNumber = 1;
        deviceSettings.BaudRate = 9600;
        deviceSettings.IpAddress = "192.168.0.109";
        deviceSettings.TcpPort = 7778;
        deviceSettings.Password = "30";
        deviceSettings.SerialNumber = "0392790042005043";
        deviceSettings.SenderEmail = "ivanov@mail.ru";
        deviceSettings.Cashier = cashierName;
        deviceSettings.CashierVatin = cashierVatin;
        deviceSettings.Vatin = "7700000000";
        deviceSettings.OrganizationName = "ООО 'Ромашка'";
        deviceSettings.SaleAddress = "г.Улан-Удэ, ул.Виноградная, д11А, офис 25";
        deviceSettings.ClientSaleLocation = "Офис";
        deviceSettings.TimeoutConnection = 5000;
        deviceSettings.TimeoutWaitForPrinting = 60000;
        deviceSettings.OfdAddress = "ofd.example.ru";
        deviceSettings.OfdPort = 7777;
        kkm.DeviceSettings = deviceSettings;

        kkm.UpdateDevice();

        return kkm;
    }
}
