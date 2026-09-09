package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import rbsoftskkm.dto.templates.*;
import java.math.BigDecimal;

public class UpdateCheckTemplate extends Sample {

    public static final String GroupPath = "Работа с ККМ|Шаблоны чека";
    public static final String Title = "Изменение шаблона чека";

    public SkkmConnector PutUpdateCheckTemplate() {
        kkm.NewRequest();

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("12");

        CheckTemplateDocument checkTemplateDocument = new CheckTemplateDocument();
        checkTemplateDocument.PaymentType = CheckType.Sale;
        checkTemplateDocument.TaxVariant = TaxSystem.ОСН;
        checkTemplateDocument.Payments = payments;

        CheckTemplateParameters checkTemplateParameters = new CheckTemplateParameters();
        checkTemplateParameters.Name = "sale_template_01";
        checkTemplateParameters.Document = checkTemplateDocument;
        kkm.CheckTemplateParameters = checkTemplateParameters;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Товар1";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("12");
        fiscalLine.Sum = new BigDecimal("12");
        fiscalLine.Tax = "0";
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.ТМ;
        kkm.Positions.add(fiscalLine);

        kkm.UpdateCheckTemplate();

        return kkm;
    }
}
