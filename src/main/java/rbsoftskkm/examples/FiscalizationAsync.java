package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.fiscalization.*;

public class FiscalizationAsync extends Sample {

    public static final String GroupPath = "Работа с ККМ|Фискализация";
    public static final String Title = "Асинхронная фискализация";
    public static final int SortOrder = 1;

    public SkkmConnector PostFiscalizationAsync() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        FiscalizationParameters fiscalizationParameters = new FiscalizationParameters();
        fiscalizationParameters.RnNumber = "00031415926";
        fiscalizationParameters.Fn = "0123123123123";
        fiscalizationParameters.CompanyName = "ООО 'Ромашка'";
        fiscalizationParameters.Vatin = "7722345678";
        fiscalizationParameters.SaleAddress = "г.Улан-Удэ, ул.Виноградная, д11А, офис 25";
        fiscalizationParameters.SaleLocation = "Офис";
        fiscalizationParameters.TaxationSystems = "0,1,2,4,5";
        fiscalizationParameters.FfdVersionKkt = "1.2";
        fiscalizationParameters.FfdVersionFn = "1.2";
        fiscalizationParameters.IsEncrypted = false;
        fiscalizationParameters.IsOffline = false;
        fiscalizationParameters.IsBsoSign = true;
        fiscalizationParameters.RegistrationLabelCodes = "3.1";
        fiscalizationParameters.ReasonCode = FiscalizationReasonCode.RequisitesChange;
        fiscalizationParameters.OfdName = "Тестовый ОФД";
        fiscalizationParameters.OfdVatin = "1234554321";
        fiscalizationParameters.FnsUrl = "nalog.ru";
        fiscalizationParameters.SenderEmail = "ivanov@mail.ru";
        fiscalizationParameters.IsMarking = true;
        fiscalizationParameters.IsExcisable = true;
        kkm.FiscalizationParameters = fiscalizationParameters;

        kkm.FiscalizationAsync();

        return kkm;
    }
}
