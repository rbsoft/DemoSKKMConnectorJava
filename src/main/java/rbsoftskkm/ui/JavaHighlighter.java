package rbsoftskkm.ui;

import java.awt.Color;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.swing.text.BadLocationException;
import javax.swing.text.DefaultStyledDocument;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

// Подсветка Java и вывода примера в цветах тёмной темы редактора.
// Соседний текст одного цвета склеивается в один отрезок — иначе большой файл
// (напр. пример со 100+ позициями) породил бы десятки тысяч отрезков.
public final class JavaHighlighter {
    private static final Set<String> Keywords = Set.of(
        "package", "import", "public", "private", "protected", "static", "final",
        "class", "record", "enum", "interface", "var", "new",
        "return", "if", "else", "for", "while", "do", "switch", "case", "default", "break", "continue",
        "throw", "throws", "try", "catch", "finally", "true", "false", "null", "this", "super",
        "void", "int", "long", "boolean", "double", "float", "char", "byte", "short",
        "instanceof", "extends", "implements", "abstract", "synchronized", "volatile", "transient");

    private static final Set<String> Types = Set.of(
        "SkkmConnector", "CompletableFuture", "BigDecimal", "LocalDateTime", "String", "System",
        "Exception", "IllegalStateException", "Position", "PositionTable", "ReportValue", "Counter",
        "CorrectionTypes", "LineStyle", "CheckType", "TaxSystem");

    private static final Color Default = new Color(0xDCDCDC);
    private static final Color Keyword = new Color(0x569CD6);
    private static final Color Type = new Color(0x4EC9B0);
    private static final Color Str = new Color(0xCE9178);
    private static final Color Comment = new Color(0x6A9955);
    private static final Color Number = new Color(0xB5CEA8);
    private static final Color Key = new Color(0x9CDCFE);

    // Описания из XML: типы; члены по ключу «Тип.Имя»; UniqueMembers — если имя однозначное.
    private static final Map<String, String> TypeDocs = new HashMap<>();
    private static final Map<String, String> MemberDocs = new HashMap<>();
    private static final Map<String, String> UniqueMembers = new HashMap<>();
    private static final Set<String> TypeNames = new HashSet<>();
    private static boolean _docsLoaded;

    private JavaHighlighter() {
    }

    private static synchronized void EnsureDocs() {
        if (_docsLoaded)
            return;
        _docsLoaded = true;

        var firstByShort = new HashMap<String, String>();
        var ambiguous = new HashSet<String>();
        try (var stream = JavaHighlighter.class.getResourceAsStream("/SkkmConnector.xml")) {
            if (stream != null) {
                var members = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(stream)
                    .getElementsByTagName("member");
                for (var m = 0; m < members.getLength(); m++) {
                    var member = (Element) members.item(m);
                    var name = member.getAttribute("name");
                    var summaries = member.getElementsByTagName("summary");
                    if (name.length() < 2 || summaries.getLength() == 0)
                        continue;

                    var kind = name.charAt(0);
                    if (kind != 'T' && kind != 'P' && kind != 'F' && kind != 'M')
                        continue;

                    var doc = BuildDoc((Element) summaries.item(0));
                    if (doc.length() == 0)
                        continue;

                    var shortName = ShortName(name);
                    if (kind == 'T') {
                        TypeDocs.put(shortName, doc);
                        TypeNames.add(shortName);
                        continue;
                    }

                    var qualified = QualifiedName(name);
                    if (qualified == null || MemberDocs.containsKey(qualified))
                        continue;
                    MemberDocs.put(qualified, doc);

                    var prev = firstByShort.get(shortName);
                    if (prev != null) {
                        if (!prev.equals(doc))
                            ambiguous.add(shortName);
                    } else {
                        firstByShort.put(shortName, doc);
                    }
                }
            }
        } catch (Exception e) {
            // нет файла или битый XML — просто без подсказок
        }

        for (var kv : firstByShort.entrySet()) {
            if (!ambiguous.contains(kv.getKey()))
                UniqueMembers.put(kv.getKey(), kv.getValue());
        }
    }

