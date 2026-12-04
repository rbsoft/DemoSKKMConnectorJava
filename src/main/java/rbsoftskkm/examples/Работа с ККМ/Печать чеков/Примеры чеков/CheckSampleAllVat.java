package rbsoftskkm.examples;

import java.math.BigDecimal;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;

/** Приход со всеми ставками НДС в одном чеке — как в демо 1С. */
public class CheckSampleAllVat extends Sample {
    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Все ставки НДС";
    public static final int SortOrder = 10;

    public SkkmConnector PostCheckSampleAllVat() {
        // Имя ККТ:
        connector.DeviceName = deviceName;
        // ФИО кассира:
        connector.CashierName = cashierName;
        // ИНН кассира (необязательно):
        connector.CashierVatin = cashierVatin;
        connector.NewCheck(CheckType.Sale, TaxSystem.Osn);

        connector.AddPosition("Товар без НДС", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.None, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.AddPosition("Товар НДС 0%", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.Vat0, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.AddPosition("Товар НДС 5%", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.Vat5, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.AddPosition("Товар НДС 5/105", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.Vat5_105, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.AddPosition("Товар НДС 7%", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.Vat7, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.AddPosition("Товар НДС 7/107", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.Vat7_107, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.AddPosition("Товар НДС 10%", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.Vat10, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.AddPosition("Товар НДС 10/110", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.Vat10_110, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.AddPosition("Товар НДС 18%", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.Vat18, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.AddPosition("Товар НДС 18/118", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.Vat18_118, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.AddPosition("Товар НДС 20%", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.Vat20, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.AddPosition("Товар НДС 20/120", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.Vat20_120, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.AddPosition("Товар НДС 22%", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.Vat22, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);
        connector.AddPosition("Товар НДС 22/122", new BigDecimal("1"), new BigDecimal("10"), new BigDecimal("10"), TaxRate.Vat22_122, SignCalculationObject.Goods, SignMethodCalculation.FullPayment, MeasureOfQuantity.Piece);

        connector.Cash = new BigDecimal("140"); // 14 × 10

        if (connector.PrintCheck().join()) {

            System.out.println("Идентификатор документа: " + connector.getDocId());
            System.out.println("Время операции: " + connector.ServerTime);
            System.out.println("Адрес сайта уполномоченного органа(ФНС) в сети «Интернет»: " + connector.FnFnsUrl);
            System.out.println("Серийный номер фискального накопителя: " + connector.FnSerialNumber);
            System.out.println("Регистрационный номер ККТ: " + connector.RnNumber);
            System.out.println("Номер смены: " + connector.ShiftNumber);
            System.out.println("Номер чека: " + connector.CheckNumber);
            System.out.println("Дата и время документа по часам ФН: " + connector.FiscalDatetime);
            System.out.println("ФП чека: " + connector.FiscalSign);


        } else
            System.out.println("Код ошибки: " + connector.ErrorCode + " " + connector.ErrorDescription);

        return connector;
    }
}
