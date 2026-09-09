package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class CheckSample35 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Все признаки предмета расчета";

    public SkkmConnector PostCheckSample35() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Товар";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = BigDecimal.ONE;
        fiscalLine.Sum = new BigDecimal("1.0");
        fiscalLine.Tax = "none";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine);

        FiscalLine fiscalLine2 = new FiscalLine();
        fiscalLine2.Name = "Подакцизный товар";
        fiscalLine2.Quantity = BigDecimal.ONE;
        fiscalLine2.Price = BigDecimal.ONE;
        fiscalLine2.Sum = new BigDecimal("1.0");
        fiscalLine2.Tax = "none";
        fiscalLine2.TaxSum = BigDecimal.ZERO;
        fiscalLine2.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine2.SignCalculationObject = SignCalculationObject.ExcisableGoods;
        fiscalLine2.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine2);

        FiscalLine fiscalLine3 = new FiscalLine();
        fiscalLine3.Name = "Работа";
        fiscalLine3.Quantity = BigDecimal.ONE;
        fiscalLine3.Price = BigDecimal.ONE;
        fiscalLine3.Sum = new BigDecimal("1.0");
        fiscalLine3.Tax = "none";
        fiscalLine3.TaxSum = BigDecimal.ZERO;
        fiscalLine3.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine3.SignCalculationObject = SignCalculationObject.Work;
        fiscalLine3.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine3);

        FiscalLine fiscalLine4 = new FiscalLine();
        fiscalLine4.Name = "Услуга";
        fiscalLine4.Quantity = BigDecimal.ONE;
        fiscalLine4.Price = BigDecimal.ONE;
        fiscalLine4.Sum = new BigDecimal("1.0");
        fiscalLine4.Tax = "none";
        fiscalLine4.TaxSum = BigDecimal.ZERO;
        fiscalLine4.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine4.SignCalculationObject = SignCalculationObject.Service;
        fiscalLine4.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine4);

        FiscalLine fiscalLine5 = new FiscalLine();
        fiscalLine5.Name = "Ставка азартной игры";
        fiscalLine5.Quantity = BigDecimal.ONE;
        fiscalLine5.Price = BigDecimal.ONE;
        fiscalLine5.Sum = new BigDecimal("1.0");
        fiscalLine5.Tax = "none";
        fiscalLine5.TaxSum = BigDecimal.ZERO;
        fiscalLine5.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine5.SignCalculationObject = SignCalculationObject.GamblingStake;
        fiscalLine5.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine5);

        FiscalLine fiscalLine6 = new FiscalLine();
        fiscalLine6.Name = "Выигрыш азартной игры";
        fiscalLine6.Quantity = BigDecimal.ONE;
        fiscalLine6.Price = BigDecimal.ONE;
        fiscalLine6.Sum = new BigDecimal("1.0");
        fiscalLine6.Tax = "none";
        fiscalLine6.TaxSum = BigDecimal.ZERO;
        fiscalLine6.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine6.SignCalculationObject = SignCalculationObject.GamblingPrize;
        fiscalLine6.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine6);

        FiscalLine fiscalLine7 = new FiscalLine();
        fiscalLine7.Name = "Лотерейный билет";
        fiscalLine7.Quantity = BigDecimal.ONE;
        fiscalLine7.Price = BigDecimal.ONE;
        fiscalLine7.Sum = new BigDecimal("1.0");
        fiscalLine7.Tax = "none";
        fiscalLine7.TaxSum = BigDecimal.ZERO;
        fiscalLine7.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine7.SignCalculationObject = SignCalculationObject.LotteryTicket;
        fiscalLine7.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine7);

        FiscalLine fiscalLine8 = new FiscalLine();
        fiscalLine8.Name = "Выигрыш лотереи";
        fiscalLine8.Quantity = BigDecimal.ONE;
        fiscalLine8.Price = BigDecimal.ONE;
        fiscalLine8.Sum = new BigDecimal("1.0");
        fiscalLine8.Tax = "none";
        fiscalLine8.TaxSum = BigDecimal.ZERO;
        fiscalLine8.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine8.SignCalculationObject = SignCalculationObject.LotteryPrize;
        fiscalLine8.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine8);

        FiscalLine fiscalLine9 = new FiscalLine();
        fiscalLine9.Name = "Предоставление РИД";
        fiscalLine9.Quantity = BigDecimal.ONE;
        fiscalLine9.Price = BigDecimal.ONE;
        fiscalLine9.Sum = new BigDecimal("1.0");
        fiscalLine9.Tax = "none";
        fiscalLine9.TaxSum = BigDecimal.ZERO;
        fiscalLine9.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine9.SignCalculationObject = SignCalculationObject.IntellectualProperty;
        fiscalLine9.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine9);

        FiscalLine fiscalLine10 = new FiscalLine();
        fiscalLine10.Name = "Платёж";
        fiscalLine10.Quantity = BigDecimal.ONE;
        fiscalLine10.Price = BigDecimal.ONE;
        fiscalLine10.Sum = new BigDecimal("1.0");
        fiscalLine10.Tax = "none";
        fiscalLine10.TaxSum = BigDecimal.ZERO;
        fiscalLine10.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine10.SignCalculationObject = SignCalculationObject.Advance;
        fiscalLine10.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine10);

        FiscalLine fiscalLine11 = new FiscalLine();
        fiscalLine11.Name = "Агентское вознаграждение";
        fiscalLine11.Quantity = BigDecimal.ONE;
        fiscalLine11.Price = BigDecimal.ONE;
        fiscalLine11.Sum = new BigDecimal("1.0");
        fiscalLine11.Tax = "none";
        fiscalLine11.TaxSum = BigDecimal.ZERO;
        fiscalLine11.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine11.SignCalculationObject = SignCalculationObject.AgentFee;
        fiscalLine11.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine11);

        FiscalLine fiscalLine12 = new FiscalLine();
        fiscalLine12.Name = "Составной предмет расчёта";
        fiscalLine12.Quantity = BigDecimal.ONE;
        fiscalLine12.Price = BigDecimal.ONE;
        fiscalLine12.Sum = new BigDecimal("1.0");
        fiscalLine12.Tax = "none";
        fiscalLine12.TaxSum = BigDecimal.ZERO;
        fiscalLine12.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine12.SignCalculationObject = SignCalculationObject.Payout;
        fiscalLine12.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine12);

        FiscalLine fiscalLine13 = new FiscalLine();
        fiscalLine13.Name = "Иной предмет расчёта";
        fiscalLine13.Quantity = BigDecimal.ONE;
        fiscalLine13.Price = BigDecimal.ONE;
        fiscalLine13.Sum = new BigDecimal("1.0");
        fiscalLine13.Tax = "none";
        fiscalLine13.TaxSum = BigDecimal.ZERO;
        fiscalLine13.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine13.SignCalculationObject = SignCalculationObject.Other;
        fiscalLine13.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine13);

        FiscalLine fiscalLine14 = new FiscalLine();
        fiscalLine14.Name = "Имущественное право";
        fiscalLine14.Quantity = BigDecimal.ONE;
        fiscalLine14.Price = BigDecimal.ONE;
        fiscalLine14.Sum = new BigDecimal("1.0");
        fiscalLine14.Tax = "none";
        fiscalLine14.TaxSum = BigDecimal.ZERO;
        fiscalLine14.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine14.SignCalculationObject = SignCalculationObject.PropertyRight;
        fiscalLine14.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine14);

        FiscalLine fiscalLine15 = new FiscalLine();
        fiscalLine15.Name = "Внереализационный доход";
        fiscalLine15.Quantity = BigDecimal.ONE;
        fiscalLine15.Price = BigDecimal.ONE;
        fiscalLine15.Sum = new BigDecimal("1.0");
        fiscalLine15.Tax = "none";
        fiscalLine15.TaxSum = BigDecimal.ZERO;
        fiscalLine15.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine15.SignCalculationObject = SignCalculationObject.NonOperatingIncome;
        fiscalLine15.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine15);

        FiscalLine fiscalLine16 = new FiscalLine();
        fiscalLine16.Name = "Страховые взносы";
        fiscalLine16.Quantity = BigDecimal.ONE;
        fiscalLine16.Price = BigDecimal.ONE;
        fiscalLine16.Sum = new BigDecimal("1.0");
        fiscalLine16.Tax = "none";
        fiscalLine16.TaxSum = BigDecimal.ZERO;
        fiscalLine16.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine16.SignCalculationObject = SignCalculationObject.OtherPayments;
        fiscalLine16.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine16);

        FiscalLine fiscalLine17 = new FiscalLine();
        fiscalLine17.Name = "Торговый сбор";
        fiscalLine17.Quantity = BigDecimal.ONE;
        fiscalLine17.Price = BigDecimal.ONE;
        fiscalLine17.Sum = new BigDecimal("1.0");
        fiscalLine17.Tax = "none";
        fiscalLine17.TaxSum = BigDecimal.ZERO;
        fiscalLine17.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine17.SignCalculationObject = SignCalculationObject.TradeFee;
        fiscalLine17.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine17);

        FiscalLine fiscalLine18 = new FiscalLine();
        fiscalLine18.Name = "Курортный сбор";
        fiscalLine18.Quantity = BigDecimal.ONE;
        fiscalLine18.Price = BigDecimal.ONE;
        fiscalLine18.Sum = new BigDecimal("1.0");
        fiscalLine18.Tax = "none";
        fiscalLine18.TaxSum = BigDecimal.ZERO;
        fiscalLine18.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine18.SignCalculationObject = SignCalculationObject.TouristTax;
        fiscalLine18.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine18);

        FiscalLine fiscalLine19 = new FiscalLine();
        fiscalLine19.Name = "Залог";
        fiscalLine19.Quantity = BigDecimal.ONE;
        fiscalLine19.Price = BigDecimal.ONE;
        fiscalLine19.Sum = new BigDecimal("1.0");
        fiscalLine19.Tax = "none";
        fiscalLine19.TaxSum = BigDecimal.ZERO;
        fiscalLine19.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine19.SignCalculationObject = SignCalculationObject.Deposit;
        fiscalLine19.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine19);

        FiscalLine fiscalLine20 = new FiscalLine();
        fiscalLine20.Name = "Расход";
        fiscalLine20.Quantity = BigDecimal.ONE;
        fiscalLine20.Price = BigDecimal.ONE;
        fiscalLine20.Sum = new BigDecimal("1.0");
        fiscalLine20.Tax = "none";
        fiscalLine20.TaxSum = BigDecimal.ZERO;
        fiscalLine20.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine20.SignCalculationObject = SignCalculationObject.Expense;
        fiscalLine20.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine20);

        FiscalLine fiscalLine21 = new FiscalLine();
        fiscalLine21.Name = "Взносы на ОПС ИП";
        fiscalLine21.Quantity = BigDecimal.ONE;
        fiscalLine21.Price = BigDecimal.ONE;
        fiscalLine21.Sum = new BigDecimal("1.0");
        fiscalLine21.Tax = "none";
        fiscalLine21.TaxSum = BigDecimal.ZERO;
        fiscalLine21.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine21.SignCalculationObject = SignCalculationObject.PensionContributionIp;
        fiscalLine21.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine21);

        FiscalLine fiscalLine22 = new FiscalLine();
        fiscalLine22.Name = "Взносы на ОПС";
        fiscalLine22.Quantity = BigDecimal.ONE;
        fiscalLine22.Price = BigDecimal.ONE;
        fiscalLine22.Sum = new BigDecimal("1.0");
        fiscalLine22.Tax = "none";
        fiscalLine22.TaxSum = BigDecimal.ZERO;
        fiscalLine22.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine22.SignCalculationObject = SignCalculationObject.PensionContribution;
        fiscalLine22.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine22);

        FiscalLine fiscalLine23 = new FiscalLine();
        fiscalLine23.Name = "Взносы на ОМС ИП";
        fiscalLine23.Quantity = BigDecimal.ONE;
        fiscalLine23.Price = BigDecimal.ONE;
        fiscalLine23.Sum = new BigDecimal("1.0");
        fiscalLine23.Tax = "none";
        fiscalLine23.TaxSum = BigDecimal.ZERO;
        fiscalLine23.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine23.SignCalculationObject = SignCalculationObject.MedicalContributionIp;
        fiscalLine23.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine23);

        FiscalLine fiscalLine24 = new FiscalLine();
        fiscalLine24.Name = "Взносы на ОМС";
        fiscalLine24.Quantity = BigDecimal.ONE;
        fiscalLine24.Price = BigDecimal.ONE;
        fiscalLine24.Sum = new BigDecimal("1.0");
        fiscalLine24.Tax = "none";
        fiscalLine24.TaxSum = BigDecimal.ZERO;
        fiscalLine24.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine24.SignCalculationObject = SignCalculationObject.MedicalContribution;
        fiscalLine24.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine24);

        FiscalLine fiscalLine25 = new FiscalLine();
        fiscalLine25.Name = "Взносы на ОСС";
        fiscalLine25.Quantity = BigDecimal.ONE;
        fiscalLine25.Price = BigDecimal.ONE;
        fiscalLine25.Sum = new BigDecimal("1.0");
        fiscalLine25.Tax = "none";
        fiscalLine25.TaxSum = BigDecimal.ZERO;
        fiscalLine25.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine25.SignCalculationObject = SignCalculationObject.SocialContribution;
        fiscalLine25.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine25);

        FiscalLine fiscalLine26 = new FiscalLine();
        fiscalLine26.Name = "Платёж казино";
        fiscalLine26.Quantity = BigDecimal.ONE;
        fiscalLine26.Price = BigDecimal.ONE;
        fiscalLine26.Sum = new BigDecimal("1.0");
        fiscalLine26.Tax = "none";
        fiscalLine26.TaxSum = BigDecimal.ZERO;
        fiscalLine26.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine26.SignCalculationObject = SignCalculationObject.CasinoPayment;
        fiscalLine26.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine26);

        FiscalLine fiscalLine27 = new FiscalLine();
        fiscalLine27.Name = "Выдача денежных средств";
        fiscalLine27.Quantity = BigDecimal.ONE;
        fiscalLine27.Price = BigDecimal.ONE;
        fiscalLine27.Sum = new BigDecimal("1.0");
        fiscalLine27.Tax = "none";
        fiscalLine27.TaxSum = BigDecimal.ZERO;
        fiscalLine27.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine27.SignCalculationObject = SignCalculationObject.CashWithdrawalByAgent;
        fiscalLine27.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine27);

        FiscalLine fiscalLine28 = new FiscalLine();
        fiscalLine28.Name = "АТНМ";
        fiscalLine28.Quantity = BigDecimal.ONE;
        fiscalLine28.Price = BigDecimal.ONE;
        fiscalLine28.Sum = new BigDecimal("1.0");
        fiscalLine28.Tax = "none";
        fiscalLine28.TaxSum = BigDecimal.ZERO;
        fiscalLine28.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine28.SignCalculationObject = SignCalculationObject.АТНМ;
        fiscalLine28.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine28);

        FiscalLine fiscalLine29 = new FiscalLine();
        fiscalLine29.Name = "АТМ";
        fiscalLine29.Quantity = BigDecimal.ONE;
        fiscalLine29.Price = BigDecimal.ONE;
        fiscalLine29.Sum = new BigDecimal("1.0");
        fiscalLine29.Tax = "none";
        fiscalLine29.TaxSum = BigDecimal.ZERO;
        fiscalLine29.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine29.SignCalculationObject = SignCalculationObject.АТМ;
        fiscalLine29.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine29);

        FiscalLine fiscalLine30 = new FiscalLine();
        fiscalLine30.Name = "ТНМ";
        fiscalLine30.Quantity = BigDecimal.ONE;
        fiscalLine30.Price = BigDecimal.ONE;
        fiscalLine30.Sum = new BigDecimal("1.0");
        fiscalLine30.Tax = "none";
        fiscalLine30.TaxSum = BigDecimal.ZERO;
        fiscalLine30.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine30.SignCalculationObject = SignCalculationObject.ТНМ;
        fiscalLine30.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine30);

        FiscalLine fiscalLine31 = new FiscalLine();
        fiscalLine31.Name = "ТМ";
        fiscalLine31.Quantity = BigDecimal.ONE;
        fiscalLine31.Price = BigDecimal.ONE;
        fiscalLine31.Sum = new BigDecimal("1.0");
        fiscalLine31.Tax = "none";
        fiscalLine31.TaxSum = BigDecimal.ZERO;
        fiscalLine31.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine31.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine31.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine31);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("31.0");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