    /** Возвращает описание типа/члена под символом code[index] или null. */
    public static String SummaryAt(String code, int index) {
        EnsureDocs();
        if (code == null || code.isEmpty() || index < 0 || index >= code.length())
            return null;

        if (!IsWordChar(code.charAt(index))) {
            if (index > 0 && IsWordChar(code.charAt(index - 1))) index--;
            else return null;
        }

        int s = index, e = index;
        while (s > 0 && IsWordChar(code.charAt(s - 1))) s--;
        while (e + 1 < code.length() && IsWordChar(code.charAt(e + 1))) e++;
        if (!(Character.isLetter(code.charAt(s)) || code.charAt(s) == '_'))
            return null;

        var word = code.substring(s, e + 1);

        var p = s - 1;
        while (p >= 0 && Character.isWhitespace(code.charAt(p))) p--;
        var afterDot = p >= 0 && code.charAt(p) == '.';

        var type = afterDot ? TypeBeforeDot(code, p) : null;
        if (type != null && MemberDocs.containsKey(type + "." + word))
            return MemberDocs.get(type + "." + word);
        if (!afterDot && TypeDocs.containsKey(word))
            return TypeDocs.get(word);
        if (UniqueMembers.containsKey(word))
            return UniqueMembers.get(word);
        if (afterDot && MemberDocs.containsKey("SkkmConnector." + word))
            return MemberDocs.get("SkkmConnector." + word);
        return afterDot ? TypeDocs.get(word) : null;
    }

    private static boolean IsWordChar(char c) {
        return Character.isLetterOrDigit(c) || c == '_';
    }

    private static String StripDocId(String docName) {
        var s = docName.length() > 1 && docName.charAt(1) == ':' ? docName.substring(2) : docName;
        var paren = s.indexOf('(');
        return paren >= 0 ? s.substring(0, paren) : s;
    }

    private static String ShortName(String docName) {
        var s = StripDocId(docName);
        var dot = s.lastIndexOf('.');
        return dot >= 0 ? s.substring(dot + 1) : s;
    }

    private static String QualifiedName(String docName) {
        var s = StripDocId(docName);
        var dot = s.lastIndexOf('.');
        if (dot < 0)
            return null;
        var prev = s.lastIndexOf('.', dot - 1);
        var type = prev >= 0 ? s.substring(prev + 1, dot) : s.substring(0, dot);
        return type + "." + s.substring(dot + 1);
    }

    private static String TypeBeforeDot(String code, int dot) {
        var e = dot - 1;
        while (e >= 0 && Character.isWhitespace(code.charAt(e))) e--;
        var s = e;
        while (s >= 0 && IsWordChar(code.charAt(s))) s--;
        if (e < s + 1)
            return null;
        var left = code.substring(s + 1, e + 1);
        return TypeNames.contains(left) ? left : null;
    }

    private static String BuildDoc(Element el) {
        var sb = new StringBuilder();
        var children = el.getChildNodes();
        for (var i = 0; i < children.getLength(); i++)
            RenderDoc(children.item(i), sb);

        var lines = new ArrayList<String>();
        for (var raw : sb.toString().split("\n")) {
            var line = raw.replaceAll("[ \\t]+", " ").strip();
            if (line.length() > 0)
                lines.add(line);
        }
        return String.join("\n", lines);
    }

    private static void RenderDoc(Node node, StringBuilder sb) {
        if (node.getNodeType() == Node.TEXT_NODE) {
            sb.append(node.getNodeValue());
            return;
        }
        if (!(node instanceof Element e))
            return;
        var children = e.getChildNodes();
        switch (e.getTagName()) {
            case "para" -> {
                sb.append('\n');
                for (var i = 0; i < children.getLength(); i++) RenderDoc(children.item(i), sb);
                sb.append('\n');
            }
            case "br" -> sb.append('\n');
            default -> {
                for (var i = 0; i < children.getLength(); i++) RenderDoc(children.item(i), sb);
            }
        }
    }

