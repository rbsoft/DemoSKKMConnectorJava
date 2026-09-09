package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import java.math.BigDecimal;

public class checkSampleUltimate extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Комплексный чек: все объекты, НДС, агент, маркировка";

    public SkkmConnector PostComplexCheck() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = "Иванов И. И.";
        cashier.Vatin = "500100732259";
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.DocumentId = "a7c4e2b1-9d58-4f06-8c3a-1b2e4d6f8091";
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ОСН;
        kkm.TimeZone = CheckTimeZone.MskPlus5;
        kkm.SenderEmail = "ivanov@mail.ru";
        kkm.SaleAddress = "г. Москва, ул. Ленина, д. 1";
        kkm.SaleLocation = "https://shop.ru";
        kkm.TextBefore = "Текст 1";
        kkm.TextAfter = "Текст 2";

        Customer customer = new Customer();
        customer.Info = "ООО Ромашка";
        customer.Vatin = "7701234560";
        customer.Email = "ivanov@mail.ru";
        customer.Phone = "+79001234567";
        customer.DateOfBirth = "01.01.1990";
        customer.Citizenship = "643";
        customer.DocumentTypeCode = "21";
        customer.DocumentData = "4509 123456";
        customer.Address = "г. Москва, ул. Ленина, д. 1";
        kkm.Customer = customer;

        kkm.AgentSign = AgentType.Agent;

        Agent agent = new Agent();
        agent.PayingAgentOperation = "Приём платежей";
        agent.PayingAgentPhone = new String[] { "+79001234567" };
        agent.ReceivePaymentsOperatorPhone = new String[] { "+79001234567" };
        agent.MoneyTransferOperatorPhone = new String[] { "+79001234567" };
        agent.MoneyTransferOperatorName = "ООО Рога и копыта";
        agent.MoneyTransferOperatorAddress = "г. Москва, ул. Ленина, д. 1";
        agent.MoneyTransferOperatorVatin = "7701234560";
        kkm.Agent = agent;

        Vendor vendor = new Vendor();
        vendor.Name = "ООО Ромашка";
        vendor.Vatin = "7701234560";
        vendor.Phones = new String[] { "+79001234567", "+79007654321" };
        kkm.Vendor = vendor;

        UserAttribute userAttribute = new UserAttribute();
        userAttribute.Name = "НомерЗаказа";
        userAttribute.Value = "42";
        kkm.UserAttribute = userAttribute;

        OperationalAttribute operationalAttribute = new OperationalAttribute();
        operationalAttribute.DateTime = "03.09.2026";
        operationalAttribute.OperationId = 42;
        operationalAttribute.OperationData = "Оплата по договору";
        kkm.OperationalAttribute = operationalAttribute;

        Industry industry = new Industry();
        industry.IdentifierFoiv = "030";
        industry.DocumentDate = "21.11.2023";
        industry.DocumentNumber = "1944";
        industry.AttributeValue = "UUID=8f3a9d1c-7e2b-4a5f-9c8d-1e2f3a4b5c6d&Time=1746530733410";
        kkm.IndustryAttribute = industry;

        ElectronicPayment electronicPayment = new ElectronicPayment();
        electronicPayment.Amount = new BigDecimal("10");
        electronicPayment.PaymentMethod = ElectronicPaymentMethod.FullPrepayment;
        electronicPayment.Identifiers = "M=0";
        electronicPayment.AdditionalInformation = "Не определено";
        kkm.ElectronicPayments.add(electronicPayment);

        ElectronicPayment electronicPayment2 = new ElectronicPayment();
        electronicPayment2.Amount = new BigDecimal("10");
        electronicPayment2.PaymentMethod = ElectronicPaymentMethod.PartialPrepayment;
        electronicPayment2.Identifiers = "M=1";
        electronicPayment2.AdditionalInformation = "Банковская карта";
        kkm.ElectronicPayments.add(electronicPayment2);

        ElectronicPayment electronicPayment3 = new ElectronicPayment();
        electronicPayment3.Amount = new BigDecimal("10");
        electronicPayment3.PaymentMethod = ElectronicPaymentMethod.Advance;
        electronicPayment3.Identifiers = "M=2";
        electronicPayment3.AdditionalInformation = "СБП";
        kkm.ElectronicPayments.add(electronicPayment3);

        ElectronicPayment electronicPayment4 = new ElectronicPayment();
        electronicPayment4.Amount = new BigDecimal("10");
        electronicPayment4.PaymentMethod = ElectronicPaymentMethod.FullPayment;
        electronicPayment4.Identifiers = "RRN=123456789012";
        electronicPayment4.AdditionalInformation = "Карта *1234";
        kkm.ElectronicPayments.add(electronicPayment4);

        ElectronicPayment electronicPayment5 = new ElectronicPayment();
        electronicPayment5.Amount = new BigDecimal("10");
        electronicPayment5.PaymentMethod = ElectronicPaymentMethod.PartialPaymentAndCredit;
        electronicPayment5.Identifiers = "M=4";
        electronicPayment5.AdditionalInformation = "Перевод с банка";
        kkm.ElectronicPayments.add(electronicPayment5);

        ElectronicPayment electronicPayment6 = new ElectronicPayment();
        electronicPayment6.Amount = new BigDecimal("10");
        electronicPayment6.PaymentMethod = ElectronicPaymentMethod.CreditTransfer;
        electronicPayment6.Identifiers = "M=5";
        electronicPayment6.AdditionalInformation = "Эл. кошелёк";
        kkm.ElectronicPayments.add(electronicPayment6);

        ElectronicPayment electronicPayment7 = new ElectronicPayment();
        electronicPayment7.Amount = new BigDecimal("10");
        electronicPayment7.PaymentMethod = ElectronicPaymentMethod.CreditPayment;
        electronicPayment7.Identifiers = "M=6";
        electronicPayment7.AdditionalInformation = "Иной безнал";
        kkm.ElectronicPayments.add(electronicPayment7);

        TextLine textLine = new TextLine();
        textLine.Text = "[center]Комплексный чек: объекты, НДС, агент, маркировка";
        textLine.Alignment = "center";
        textLine.Font = "Big";
        kkm.Positions.add(textLine);

        SeparatorLine separatorLine = new SeparatorLine();
        separatorLine.LineStyle = LineStyle.Dotted;
        kkm.Positions.add(separatorLine);

        Agent agent2 = new Agent();
        agent2.PayingAgentOperation = "Приём платежей";
        agent2.PayingAgentPhone = new String[] { "+79001234567" };
        agent2.ReceivePaymentsOperatorPhone = new String[] { "+79001234567" };
        agent2.MoneyTransferOperatorPhone = new String[] { "+79001234567" };
        agent2.MoneyTransferOperatorName = "ООО Рога и копыта";
        agent2.MoneyTransferOperatorAddress = "г. Москва, ул. Ленина, д. 1";
        agent2.MoneyTransferOperatorVatin = "7701234560";

        Vendor vendor2 = new Vendor();
        vendor2.Name = "ООО Ромашка";
        vendor2.Vatin = "7701234560";
        vendor2.Phones = new String[] { "+79001234567", "+79007654321" };

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Товар";
        fiscalLine.Quantity = new BigDecimal("2");
        fiscalLine.Price = new BigDecimal("6");
        fiscalLine.Sum = new BigDecimal("10.0");
        fiscalLine.DiscountSum = new BigDecimal("2");
        fiscalLine.Tax = "none";
        fiscalLine.TaxSum = BigDecimal.ZERO;
        fiscalLine.Department = 1;
        fiscalLine.ProductCode = "2208 20 290 0";
        fiscalLine.AdditionalAttribute = "Доп. реквизит товара";
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPrepayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine.Agent = agent2;
        fiscalLine.Vendor = vendor2;
        kkm.Positions.add(fiscalLine);

        Agent agent3 = new Agent();
        agent3.PayingAgentOperation = "Приём платежей";
        agent3.PayingAgentPhone = new String[] { "+79001234567" };
        agent3.ReceivePaymentsOperatorPhone = new String[] { "+79001234567" };
        agent3.MoneyTransferOperatorPhone = new String[] { "+79001234567" };
        agent3.MoneyTransferOperatorName = "ООО Рога и копыта";
        agent3.MoneyTransferOperatorAddress = "г. Москва, ул. Ленина, д. 1";
        agent3.MoneyTransferOperatorVatin = "7701234560";

        FiscalLine fiscalLine2 = new FiscalLine();
        fiscalLine2.Name = "Подакцизный товар";
        fiscalLine2.Quantity = BigDecimal.ONE;
        fiscalLine2.Price = new BigDecimal("10");
        fiscalLine2.Sum = new BigDecimal("10.0");
        fiscalLine2.DiscountSum = BigDecimal.ZERO;
        fiscalLine2.Tax = "20";
        fiscalLine2.TaxSum = new BigDecimal("1.67");
        fiscalLine2.Department = 2;
        fiscalLine2.ProductCode = "2402 20 900 0";
        fiscalLine2.AdditionalAttribute = "Подакциз";
        fiscalLine2.ExciseAmount = new BigDecimal("5.5");
        fiscalLine2.CountryOfOrigin = "643";
        fiscalLine2.CustomsDeclaration = "10009100/220211/0001122";
        fiscalLine2.SignMethodCalculation = SignMethodCalculation.PartialPrepayment;
        fiscalLine2.SignCalculationObject = SignCalculationObject.ExcisableGoods;
        fiscalLine2.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine2.AgentSign = AgentType.Agent;
        fiscalLine2.Agent = agent3;
        kkm.Positions.add(fiscalLine2);

        Vendor vendor3 = new Vendor();
        vendor3.Name = "ООО Ромашка";
        vendor3.Vatin = "7701234560";
        vendor3.Phones = new String[] { "+79001234567", "+79007654321" };

        FiscalLine fiscalLine3 = new FiscalLine();
        fiscalLine3.Name = "Работа";
        fiscalLine3.Quantity = BigDecimal.ONE;
        fiscalLine3.Price = new BigDecimal("10");
        fiscalLine3.Sum = new BigDecimal("10.0");
        fiscalLine3.Tax = "5";
        fiscalLine3.TaxSum = BigDecimal.ZERO;
        fiscalLine3.SignMethodCalculation = SignMethodCalculation.Advance;
        fiscalLine3.SignCalculationObject = SignCalculationObject.Work;
        fiscalLine3.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine3.AgentSign = AgentType.Agent;
        fiscalLine3.Vendor = vendor3;
        kkm.Positions.add(fiscalLine3);

        Agent agent4 = new Agent();
        agent4.PayingAgentOperation = "Приём платежей";
        agent4.PayingAgentPhone = new String[] { "+79001234567" };
        agent4.ReceivePaymentsOperatorPhone = new String[] { "+79001234567" };
        agent4.MoneyTransferOperatorPhone = new String[] { "+79001234567" };
        agent4.MoneyTransferOperatorName = "ООО Рога и копыта";
        agent4.MoneyTransferOperatorAddress = "г. Москва, ул. Ленина, д. 1";
        agent4.MoneyTransferOperatorVatin = "7701234560";

        Vendor vendor4 = new Vendor();
        vendor4.Name = "ООО Ромашка";
        vendor4.Vatin = "7701234560";
        vendor4.Phones = new String[] { "+79001234567", "+79007654321" };

        FiscalLine fiscalLine4 = new FiscalLine();
        fiscalLine4.Name = "Услуга";
        fiscalLine4.Quantity = BigDecimal.ONE;
        fiscalLine4.Price = new BigDecimal("10");
        fiscalLine4.Sum = new BigDecimal("10.0");
        fiscalLine4.Tax = "5/105";
        fiscalLine4.TaxSum = BigDecimal.ZERO;
        fiscalLine4.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine4.SignCalculationObject = SignCalculationObject.Service;
        fiscalLine4.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine4.AgentSign = AgentType.Agent;
        fiscalLine4.Agent = agent4;
        fiscalLine4.Vendor = vendor4;
        kkm.Positions.add(fiscalLine4);

        FiscalLine fiscalLine5 = new FiscalLine();
        fiscalLine5.Name = "Ставка азартной игры";
        fiscalLine5.Quantity = BigDecimal.ONE;
        fiscalLine5.Price = new BigDecimal("10");
        fiscalLine5.Sum = new BigDecimal("10.0");
        fiscalLine5.Tax = "7";
        fiscalLine5.TaxSum = BigDecimal.ZERO;
        fiscalLine5.SignMethodCalculation = SignMethodCalculation.PartialPaymentAndCredit;
        fiscalLine5.SignCalculationObject = SignCalculationObject.GamblingStake;
        fiscalLine5.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine5.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine5);

        FiscalLine fiscalLine6 = new FiscalLine();
        fiscalLine6.Name = "Выигрыш азартной игры";
        fiscalLine6.Quantity = BigDecimal.ONE;
        fiscalLine6.Price = new BigDecimal("10");
        fiscalLine6.Sum = new BigDecimal("10.0");
        fiscalLine6.Tax = "7/107";
        fiscalLine6.TaxSum = BigDecimal.ZERO;
        fiscalLine6.SignMethodCalculation = SignMethodCalculation.CreditTransfer;
        fiscalLine6.SignCalculationObject = SignCalculationObject.GamblingPrize;
        fiscalLine6.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine6.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine6);

        FiscalLine fiscalLine7 = new FiscalLine();
        fiscalLine7.Name = "Лотерейный билет";
        fiscalLine7.Quantity = BigDecimal.ONE;
        fiscalLine7.Price = new BigDecimal("10");
        fiscalLine7.Sum = new BigDecimal("10.0");
        fiscalLine7.Tax = "10";
        fiscalLine7.TaxSum = BigDecimal.ZERO;
        fiscalLine7.SignMethodCalculation = SignMethodCalculation.CreditPayment;
        fiscalLine7.SignCalculationObject = SignCalculationObject.LotteryTicket;
        fiscalLine7.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine7.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine7);

        FiscalLine fiscalLine8 = new FiscalLine();
        fiscalLine8.Name = "Выигрыш лотереи";
        fiscalLine8.Quantity = BigDecimal.ONE;
        fiscalLine8.Price = new BigDecimal("10");
        fiscalLine8.Sum = new BigDecimal("10.0");
        fiscalLine8.Tax = "10/110";
        fiscalLine8.TaxSum = BigDecimal.ZERO;
        fiscalLine8.SignMethodCalculation = SignMethodCalculation.FullPrepayment;
        fiscalLine8.SignCalculationObject = SignCalculationObject.LotteryPrize;
        fiscalLine8.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine8.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine8);

        FiscalLine fiscalLine9 = new FiscalLine();
        fiscalLine9.Name = "Предоставление РИД";
        fiscalLine9.Quantity = BigDecimal.ONE;
        fiscalLine9.Price = new BigDecimal("10");
        fiscalLine9.Sum = new BigDecimal("10.0");
        fiscalLine9.Tax = "18";
        fiscalLine9.TaxSum = BigDecimal.ZERO;
        fiscalLine9.SignMethodCalculation = SignMethodCalculation.PartialPrepayment;
        fiscalLine9.SignCalculationObject = SignCalculationObject.IntellectualProperty;
        fiscalLine9.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine9.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine9);

        FiscalLine fiscalLine10 = new FiscalLine();
        fiscalLine10.Name = "Платёж";
        fiscalLine10.Quantity = BigDecimal.ONE;
        fiscalLine10.Price = new BigDecimal("10");
        fiscalLine10.Sum = new BigDecimal("10.0");
        fiscalLine10.Tax = "18/118";
        fiscalLine10.TaxSum = BigDecimal.ZERO;
        fiscalLine10.SignMethodCalculation = SignMethodCalculation.Advance;
        fiscalLine10.SignCalculationObject = SignCalculationObject.Advance;
        fiscalLine10.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine10.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine10);

        FiscalLine fiscalLine11 = new FiscalLine();
        fiscalLine11.Name = "Агентское вознаграждение";
        fiscalLine11.Quantity = BigDecimal.ONE;
        fiscalLine11.Price = new BigDecimal("10");
        fiscalLine11.Sum = new BigDecimal("10.0");
        fiscalLine11.Tax = "20";
        fiscalLine11.TaxSum = BigDecimal.ZERO;
        fiscalLine11.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine11.SignCalculationObject = SignCalculationObject.AgentFee;
        fiscalLine11.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine11.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine11);

        FiscalLine fiscalLine12 = new FiscalLine();
        fiscalLine12.Name = "Составной предмет расчёта";
        fiscalLine12.Quantity = BigDecimal.ONE;
        fiscalLine12.Price = new BigDecimal("10");
        fiscalLine12.Sum = new BigDecimal("10.0");
        fiscalLine12.Tax = "20/120";
        fiscalLine12.TaxSum = BigDecimal.ZERO;
        fiscalLine12.SignMethodCalculation = SignMethodCalculation.PartialPaymentAndCredit;
        fiscalLine12.SignCalculationObject = SignCalculationObject.Payout;
        fiscalLine12.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine12.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine12);

        FiscalLine fiscalLine13 = new FiscalLine();
        fiscalLine13.Name = "Иной предмет расчёта";
        fiscalLine13.Quantity = BigDecimal.ONE;
        fiscalLine13.Price = new BigDecimal("10");
        fiscalLine13.Sum = new BigDecimal("10.0");
        fiscalLine13.Tax = "22";
        fiscalLine13.TaxSum = BigDecimal.ZERO;
        fiscalLine13.SignMethodCalculation = SignMethodCalculation.CreditTransfer;
        fiscalLine13.SignCalculationObject = SignCalculationObject.Other;
        fiscalLine13.MeasureOfQuantity = MeasureOfQuantity.Other;
        fiscalLine13.MeasurementUnit = "255";
        fiscalLine13.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine13);

        FiscalLine fiscalLine14 = new FiscalLine();
        fiscalLine14.Name = "Имущественное право";
        fiscalLine14.Quantity = BigDecimal.ONE;
        fiscalLine14.Price = new BigDecimal("10");
        fiscalLine14.Sum = new BigDecimal("10.0");
        fiscalLine14.Tax = "22/122";
        fiscalLine14.TaxSum = BigDecimal.ZERO;
        fiscalLine14.SignMethodCalculation = SignMethodCalculation.CreditPayment;
        fiscalLine14.SignCalculationObject = SignCalculationObject.PropertyRight;
        fiscalLine14.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine14.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine14);

        FiscalLine fiscalLine15 = new FiscalLine();
        fiscalLine15.Name = "Внереализационный доход";
        fiscalLine15.Quantity = BigDecimal.ONE;
        fiscalLine15.Price = new BigDecimal("10");
        fiscalLine15.Sum = new BigDecimal("10.0");
        fiscalLine15.Tax = "none";
        fiscalLine15.TaxSum = BigDecimal.ZERO;
        fiscalLine15.SignMethodCalculation = SignMethodCalculation.FullPrepayment;
        fiscalLine15.SignCalculationObject = SignCalculationObject.NonOperatingIncome;
        fiscalLine15.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine15.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine15);

        FiscalLine fiscalLine16 = new FiscalLine();
        fiscalLine16.Name = "Страховые взносы";
        fiscalLine16.Quantity = BigDecimal.ONE;
        fiscalLine16.Price = new BigDecimal("10");
        fiscalLine16.Sum = new BigDecimal("10.0");
        fiscalLine16.Tax = "0";
        fiscalLine16.TaxSum = BigDecimal.ZERO;
        fiscalLine16.SignMethodCalculation = SignMethodCalculation.PartialPrepayment;
        fiscalLine16.SignCalculationObject = SignCalculationObject.OtherPayments;
        fiscalLine16.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine16.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine16);

        FiscalLine fiscalLine17 = new FiscalLine();
        fiscalLine17.Name = "Торговый сбор";
        fiscalLine17.Quantity = BigDecimal.ONE;
        fiscalLine17.Price = new BigDecimal("10");
        fiscalLine17.Sum = new BigDecimal("10.0");
        fiscalLine17.Tax = "5";
        fiscalLine17.TaxSum = BigDecimal.ZERO;
        fiscalLine17.SignMethodCalculation = SignMethodCalculation.Advance;
        fiscalLine17.SignCalculationObject = SignCalculationObject.TradeFee;
        fiscalLine17.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine17.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine17);

        FiscalLine fiscalLine18 = new FiscalLine();
        fiscalLine18.Name = "Курортный сбор";
        fiscalLine18.Quantity = BigDecimal.ONE;
        fiscalLine18.Price = new BigDecimal("10");
        fiscalLine18.Sum = new BigDecimal("10.0");
        fiscalLine18.Tax = "5/105";
        fiscalLine18.TaxSum = BigDecimal.ZERO;
        fiscalLine18.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine18.SignCalculationObject = SignCalculationObject.TouristTax;
        fiscalLine18.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine18.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine18);

        FiscalLine fiscalLine19 = new FiscalLine();
        fiscalLine19.Name = "Залог";
        fiscalLine19.Quantity = BigDecimal.ONE;
        fiscalLine19.Price = new BigDecimal("10");
        fiscalLine19.Sum = new BigDecimal("10.0");
        fiscalLine19.Tax = "7";
        fiscalLine19.TaxSum = BigDecimal.ZERO;
        fiscalLine19.SignMethodCalculation = SignMethodCalculation.PartialPaymentAndCredit;
        fiscalLine19.SignCalculationObject = SignCalculationObject.Deposit;
        fiscalLine19.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine19.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine19);

        FiscalLine fiscalLine20 = new FiscalLine();
        fiscalLine20.Name = "Расход";
        fiscalLine20.Quantity = BigDecimal.ONE;
        fiscalLine20.Price = new BigDecimal("10");
        fiscalLine20.Sum = new BigDecimal("10.0");
        fiscalLine20.Tax = "7/107";
        fiscalLine20.TaxSum = BigDecimal.ZERO;
        fiscalLine20.SignMethodCalculation = SignMethodCalculation.CreditTransfer;
        fiscalLine20.SignCalculationObject = SignCalculationObject.Expense;
        fiscalLine20.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine20.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine20);

        FiscalLine fiscalLine21 = new FiscalLine();
        fiscalLine21.Name = "Взносы на ОПС ИП";
        fiscalLine21.Quantity = BigDecimal.ONE;
        fiscalLine21.Price = new BigDecimal("10");
        fiscalLine21.Sum = new BigDecimal("10.0");
        fiscalLine21.Tax = "10";
        fiscalLine21.TaxSum = BigDecimal.ZERO;
        fiscalLine21.SignMethodCalculation = SignMethodCalculation.CreditPayment;
        fiscalLine21.SignCalculationObject = SignCalculationObject.PensionContributionIp;
        fiscalLine21.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine21.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine21);

        FiscalLine fiscalLine22 = new FiscalLine();
        fiscalLine22.Name = "Взносы на ОПС";
        fiscalLine22.Quantity = BigDecimal.ONE;
        fiscalLine22.Price = new BigDecimal("10");
        fiscalLine22.Sum = new BigDecimal("10.0");
        fiscalLine22.Tax = "10/110";
        fiscalLine22.TaxSum = BigDecimal.ZERO;
        fiscalLine22.SignMethodCalculation = SignMethodCalculation.FullPrepayment;
        fiscalLine22.SignCalculationObject = SignCalculationObject.PensionContribution;
        fiscalLine22.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine22.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine22);

        FiscalLine fiscalLine23 = new FiscalLine();
        fiscalLine23.Name = "Взносы на ОМС ИП";
        fiscalLine23.Quantity = BigDecimal.ONE;
        fiscalLine23.Price = new BigDecimal("10");
        fiscalLine23.Sum = new BigDecimal("10.0");
        fiscalLine23.Tax = "18";
        fiscalLine23.TaxSum = BigDecimal.ZERO;
        fiscalLine23.SignMethodCalculation = SignMethodCalculation.PartialPrepayment;
        fiscalLine23.SignCalculationObject = SignCalculationObject.MedicalContributionIp;
        fiscalLine23.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine23.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine23);

        FiscalLine fiscalLine24 = new FiscalLine();
        fiscalLine24.Name = "Взносы на ОМС";
        fiscalLine24.Quantity = BigDecimal.ONE;
        fiscalLine24.Price = new BigDecimal("10");
        fiscalLine24.Sum = new BigDecimal("10.0");
        fiscalLine24.Tax = "18/118";
        fiscalLine24.TaxSum = BigDecimal.ZERO;
        fiscalLine24.SignMethodCalculation = SignMethodCalculation.Advance;
        fiscalLine24.SignCalculationObject = SignCalculationObject.MedicalContribution;
        fiscalLine24.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine24.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine24);

        FiscalLine fiscalLine25 = new FiscalLine();
        fiscalLine25.Name = "Взносы на ОСС";
        fiscalLine25.Quantity = BigDecimal.ONE;
        fiscalLine25.Price = new BigDecimal("10");
        fiscalLine25.Sum = new BigDecimal("10.0");
        fiscalLine25.Tax = "20";
        fiscalLine25.TaxSum = BigDecimal.ZERO;
        fiscalLine25.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine25.SignCalculationObject = SignCalculationObject.SocialContribution;
        fiscalLine25.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine25.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine25);

        FiscalLine fiscalLine26 = new FiscalLine();
        fiscalLine26.Name = "Платёж казино";
        fiscalLine26.Quantity = BigDecimal.ONE;
        fiscalLine26.Price = new BigDecimal("10");
        fiscalLine26.Sum = new BigDecimal("10.0");
        fiscalLine26.Tax = "20/120";
        fiscalLine26.TaxSum = BigDecimal.ZERO;
        fiscalLine26.SignMethodCalculation = SignMethodCalculation.PartialPaymentAndCredit;
        fiscalLine26.SignCalculationObject = SignCalculationObject.CasinoPayment;
        fiscalLine26.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine26.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine26);

        FiscalLine fiscalLine27 = new FiscalLine();
        fiscalLine27.Name = "Выдача денежных средств";
        fiscalLine27.Quantity = BigDecimal.ONE;
        fiscalLine27.Price = new BigDecimal("10");
        fiscalLine27.Sum = new BigDecimal("10.0");
        fiscalLine27.Tax = "22";
        fiscalLine27.TaxSum = BigDecimal.ZERO;
        fiscalLine27.SignMethodCalculation = SignMethodCalculation.CreditTransfer;
        fiscalLine27.SignCalculationObject = SignCalculationObject.CashWithdrawalByAgent;
        fiscalLine27.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine27.AgentSign = AgentType.Agent;
        kkm.Positions.add(fiscalLine27);

        FiscalLine fiscalLine28 = new FiscalLine();
        fiscalLine28.Name = "АТНМ";
        fiscalLine28.Quantity = BigDecimal.ONE;
        fiscalLine28.Price = new BigDecimal("10");
        fiscalLine28.Sum = new BigDecimal("10.0");
        fiscalLine28.Tax = "20";
        fiscalLine28.TaxSum = new BigDecimal("1.67");
        fiscalLine28.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine28.SignCalculationObject = SignCalculationObject.АТНМ;
        fiscalLine28.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine28.AgentSign = AgentType.Agent;
        fiscalLine28.ExciseAmount = new BigDecimal("12.3");
        fiscalLine28.CountryOfOrigin = "276";
        fiscalLine28.CustomsDeclaration = "10009100/140923/0001122";
        fiscalLine28.ProductCode = "2208 20 290 0";
        kkm.Positions.add(fiscalLine28);

        Marking marking = new Marking();
        marking.Code = "MDEwNDYwMTkwNzAwMjgwNTIxNUR0RDJReUlCSjVrYR05MUYwMTMdOTJnajR4alVwdzlCZHVLUXZhT3pNYmFyeGhkVFRqWmp1cFR0RkFZOTl0WmhVPQ==";
        marking.Gtin = "04601907002805";
        marking.StampType = "05";
        marking.SerialNumber = "DtD2QyIBJ5ka";

        Industry industry2 = new Industry();
        industry2.IdentifierFoiv = "030";
        industry2.DocumentDate = "21.11.2023";
        industry2.DocumentNumber = "1944";
        industry2.AttributeValue = "UUID=8f3a9d1c-7e2b-4a5f-9c8d-1e2f3a4b5c6d&Time=1746530733410";

        FiscalLine fiscalLine29 = new FiscalLine();
        fiscalLine29.Name = "АТМ";
        fiscalLine29.Quantity = BigDecimal.ONE;
        fiscalLine29.Price = new BigDecimal("10");
        fiscalLine29.Sum = new BigDecimal("10.0");
        fiscalLine29.Tax = "20";
        fiscalLine29.TaxSum = new BigDecimal("1.67");
        fiscalLine29.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine29.SignCalculationObject = SignCalculationObject.АТМ;
        fiscalLine29.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine29.AgentSign = AgentType.Agent;
        fiscalLine29.ExciseAmount = new BigDecimal("185.4");
        fiscalLine29.CountryOfOrigin = "276";
        fiscalLine29.CustomsDeclaration = "10009100/140923/0001122";
        fiscalLine29.ProductCode = "2208 20 290 0";
        fiscalLine29.AdditionalAttribute = "Импорт АТМ";
        fiscalLine29.Marking = marking;
        fiscalLine29.Industry = industry2;
        kkm.Positions.add(fiscalLine29);

        FiscalLine fiscalLine30 = new FiscalLine();
        fiscalLine30.Name = "ТНМ";
        fiscalLine30.Quantity = BigDecimal.ONE;
        fiscalLine30.Price = new BigDecimal("10");
        fiscalLine30.Sum = new BigDecimal("10.0");
        fiscalLine30.Tax = "10";
        fiscalLine30.TaxSum = BigDecimal.ZERO;
        fiscalLine30.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine30.SignCalculationObject = SignCalculationObject.ТНМ;
        fiscalLine30.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine30.AgentSign = AgentType.Agent;
        fiscalLine30.ProductCode = "0402 10 190 0";
        kkm.Positions.add(fiscalLine30);

        FractionalQuantity fractionalQuantity = new FractionalQuantity();
        fractionalQuantity.Numerator = 1;
        fractionalQuantity.Denominator = 4;

        Industry industry3 = new Industry();
        industry3.IdentifierFoiv = "030";
        industry3.DocumentDate = "21.11.2023";
        industry3.DocumentNumber = "1944";
        industry3.AttributeValue = "UUID=8f3a9d1c-7e2b-4a5f-9c8d-1e2f3a4b5c6d&Time=1746530733410";

        FiscalLine fiscalLine31 = new FiscalLine();
        fiscalLine31.Name = "ТМ";
        fiscalLine31.Quantity = BigDecimal.ONE;
        fiscalLine31.Price = new BigDecimal("10");
        fiscalLine31.Sum = new BigDecimal("10.0");
        fiscalLine31.Tax = "10";
        fiscalLine31.TaxSum = new BigDecimal("0.91");
        fiscalLine31.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine31.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine31.MeasureOfQuantity = MeasureOfQuantity.Piece;
        fiscalLine31.AgentSign = AgentType.Agent;
        fiscalLine31.MarkingCode = "MDEwNDYwNzAxMDM1MDI0NjIxNURzPkpSak5FIWpaIR05M2RHVno=";
        fiscalLine31.Fractional = fractionalQuantity;
        fiscalLine31.Industry = industry3;
        kkm.Positions.add(fiscalLine31);

        Marking marking2 = new Marking();
        marking2.Code = "MDEwNDYwMjIyMDAwNjU0OTIxNW9wRmNtSx05M2RHVno=";

        Industry industry4 = new Industry();
        industry4.IdentifierFoiv = "030";
        industry4.DocumentDate = "21.11.2023";
        industry4.DocumentNumber = "1944";
        industry4.AttributeValue = "UUID=8f3a9d1c-7e2b-4a5f-9c8d-1e2f3a4b5c6d&Time=1746530733410";

        FiscalLine fiscalLine32 = new FiscalLine();
        fiscalLine32.Name = "Сыр";
        fiscalLine32.Quantity = new BigDecimal("0.5");
        fiscalLine32.Price = new BigDecimal("20");
        fiscalLine32.Sum = new BigDecimal("10.0");
        fiscalLine32.Tax = "10";
        fiscalLine32.TaxSum = new BigDecimal("0.91");
        fiscalLine32.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine32.SignCalculationObject = SignCalculationObject.ТМ;
        fiscalLine32.MeasureOfQuantity = MeasureOfQuantity.Kilogram;
        fiscalLine32.MeasurementUnit = "11";
        fiscalLine32.AgentSign = AgentType.Agent;
        fiscalLine32.Marking = marking2;
        fiscalLine32.Industry = industry4;
        kkm.Positions.add(fiscalLine32);

        BarcodeLine barcodeLine = new BarcodeLine();
        barcodeLine.Type = "CODE128";
        barcodeLine.Barcode = "ABC-12345";
        barcodeLine.Alignment = "center";
        kkm.Positions.add(barcodeLine);

        BarcodeLine barcodeLine2 = new BarcodeLine();
        barcodeLine2.Type = "QR";
        barcodeLine2.Barcode = "https://shop.ru";
        barcodeLine2.Alignment = "center";
        kkm.Positions.add(barcodeLine2);

        PictureLine pictureLine = new PictureLine();
        pictureLine.Value = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mNk+M9QDwADhgGAWjR9awAAAABJRU5ErkJggg==";
        pictureLine.Alignment = PictureAlignment.Right;
        kkm.Positions.add(pictureLine);

        SeparatorLine separatorLine2 = new SeparatorLine();
        separatorLine2.LineStyle = LineStyle.Dotted;
        kkm.Positions.add(separatorLine2);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("50");
        payments.ElectronicPayment = new BigDecimal("70");
        payments.AdvancePayment = new BigDecimal("70");
        payments.Credit = new BigDecimal("70");
        payments.CashProvision = new BigDecimal("60");
        kkm.Payments = payments;

        kkm.PrintCheck();

        return kkm;
    }
}
