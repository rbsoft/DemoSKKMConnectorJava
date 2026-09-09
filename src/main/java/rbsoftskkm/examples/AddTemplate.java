package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;
import rbsoftskkm.dto.results.*;
import rbsoftskkm.dto.templates.*;

public class AddTemplate extends Sample {

    public static final String GroupPath = "Работа с ККМ|Нефискальные чеки|Рекламные чеки";
    public static final String Title = "Создание шаблона печати";
    public static final int SortOrder = 0;

    public SkkmConnector PostAddTemplate() {
        PrintLine printLine = new PrintLine();
        printLine.Type = PrintLineType.Text;
        printLine.Line = "Текст";
        printLine.LineRight = "Информация";
        printLine.Alignment = PrintAlignment.Center;
        printLine.Font = PrintFont.H1;
        printLine.Wrap = true;

        TemplateItem templateItem = new TemplateItem();
        templateItem.PrintLine = printLine;

        PrintLine printLine2 = new PrintLine();
        printLine2.Type = PrintLineType.Text;
        printLine2.Line = "Сумма";
        printLine2.LineRight = "1 250,00";
        printLine2.Alignment = PrintAlignment.Left;
        printLine2.Font = PrintFont.Normal;
        printLine2.Wrap = false;

        TemplateItem templateItem2 = new TemplateItem();
        templateItem2.PrintLine = printLine2;

        SeparatorLine separatorLine = new SeparatorLine();
        separatorLine.LineStyle = LineStyle.Solid;

        PrintLine printLine3 = new PrintLine();
        printLine3.Type = PrintLineType.Separator;
        printLine3.SeparatorLine = separatorLine;

        TemplateItem templateItem3 = new TemplateItem();
        templateItem3.PrintLine = printLine3;

        PrintFormBarcode printFormBarcode = new PrintFormBarcode();
        printFormBarcode.Type = BarcodeType.QR;
        printFormBarcode.Value = "https://www.rbsoft.ru/";
        printFormBarcode.PrintText = BarcodePrintText.None;
        printFormBarcode.Height = 30;
        printFormBarcode.BarWidth = 6;

        PrintLine printLine4 = new PrintLine();
        printLine4.Type = PrintLineType.Barcode;
        printLine4.Alignment = PrintAlignment.Center;
        printLine4.Barcode = printFormBarcode;

        TemplateItem templateItem4 = new TemplateItem();
        templateItem4.PrintLine = printLine4;

        Picture picture = new Picture();
        picture.PictureBase64 = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mP8z8BQDwAEhQGAhKmMIQAAAABJRU5ErkJggg==";
        picture.Alignment = PictureAlignment.Center;
        picture.Width = 200;
        picture.Height = 80;

        PrintLine printLine5 = new PrintLine();
        printLine5.Type = PrintLineType.Picture;
        printLine5.Alignment = PrintAlignment.Center;
        printLine5.Scale = 100;
        printLine5.Picture = picture;

        TemplateItem templateItem5 = new TemplateItem();
        templateItem5.PrintLine = printLine5;

        TemplateParameters templateParameters = new TemplateParameters();
        templateParameters.Name = "Template32";
        templateParameters.Type = PrintTemplateType.CheckLines;
        templateParameters.TemplateItems = new java.util.ArrayList<>(java.util.List.of(templateItem, templateItem2, templateItem3, templateItem4, templateItem5));
        kkm.TemplateParameters = templateParameters;

        kkm.AddTemplate();

        return kkm;
    }
}