    // Добавляет отрезки текста в документ; соседние отрезки одного цвета склеиваются.
    private static final class Runs {
        final StyledDocument Target = new DefaultStyledDocument();
        final StringBuilder Buffer = new StringBuilder();
        Color Brush = Default;

        void Emit(String text, Color color) {
            if (!color.equals(Brush) && Buffer.length() > 0)
                Flush();
            Brush = color;
            Buffer.append(text);
        }

        void Flush() {
            var style = new SimpleAttributeSet();
            StyleConstants.setForeground(style, Brush);
            try {
                Target.insertString(Target.getLength(), Buffer.toString(), style);
            } catch (BadLocationException e) {
                throw new IllegalStateException(e);
            }
            Buffer.setLength(0);
        }

        StyledDocument Done() {
            if (Buffer.length() > 0)
                Flush();
            return Target;
        }
    }

    public static StyledDocument Apply(String code) {
        EnsureDocs();
        var runs = new Runs();

        int i = 0, n = code.length();
        var prev = "";
        var afterDot = false;
        while (i < n) {
            var c = code.charAt(i);
            var start = i;

            if (c == '/' && i + 1 < n && code.charAt(i + 1) == '/') {          // // комментарий
                while (i < n && code.charAt(i) != '\n') i++;
                runs.Emit(code.substring(start, i), Comment); prev = ""; afterDot = false;
            } else if (c == '/' && i + 1 < n && code.charAt(i + 1) == '*') {   // /* комментарий */
                i += 2;
                while (i < n && !(code.charAt(i) == '*' && i + 1 < n && code.charAt(i + 1) == '/')) i++;
                if (i < n) i += 2;
                runs.Emit(code.substring(start, i), Comment); prev = ""; afterDot = false;
            } else if (c == '"' || c == '\'') {                                 // строка / символ
                i = SkipQuoted(code, i, n);
                runs.Emit(code.substring(start, i), Str); prev = ""; afterDot = false;
            } else if (Character.isLetter(c) || c == '_') {                     // слово (ключевое / тип / прочее)
                while (i < n && (Character.isLetterOrDigit(code.charAt(i)) || code.charAt(i) == '_')) i++;
                var word = code.substring(start, i);
                var isType = !afterDot && (Types.contains(word) || prev.equals("new") || TypeNames.contains(word));
                var color = Keywords.contains(word) ? Keyword
                          : isType ? Type
                          : Default;
                runs.Emit(word, color);
                prev = word;
                afterDot = false;
            } else if (Character.isDigit(c)) {                                  // число
                while (i < n && (Character.isLetterOrDigit(code.charAt(i)) || code.charAt(i) == '.' || code.charAt(i) == '_')) i++;
                runs.Emit(code.substring(start, i), Number); prev = ""; afterDot = false;
            } else {                                                            // пробелы, скобки, операторы
                i++;
                runs.Emit(code.substring(start, i), Default);
                if (!Character.isWhitespace(c)) { prev = ""; afterDot = c == '.'; }
            }
        }

        return runs.Done();
    }

    // Вывод примера: строки «Ключ: значение».
    public static StyledDocument ApplyResponse(String text) {
        var runs = new Runs();
        for (var line : text.split("(?<=\n)")) {
            var index = line.indexOf(": ");
            var colon = index >= 0 ? index + 2 : 0;
            var value = line.substring(colon).stripTrailing();
            runs.Emit(line.substring(0, colon), Key);
            runs.Emit(line.substring(colon),
                value.equals("true") || value.equals("false") ? Keyword
                    : IsNumber(value) ? Number
                    : Str);
        }
        return runs.Done();
    }

    private static boolean IsNumber(String value) {
        try {
            new BigDecimal(value.strip());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Пропускает строку "..." или символ '\''; возвращает индекс за закрывающей кавычкой.
    private static int SkipQuoted(String code, int i, int n) {
        var quote = code.charAt(i);
        i++;
        while (i < n) {
            if (code.charAt(i) == '\\' && i + 1 < n) { i += 2; continue; }
            if (code.charAt(i) == quote) { i++; break; }
            i++;
        }
        return i;
    }
}
